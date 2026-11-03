package domain;

public class CarDriver extends Driver {
    public CarDriver(String name, Order order_assign, String status, double distanceToPickup, double estimatedArrivalTime) {
        super(name, order_assign, status, distanceToPickup, estimatedArrivalTime);
    }
}