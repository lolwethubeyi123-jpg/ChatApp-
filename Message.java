
package com.mycompany.chatapp;

import java.util.Random;

/**
 *
 * @author Student
 */
public final class Message {

    public static String validateMessageLength(String shortMessage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

  // SENDING A MESSAGE DETAILS  
    private final String messageID;
    private int numMessagesSent;
    private final String recipient;
    private final String messageText;
    private String messageHash;

    // Static counter to track total messages sent across all instances
    private static int totalMessagesSent = 0;

    // List to store all sent messages for printMessages()
    private static final java.util.ArrayList<Message> sentMessages =
            new java.util.ArrayList<>();

    // -------------------------------------------------------
    // CONSTRUCTOR
    // -------------------------------------------------------
    public Message(String recipient, String messageText) {
        this.messageID      = generateMessageID();
        this.recipient      = recipient;
        this.messageText    = messageText;
        this.numMessagesSent = totalMessagesSent + 1;
        this.messageHash    = createMessageHash();
    }

    // -------------------------------------------------------
    // 1. generateMessageID – random 10-digit number as String
    // -------------------------------------------------------
    private String generateMessageID() {
        Random random = new Random();
        // Build a 10-digit number (first digit 1-9 to avoid leading zero)
        StringBuilder id = new StringBuilder();
        id.append((char) ('1' + random.nextInt(9))); // first digit 1-9
        for (int i = 1; i < 10; i++) {
            id.append((char) ('0' + random.nextInt(10)));
        }
        return id.toString();
    }

    // -------------------------------------------------------
    // 2. checkMessageID – ID must not exceed 10 characters
    // -------------------------------------------------------
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    // -------------------------------------------------------
    // 3. checkRecipientCell – max 10 chars, starts with int'l code
    //    The number must start with + followed by digits
    //    and must be no more than 10 characters long (including +)
    // -------------------------------------------------------
    public String checkRecipientCell() {
        if (recipient == null) {
            return "Cell phone number is incorrectly formatted or does not "
                 + "contain an international code. "
                 + "Please correct the number and try again.";
        }

        // Must start with '+' (international code) and be <= 10 chars
        boolean startsWithCode = recipient.startsWith("+");
        boolean correctLength  = recipient.length() <= 10;

        if (startsWithCode && correctLength) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not "
                 + "contain an international code. "
                 + "Please correct the number and try again.";
        }
    }

    // -------------------------------------------------------
    // 4. createMessageHash
    //    Format: first two digits of ID : message number : FIRSTWORD LASTWORD
    //    All in CAPS, e.g.  00:0:HITHANKS
    // -------------------------------------------------------
    public String createMessageHash() {
        // First two characters of message ID
        String idPart = messageID.substring(0, 2);

        // Message number
        String numPart = String.valueOf(numMessagesSent);

        // First and last words of the message
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words[0];
        String lastWord  = words[words.length - 1];

        // Remove any punctuation from last word (e.g. "tonight?" -> "tonight")
        lastWord = lastWord.replaceAll("[^a-zA-Z0-9]", "");

        String hash = idPart + ":" + numPart + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }

    // -------------------------------------------------------
    // 5. sentMessage – let user choose send / store / disregard
    //    Returns a status string describing the outcome
    // -------------------------------------------------------
    public String sentMessage(int choice) {
        switch (choice) {
            case 1 -> {
                // Send Message
                totalMessagesSent++;
                numMessagesSent = totalMessagesSent;
                messageHash = createMessageHash(); // recalculate with correct number
                sentMessages.add(this);
                return "Message successfully sent.";
            }

            case 2 -> {
                // Disregard Message
                return "Press 0 to delete the message.";
            }

            case 3 -> {
                // Store Message
                return "Message successfully stored.";
            }

            default -> {
                return "Invalid choice. Please select 1, 2, or 3.";
            }
        }
    }

    // -------------------------------------------------------
    // 6. printMessages – returns all sent messages as a String
    // -------------------------------------------------------
    public static String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages have been sent yet.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("\n===== ALL SENT MESSAGES =====\n");
        for (Message m : sentMessages) {
            sb.append("Message ID   : ").append(m.messageID).append("\n");
            sb.append("Message Hash : ").append(m.messageHash).append("\n");
            sb.append("Recipient    : ").append(m.recipient).append("\n");
            sb.append("Message      : ").append(m.messageText).append("\n");
            sb.append("-----------------------------\n");
        }
        return sb.toString();
    }

    // -------------------------------------------------------
    // 7. returnTotalMessages – total number of messages sent
    // -------------------------------------------------------
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    // -------------------------------------------------------
    // GETTERS (needed by tests and MainApp)
    // -------------------------------------------------------
    public String getMessageID()   { return messageID; }
    public String getRecipient()   { return recipient; }
    public String getMessageText() { return messageText; }
    public String getMessageHash() { return messageHash; }
    public int    getNumMessagesSent() { return numMessagesSent; }

    // -------------------------------------------------------
    // Helper: validate message length (max 250 chars)
    // Returns "Message ready to send." or error string
    // -------------------------------------------------------
  
}

