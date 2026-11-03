package observer;

import service.EmailSender;

public class CustomerNotificationService implements NotificationObserver {
    private final String customerEmail;

    public CustomerNotificationService(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    @Override
    public void update(String message) {
        // 1. إشعار الكونسول
        System.out.println("[CONSOLE NOTIFICATION] Notification sent to " + customerEmail + ": " + message);

        // 2. إرسال إيميل حقيقي عبر Jakarta
        String subject = "Smart Food Delivery - Order Update";
        EmailSender.sendEmail(customerEmail, subject, message);
    }
}