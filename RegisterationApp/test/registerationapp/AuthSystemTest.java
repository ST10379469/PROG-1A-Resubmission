/*
 * Unit tests for AuthSystem class.
 */
package registerationapp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AuthSystemTest {
    private AuthSystem authSystem;

    @BeforeEach
    void setUp() {
        authSystem = new AuthSystem();
    }

    // Tests for isUsernameValid
    @Test
    public void testCheckUserNameValid() {
        assertTrue(authSystem.checkUserName("newuser"));
        assertFalse(authSystem.checkUserName("abc")); // too short
    }
    
    @Test
    public void testCheckUserNameAlreadyExists() {
       authSystem.registerUser("existing", "pass123", "+27123456789");
        assertFalse(authSystem.checkUserName("existing"));
    }
    
    @Test
    public void testCheckPasswordCompatibility() {
        assertTrue(authSystem.checkPasswordCompatibility("pass123"));
        assertFalse(authSystem.checkPasswordCompatibility("short"));
        assertFalse(authSystem.checkPasswordCompatibility("nopassword"));
    }
    
    @Test
    public void testCheckCellPhoneNumber() {
        assertTrue(authSystem.checkCellPhoneNumber("+27123456789"));
        assertFalse(authSystem.checkCellPhoneNumber("27123456789")); // missing +
        assertFalse(authSystem.checkCellPhoneNumber("+123")); // too short
        assertFalse(authSystem.checkCellPhoneNumber("+1234567890123456")); // too long
    }
    
    @Test
    public void testRegisterUserSuccess() {
        String result = authSystem.registerUser("testuser", "test123", "+27123456789");
        assertEquals("Registration successful.", result);
    }
    
    @Test
    public void testRegisterUserInvalidUsername() {
        String result = authSystem.registerUser("abc", "test123", "+27123456789");
        assertEquals("Username is invalid or already taken.", result);
    }
    
    @Test
    public void testRegisterUserInvalidPassword() {
        String result = authSystem.registerUser("testuser", "short", "+27123456789");
        assertEquals("Password must be at least 6 characters and contain a number.", result);
    }
    
    @Test
    public void testRegisterUserInvalidPhone() {
        String result = authSystem.registerUser("testuser", "test123", "123456789");
        assertEquals("Phone number must be in international format (e.g. +27831234567).", result);
    }
    
    @Test
    public void testLoginUser() {
        authSystem.registerUser("testuser", "test123", "+27123456789");
        assertTrue(authSystem.loginUser("testuser", "test123"));
        assertFalse(authSystem.loginUser("testuser", "wrongpass"));
        assertFalse(authSystem.loginUser("nonexistent", "test123"));
    }
    
    @Test
    public void testReturnLoginStatus() {
        authSystem.registerUser("testuser", "test123", "+27123456789");
        assertEquals("Login successful. Welcome, testuser!", 
                   authSystem.returnLoginStatus("testuser", "test123"));
        assertEquals("Login failed. Check username or password.", 
                   authSystem.returnLoginStatus("testuser", "wrongpass"));
    }
    
    @Test
    public void testGetUserPhone() {
        authSystem.registerUser("testuser", "test123", "+27123456789");
        assertEquals("+27123456789", authSystem.getUserPhone("testuser"));
        assertEquals("Unknown", authSystem.getUserPhone("nonexistent"));
    }
}

//https://www.geeksforgeeks.org/introduction-of-junit/