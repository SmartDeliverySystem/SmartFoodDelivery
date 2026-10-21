package observer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerNotificationServiceTest {

    @Test
    void update() {
        CustomerNotificationService service = new CustomerNotificationService("qais@gmail.com");
        String message = "Order status updated to: DELIVERED";
        assertDoesNotThrow(() -> service.update(message));
    }
}