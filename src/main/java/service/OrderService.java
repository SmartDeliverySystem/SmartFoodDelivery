package service;
import domain.Order;
import domain.OrderItem;
import domain.OrderStatus;
import domain.Restaurant;

import static domain.OrderStatus.CANCELLED;
import static domain.OrderStatus.PENDING;


public class OrderService
{

   private Order order;
    private Restaurant restaurant;
    private String deliveryAddress;

    private static final double MIN_ORDER_VALUE = 10.0;

    public OrderService(Order order, Restaurant restaurant, String deliveryAddress) {
        this.order = order;
        this.restaurant = restaurant;
        this.deliveryAddress = deliveryAddress;
    }

    public Order checkOrder()
    {

        // 1. Check if restaurant is open
        if (!restaurant.isOpen())
        {
            throw new IllegalArgumentException("The restaurant is closed");
        }
        // 2. Check if order is empty
        if (order.getItems() == null || order.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order cannot be empty");
        }

        // 3. Check quantity and availability
        for (OrderItem item : order.getItems()) {

            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException(
                        "Invalid quantity for "
                                + item.getMenuItem().getName());
            }

            if (!item.getMenuItem().isAvailable()) {
                throw new IllegalArgumentException(
                        item.getMenuItem().getName()
                                + " is not available");
            }
        }

        // 4. Check delivery address
        if (deliveryAddress == null || deliveryAddress.trim().isEmpty())
        {
            throw new IllegalArgumentException("Invalid delivery address");
        }
        String addressZone = deliveryAddress.split(",", 2)[0].trim();

        if (!addressZone.equalsIgnoreCase(restaurant.getdeliveryZone().trim())) {
            throw new IllegalArgumentException(
                    "Delivery address is outside the delivery zone"
            );
        }
        // 5. Check minimum order value
        if (order.calculateTotal() < MIN_ORDER_VALUE)
        {
            throw new IllegalArgumentException(
                    "Order total is below minimum value");
        }
        return order;
    }
    public void cancelOrder()
    {
       if(order.getStatus()==OrderStatus.PENDING)
       {
 order.setStatus(CANCELLED);
       }
       else
           throw new IllegalArgumentException("Cancellation is not permitted");
    }

}
