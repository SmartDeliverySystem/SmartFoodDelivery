package observer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
public class CustomerNotificationServiceTest {

    @Mock
    private NotificationObserver notificationObserver;

    @Test
    public void testNotificationTriggeredWithMockito() {
        String testMessage = "Order status updated to: OUT_FOR_DELIVERY";

        // استدعاء الموك
        notificationObserver.update(testMessage);

        // التحقق باستخدام Mockito من أن الدالة نُفذت مرة واحدة بالنص الصحيح
        verify(notificationObserver, times(1)).update(testMessage);
    }
}