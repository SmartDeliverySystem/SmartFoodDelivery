package domain;

public class BicycleDriver extends Driver {
    public BicycleDriver(String name, Order order_assign, String status, double distanceToPickup, double estimatedArrivalTime) {
        super(name, order_assign, status, distanceToPickup, estimatedArrivalTime);
    }
}