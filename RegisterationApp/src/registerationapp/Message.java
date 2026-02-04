package registerationapp;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import javax.swing.JOptionPane;

public class Message {
    private static int messageCounter = 0;

    private String messageID;
    private int messageNum;
    private String recipient;
    private String messageText;
    private String messageHash;

    public Message() {
        this.messageID = String.format("%010d", new Random().nextInt(1_000_000_000));
        this.messageNum = ++messageCounter;
    }

    public Message(String messageID, int messageNum, String recipient, String messageText) {
        this.messageID = messageID;
        this.messageNum = messageNum;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageHash = createMessageHash();
    }

    public void captureMessage(java.util.Scanner input) {
        System.out.print("Enter recipient phone (with international code): ");
        recipient = input.nextLine();
        if (!recipient.matches("\\+\\d{10,}")) {
            System.out.println("Cell phone number is incorrectly formatted or does not contain an international code.");
            return;
        }

        System.out.print("Enter message: ");
        messageText = input.nextLine();
        if (messageText.length() > 250) {
            System.out.println("Message exceeds 250 characters by " + (messageText.length() - 250));
        } else {
            System.out.println("Message ready to send.");
        }

        this.messageHash = createMessageHash();
    }

    public String sendDecision(java.util.Scanner input) {
        System.out.println("Choose an option:\n1) Send Message\n2) Disregard Message\n3) Store Message");
        return input.nextLine();
    }

    public String handleMessageSend(String decision) {
        switch (decision) {
            case "1":
                printMessage();
                return "Message successfully sent.";
            case "2":
                return "Press 0 to delete message.";
            case "3":
                storeMessage();
                return "Message successfully stored.";
            default:
                return "Invalid option.";
        }
    }

    public void printMessage() {
        JOptionPane.showMessageDialog(null,
            "Message ID: " + messageID +
            "\nHash: " + messageHash +
            "\nRecipient: " + recipient +
            "\nMessage: " + messageText);
    }

    public String createMessageHash() {
        String[] words = messageText.trim().split("\\s+");
        String first = words.length > 0 ? words[0] : "";
        String last = words.length > 1 ? words[words.length - 1] : first;
        return (messageID.substring(0, 2) + ":" + messageNum + ":" + first + last).toUpperCase();
    }

    public void storeMessage() {
        try (FileWriter fw = new FileWriter("messages.json", true)) {
            fw.write("{\"messageID\": \"" + messageID +
                     "\", \"recipient\": \"" + recipient +
                     "\", \"message\": \"" + messageText + "\"}\n");
        } catch (IOException e) {
            System.out.println("Error saving message: " + e.getMessage());
        }
    }

    public static int returnTotalMessages() {
        return messageCounter;
    }

    // Getters
    public String getMessageID() {
        return messageID;
    }

    public String getMessageHash() {
        return messageHash;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessageText() {
        return messageText;
    }
}
