package domain;

import java.time.LocalDateTime;

public class ScheduledOrder extends Order {
    private LocalDateTime scheduledTime;

    public ScheduledOrder(String customerEmail, Restaurant restaurant, String deliveryAddress, LocalDateTime scheduledTime) {
        super(customerEmail, restaurant, deliveryAddress);
        if (scheduledTime.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Scheduled time must be in the future!");
        }
        this.scheduledTime = scheduledTime;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }
}