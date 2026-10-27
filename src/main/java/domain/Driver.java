package domain;

public class Driver {
    private String name;
    private Order order_assign;
    private String status; // "Available" or "Busy"
    private double distanceToPickup;
    private double estimatedArrivalTime;

    public Driver(String name, Order order_assign, String status, double distanceToPickup, double estimatedArrivalTime) {
        this.name = name;
        this.order_assign = order_assign;
        this.status = status;
        this.distanceToPickup = distanceToPickup;
        this.estimatedArrivalTime = estimatedArrivalTime;
    }

    public String getName() { return name; }
    public String get_status() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getDistanceToPickup() { return distanceToPickup; }
    public double getEstimatedArrivalTime() { return estimatedArrivalTime; }
    public boolean isAvailable() { return "Available".equalsIgnoreCase(status); }
    public void setOrderAssign(Order order) { this.order_assign = order; }
    public Order getOrderAssign() {
        return order_assign;
    }
}
