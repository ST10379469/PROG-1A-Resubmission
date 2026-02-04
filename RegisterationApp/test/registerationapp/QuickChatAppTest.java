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
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;
import registerationapp.QuickChatApp;

public class QuickChatAppTest {
    
    @Test
    public void testSendMessageValidInput() {
        String input = "+27123456789\nTest message\n1\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner scanner = new Scanner(in);
        
        QuickChatApp.sendMessage(scanner, 1);
        
        // Can't easily verify the JOptionPane output, but we can check it didn't throw exceptions
    }
    
    @Test
    public void testSendMessageInvalidRecipient() {
        String input = "invalid\n+27123456789\nTest message\n1\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner scanner = new Scanner(in);
        
        QuickChatApp.sendMessage(scanner, 1);
    }
    
    @Test
    public void testSendMessageLongMessage() {
        String longMessage = new String(new char[300]).replace("\0", "a");
        String input = "+27123456789\n" + longMessage + "\n1\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner scanner = new Scanner(in);
        
        QuickChatApp.sendMessage(scanner, 1);
        
        // Should show JOptionPane warning about message length
    }
    
    @Test
    public void testSendMessageStoreForLater() {
        String input = "+27123456789\nTest message\n3\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner scanner = new Scanner(in);
        
        QuickChatApp.sendMessage(scanner, 1);
        
        // Should store the message (would need file system mocking to verify)
    }
    
    @Test
    public void testSendMessageDisregard() {
        String input = "+27123456789\nTest message\n2\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner scanner = new Scanner(in);
        
        QuickChatApp.sendMessage(scanner, 1);
        
        // Should disregard the message
    }
}