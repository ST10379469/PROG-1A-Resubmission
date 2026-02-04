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
import registerationapp.Message;

public class MessageTest {
    private Message message;
    
    @BeforeEach
    public void setUp() {
        message = new Message("1234567890", 1, "+27123456789", "Hello World");
    }
    
    @Test
    public void testCreateMessageHash() {
        String hash = message.createMessageHash();
        assertNotNull(hash);
        assertTrue(hash.startsWith("12:1:"));
        assertTrue(hash.contains("HelloWorld"));
    }
    
    @Test
    public void testEmptyMessageHash() {
        Message emptyMsg = new Message("1234567890", 1, "+27123456789", "");
        String hash = emptyMsg.createMessageHash();
        assertTrue(hash.endsWith("::"));
    }
    
    @Test
    public void testSingleWordMessageHash() {
        Message singleWordMsg = new Message("1234567890", 1, "+27123456789", "Hi");
        String hash = singleWordMsg.createMessageHash();
        assertTrue(hash.endsWith(":HiHi"));
    }
    
    @Test
    public void testGetters() {
        assertEquals("1234567890", message.getMessageID());
        assertEquals("+27123456789", message.getRecipient());
        assertEquals("Hello World", message.getMessageText());
        assertNotNull(message.getMessageHash());
    }
    
    @Test
    public void testDefaultConstructor() {
        Message defaultMsg = new Message();
        assertNotNull(defaultMsg.getMessageID());
        assertTrue(defaultMsg.getMessageID().matches("\\d{10}"));
    }
    
    @Test
    public void testMessageCounter() {
        int initialCount = Message.returnTotalMessages();
        new Message();
        assertEquals(initialCount + 1, Message.returnTotalMessages());
    }
    
    // Note: Testing storeMessage() would require file system mocking
    // Note: Testing printMessage() would require UI testing
}