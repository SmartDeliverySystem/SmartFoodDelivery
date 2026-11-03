package domain;

public class ElectricVehicleDriver extends Driver {
    private int batteryPercentage;

    public ElectricVehicleDriver(String name, Order order_assign, String status, double distanceToPickup, double estimatedArrivalTime, int batteryPercentage) {
        super(name, order_assign, status, distanceToPickup, estimatedArrivalTime);
        this.batteryPercentage = batteryPercentage;
    }

    public int getBatteryPercentage() {
        return batteryPercentage;
    }
}