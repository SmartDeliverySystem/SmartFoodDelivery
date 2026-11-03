package domain;

public class StandardOrder extends Order {
    public StandardOrder(String customerEmail, Restaurant restaurant, String deliveryAddress) {
        super(customerEmail, restaurant, deliveryAddress);
    }
}