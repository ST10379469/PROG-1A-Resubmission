/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package registerationapp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import registerationapp.RegisterationApp;
import registerationapp.AuthSystem;

public class RegisterationTest {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private AuthSystem auth;

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outContent));
        auth = new AuthSystem();
    }

    @Test
    public void testSuccessfulRegistrationAndLogin() {
        String input = "testuser\ntest123\n+27123456789\n3\n";
        provideInput(input);
        
        RegisterationApp.main(new String[]{});
        
        String output = outContent.toString();
        assertTrue(output.contains("Registration successful."));
        assertTrue(output.contains("Login successful!"));
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    public void testFailedLogin() {
        String input = "testuser\nwrongpass\n+27123456789\n";
        provideInput(input);
        
        // Register first
        auth.registerUser("testuser", "test123", "+27123456789");
        
        RegisterationApp.main(new String[]{});
        
        String output = outContent.toString();
        assertTrue(output.contains("Login failed. Exiting."));
    }

    @Test
    public void testSendMessagesFlow() {
        String input = "testuser\ntest123\n+27123456789\n1\n2\n+27123456789\nTest message\n1\n3\n";
        provideInput(input);
        
        RegisterationApp.main(new String[]{});
        
        String output = outContent.toString();
        assertTrue(output.contains("How many messages would you like to send?"));
        assertTrue(output.contains("Total messages sent: 1"));
    }

    @Test
    public void testInvalidOption() {
        String input = "testuser\ntest123\n+27123456789\n4\n3\n";
        provideInput(input);
        
        RegisterationApp.main(new String[]{});
        
        String output = outContent.toString();
        assertTrue(output.contains("Invalid option."));
    }

    @Test
    public void testMessageSendingWithInvalidInput() {
        String input = "testuser\ntest123\n+27123456789\n1\n1\ninvalid\n+27123456789\nTest message\n1\n3\n";
        provideInput(input);
        
        RegisterationApp.main(new String[]{});
        
        String output = outContent.toString();
        assertTrue(output.contains("Cell phone number is incorrectly formatted"));
    }

    private void provideInput(String data) {
        InputStream in = new ByteArrayInputStream(data.getBytes());
        System.setIn(in);
    }
}