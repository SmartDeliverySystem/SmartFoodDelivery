package strategy;

import domain.Driver;
import domain.ElectricVehicleDriver;

public class ElectricVehiclePolicyStrategy implements DriverPolicyStrategy {
    @Override
    public boolean canDeliver(Driver driver, double distanceKm) {
        if (driver instanceof ElectricVehicleDriver) {
            ElectricVehicleDriver ev = (ElectricVehicleDriver) driver;
            return ev.isAvailable() && ev.getBatteryPercentage() >= 20;
        }
        return driver.isAvailable();
    }
}