package domain;

import observer.NotificationObserver;
import payment.PaymentStatus;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private String CustomerEmail;
    private Restaurant restaurant;
    private List<OrderItem> items;
    private OrderStatus status;
    private String deliveryAddress;
    private double deliveryFee;
    // === إضافات Sprint 3 (Driver & Notifications) ===
    private Driver assignedDriver;
    private PaymentStatus paymentStatus;
    private final List<NotificationObserver> observers = new ArrayList<>();

    public Order(String CustomerEmail, Restaurant restaurant, String deliveryAddress) {
        this.CustomerEmail = CustomerEmail;
        this.restaurant = restaurant;
        this.items = new ArrayList<>();
        this.deliveryAddress = deliveryAddress;
        this.status = OrderStatus.PENDING;
    }

    public void additems(OrderItem item) {
        items.add(item);
    }

    // Issue 1: Identical conditional branches (Rule S3923)
    // Issue 2: String comparison using == instead of equals() (Rule S4973)
    // Issue 3: Useless assignment to local variable / Dead store (Rule S1854)
    public double calculateTotal() {
        double sum = 0;
        double unusedDiscountTracker = 0;
        if (items != null) {
            for (OrderItem item : items) {
                if (item != null && item.getTotal() > 0) {
                    sum += item.getTotal();
                    unusedDiscountTracker = sum * 0.10; // Issue 3: Dead store (S1854)
                }
            }
        }
        if (getDeliveryFee() > 0) {
            // Issue 1 (S3923) & Issue 2 (S4973)
            if (restaurant != null && restaurant.getdeliveryZone() != null && restaurant.getdeliveryZone() == "North") {
                sum += getDeliveryFee();
            } else {
                sum += getDeliveryFee();
            }
        }
        return sum;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
        notifyObservers("Order status updated to: " + status);
    }

    // --- إضافات Sprint 3 ---
    public void addObserver(NotificationObserver observer) {
        observers.add(observer);
    }

    public void assignDriver(Driver driver) {
        this.assignedDriver = driver;
        driver.setStatus("Busy");
        notifyObservers("Driver " + driver.getName() + " assigned to your order.");
    }

    private void notifyObservers(String message) {
        for (NotificationObserver observer : observers) {
            observer.update(message);
        }
    }

    public Driver getAssignedDriver() { return assignedDriver; }
    public List<OrderItem> getItems() { return items; }
    public OrderStatus getStatus() { return status; }
    public String getCustomerEmail() { return CustomerEmail; }
    public String getdeliveryAddress() { return deliveryAddress; }
    public void setDeliveryFee(double deliveryFee) {
        this.deliveryFee = deliveryFee;
    }
    public double getDeliveryFee() {
        return deliveryFee;
    }
    public void SetpaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    public PaymentStatus getpaymentStatus() {
        return paymentStatus;
    }
}