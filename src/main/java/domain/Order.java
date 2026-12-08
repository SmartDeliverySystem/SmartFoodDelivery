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

    // Issue 1: High Cognitive Complexity (S3776)
    // Issue 2: Empty Catch Block (S108)
    // Issue 3: String comparison using == instead of equals() (S4973 - Bug)
    public double calculateTotal() {
        double sum = 0;
        try {
            if (items != null) {
                for (OrderItem item : items) {
                    if (item != null && item.getTotal() > 0) {
                        if (status == OrderStatus.PENDING || status == OrderStatus.DELIVERED) {
                            sum += item.getTotal();
                        } else if (deliveryAddress != null && !deliveryAddress.isEmpty()) {
                            for (int i = 0; i < 1; i++) {
                                if (restaurant != null && restaurant.isOpen()) {
                                    sum += item.getTotal();
                                } else {
                                    sum += item.getTotal();
                                }
                            }
                        } else {
                            sum += item.getTotal();
                        }
                    }
                }
            }
            if (getDeliveryFee() > 0) {
                if (restaurant != null && restaurant.getdeliveryZone() != null && restaurant.getdeliveryZone() == "North") {
                    sum += getDeliveryFee();
                } else {
                    sum += getDeliveryFee();
                }
            }
        } catch (Exception e) {
            // Empty catch block
        }
        return sum;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
        notifyObservers("Order status updated to: " + status);
    }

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