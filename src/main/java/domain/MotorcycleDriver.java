package domain;

public class MotorcycleDriver extends Driver {
    public MotorcycleDriver(String name, Order order_assign, String status, double distanceToPickup, double estimatedArrivalTime) {
        super(name, order_assign, status, distanceToPickup, estimatedArrivalTime);
    }
}