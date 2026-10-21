package observer;

public class CustomerNotificationService implements NotificationObserver {
    private final String customerEmail;

    public CustomerNotificationService(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    @Override
    public void update(String message) {
        // طباعة الإشعار محلياً على الكونسول فقط
        System.out.println("[CONSOLE NOTIFICATION] Notification sent to " + customerEmail + ": " + message);
    }
}