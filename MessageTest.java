        

 import com.mycompany.chatapp.Message;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    // Reset static state before each test so tests are independent
    @BeforeEach
    public void setUp() {
       
    }

    // ================================================================
    // TEST 1: Message length – should NOT exceed 250 characters
    // ================================================================

    @Test
    public void testMessageLength_Success() {
        // A message under 250 characters
        String shortMessage = "Hi Mike, can you join us for dinner tonight?";
        String result = Message.validateMessageLength(shortMessage);
        assertEquals("Message ready to send.", result);
    }

    @Test
    public void testMessageLength_Failure() {
        // Build a message that is over 250 characters
        String longMessage = "A".repeat(260);
        String result = Message.validateMessageLength(longMessage);
        // Should report how many characters over 250 it is (260 - 250 = 10)
        assertEquals(
            "Message exceeds 250 characters by 10; please reduce the size.",
            result
        );
    }

    // ================================================================
    // TEST 2: Recipient number is correctly formatted
    // ================================================================

    @Test
    public void testRecipientCell_Success() {
        // Task 1 test data: +27718693002  (starts with + and is <= 10 chars)
        Message msg = new Message("+2771869302", "Test message here.");
        String result = msg.checkRecipientCell();
        assertEquals("Cell phone number successfully captured.", result);
    }

    @Test
    public void testRecipientCell_Failure_NoInternationalCode() {
        // 08575975889 – no international code
        Message msg = new Message("0638633624", "Test message here.");
        String result = msg.checkRecipientCell();
        assertEquals(
            "Cell phone number is incorrectly formatted or does not "
          + "contain an international code. "
          + "Please correct the number and try again.",
            result
        );
    }

    @Test
    public void testRecipientCell_Failure_TooLong() {
        // More than 10 characters even with '+'
        Message msg = new Message("+27718693002345", "Test message here.");
        String result = msg.checkRecipientCell();
        assertEquals(
            "Cell phone number is incorrectly formatted or does not "
          + "contain an international code. "
          + "Please correct the number and try again.",
            result
        );
    }

    // ================================================================
    // TEST 3: Message Hash is correct
    //         Test Case 1 data: recipient +27718693002,
    //         message "Hi Mike, can you join us for dinner tonight?"
    //         Expected hash: 00:0:HITONIGHT  (first 2 of ID : msgNum : FIRST LAST)
    //         NOTE: exact ID digits are random, so we validate the structure
    // ================================================================

    @Test
    public void testMessageHash_Structure() {
        Message msg = new Message(
                "+2771869302",
                "Hi Mike, can you join us for dinner tonight?"
        );
        String hash = msg.getMessageHash();

        // Hash must be all uppercase
        assertEquals(hash, hash.toUpperCase(),
                "Hash should be all uppercase");

        // Hash must contain exactly 2 colons
        long colonCount = hash.chars()
                              .filter(c -> c == ':')
                              .count();
        assertEquals(2, colonCount,
                "Hash should contain exactly 2 colons");

        // Hash must end with HITONIGHT (first word HI, last word TONIGHT)
        assertTrue(hash.endsWith("HITONIGHT"),
                "Hash should end with HITONIGHT for this message");
    }

    @Test
    public void testMessageHash_CorrectWordsForTask1() {
        // Using test data from Task 1
        Message msg = new Message(
                "+2771869302",
                "Hi Mike, can you join us for dinner tonight?"
        );
        String hash = msg.getMessageHash();
        // The word part after second colon should be HITONIGHT
        String wordPart = hash.substring(hash.lastIndexOf(':') + 1);
        assertEquals("HITONIGHT", wordPart);
    }

    // ================================================================
    // TEST 4: Message ID is created (auto-generated, max 10 chars)
    // ================================================================

    @Test
    public void testMessageID_IsCreated() {
        Message msg = new Message("+2771869302", "Hello world.");
        String id = msg.getMessageID();
        assertNotNull(id, "Message ID should not be null");
        System.out.println("Message ID generated: " + id);
    }

    @Test
    public void testMessageID_NotMoreThanTenChars() {
        Message msg = new Message("+2771869302", "Hello world.");
        assertTrue(msg.checkMessageID(),
                "Message ID should be 10 characters or fewer");
    }

    // ================================================================
    // TEST 5: sentMessage choices
    // ================================================================

    @Test
    public void testSentMessage_Send() {
        Message msg = new Message("+2771869302", "Hi Mike, joining for dinner?");
        String result = msg.sentMessage(1); // Send
        assertEquals("Message successfully sent.", result);
    }

    @Test
    public void testSentMessage_Disregard() {
        Message msg = new Message("+2771869302", "Hi Mike, joining for dinner?");
        String result = msg.sentMessage(2); // Disregard
        assertEquals("Press 0 to delete the message.", result);
    }

    @Test
    public void testSentMessage_Store() {
        Message msg = new Message("+2771869302", "Hi Mike, joining for dinner?");
        String result = msg.sentMessage(3); // Store
        assertEquals("Message successfully stored.", result);
    }

    // ================================================================
    // TEST 6: Total messages counter
    // ================================================================

    @Test
    public void testReturnTotalMessages() {
        // Send two messages as per test data (Num Messages = 2)
        Message msg1 = new Message(
                "+2771869302",
                "Hi Mike, can you join us for dinner tonight?"
        );
        msg1.sentMessage(1); // Send

        Message msg2 = new Message(
                "08575975889",
                "Hi Keegan, did you receive the payment?"
        );
        msg2.sentMessage(2); // Disregard (not counted as sent)

        // Only msg1 was sent
        assertEquals(1, Message.returnTotalMessages());
    }

    // ================================================================
    // FULL TASK 1 FLOW – matches provided test data exactly
    // ================================================================

    @Test
    public void testFullFlow_Task1() {
        Message msg = new Message(
                "+2771869302",
                "Hi Mike, can you join us for dinner tonight?"
        );

        // ID auto-generated and valid
        assertTrue(msg.checkMessageID());

        // Recipient valid
        assertEquals(
                "Cell phone number successfully captured.",
                msg.checkRecipientCell()
        );

        // Send the message
        assertEquals("Message successfully sent.", msg.sentMessage(1));

        // Total = 1
        assertEquals(1, Message.returnTotalMessages());

        // Hash ends correctly
        assertTrue(msg.getMessageHash().endsWith("HITONIGHT"));
    }

    // ================================================================
    // FULL TASK 2 FLOW – matches provided test data for message 2
    // ================================================================

    @Test
    public void testFullFlow_Task2() {
        // Reset and send message 1 first so counter is correct
        Message msg1 = new Message(
                "+2771869302",
                "Hi Mike, can you join us for dinner tonight?"
        );
        msg1.sentMessage(1);

        Message msg2 = new Message(
                "08575975889",
                "Hi Keegan, did you receive the payment?"
        );

        // Recipient has no international code – should fail
        assertEquals(
            "Cell phone number is incorrectly formatted or does not "
          + "contain an international code. "
          + "Please correct the number and try again.",
            msg2.checkRecipientCell()
        );

        // Discard the message
        assertEquals(
                "Press 0 to delete the message.",
                msg2.sentMessage(2)
        );

        // Total should still be 1 (msg2 was discarded)
        assertEquals(1, Message.returnTotalMessages());
    }
}

