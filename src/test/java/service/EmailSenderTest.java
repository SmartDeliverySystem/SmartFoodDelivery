package service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@ExtendWith(MockitoExtension.class)
public class EmailSenderTest {

    @Test
    public void testSendEmailDoesNotThrowException() {
        // Arrange
        String recipient = "test.user@example.com";
        String subject = "Test Subject";
        String body = "Test Body Content";

        // Act & Assert
        // نتحقق من أن الدالة تعمل وتنطلق دون أن تتسبب في انهيار (Crash) للبرنامج
        assertDoesNotThrow(() -> {
            EmailSender.sendEmail(recipient, subject, body);
        });
    }
}