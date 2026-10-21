package observer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificationObserverTest {

    @Test
    void update() {
        NotificationObserver observer = new CustomerNotificationService("qais@gmail.com");
        assertDoesNotThrow(() -> observer.update("Order status updated"));
    }
}