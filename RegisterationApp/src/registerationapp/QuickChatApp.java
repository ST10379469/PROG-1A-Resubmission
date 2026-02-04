package registerationapp;

import java.util.*;
import javax.swing.*;
import java.util.Random;

public class QuickChatApp {

    public static void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to QuickChat.");
        System.out.print("How many messages would you like to send? ");
        int totalMessages = scanner.nextInt();
        scanner.nextLine();

        int sentMessages = 0;
        boolean running = true;

        while (running) {
            System.out.println("\nChoose an option:");
            System.out.println("1) Send Message");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    if (sentMessages < totalMessages) {
                        sendMessage(scanner, sentMessages + 1);
                        sentMessages++;
                    } else {
                        System.out.println("You have reached your message limit.");
                    }
                    break;
                case 2:
                    System.out.println("Coming Soon.");
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }

        System.out.println("Total messages sent: " + sentMessages);
    }

    public static void sendMessage(Scanner scanner, int messageNumber) {
        Random random = new Random();
        String messageID = String.format("%010d", random.nextInt(1_000_000_000));  // 10-digit number with leading zeros

        System.out.print("Enter recipient number (e.g. +27123456789): ");
        String recipient = scanner.nextLine();

        while (recipient.length() > 15 || !recipient.startsWith("+")) {
            System.out.print("Invalid number. Enter again: ");
            recipient = scanner.nextLine();
        }

        System.out.print("Enter message (max 250 characters): ");
        String message = scanner.nextLine();

        if (message.length() > 250) {
            JOptionPane.showMessageDialog(null, "Please enter a message of less than 250 characters.");
            return;
        }

        System.out.println("Choose an action:\n1. Send Message\n2. Disregard\n3. Store for later");
        int action = scanner.nextInt();
        scanner.nextLine();

        Message msg = new Message(messageID, messageNumber, recipient, message);

        if (action == 2) {
            System.out.println("Message disregarded.");
            return;
        } else if (action == 3) {
            msg.storeMessage(); // storing to JSON
            System.out.println("Message saved for later.");
        } else if (action == 1) {
            JOptionPane.showMessageDialog(null,
                "Message Sent\n" +
                "ID: " + msg.getMessageID() + "\n" +
                "Hash: " + msg.getMessageHash() + "\n" +
                "Recipient: " + msg.getRecipient() + "\n" +
                "Message: " + msg.getMessageText());
        } else {
            System.out.println("Invalid option selected.");
        }
    }
}
