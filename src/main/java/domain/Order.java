package domain;

import observer.NotificationObserver;
import payment.PaymentStatus;
import service.DeliveryCostService;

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

    public double calculateTotal() {
        double sum = 0;
        for (OrderItem item : items) {
            sum += item.getTotal();
        }
        sum+=getDeliveryFee();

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
    public void setDeliveryFee(double deliveryFee)
    {
        this.deliveryFee=deliveryFee;
    }
    public double getDeliveryFee()
    {
        return deliveryFee;
    }
    public void SetpaymentStatus(PaymentStatus paymentStatus)
    {
        this.paymentStatus=paymentStatus;
    }
    public PaymentStatus getpaymentStatus()
    {
        return paymentStatus;
    }

}
