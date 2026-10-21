package domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificationTest {

    @Test
    void getRecipientEmail() {
        Notification notification = new Notification("qais@gmail.com", "order rejected");

        String actualEmail = notification.getRecipientEmail();

        assertEquals("qais@gmail.com", actualEmail);
    }

    @Test
    void getMessage() {
        Notification notification = new Notification("qais@gmail.com", "order rejected");

        String actualMessage = notification.getMessage();

        assertEquals("order rejected", actualMessage);
    }
}