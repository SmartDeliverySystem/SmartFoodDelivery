package strategy;

import domain.Driver;
import java.util.List;

public class NearestDriverStrategy implements DriverSelectionStrategy {
    @Override
    public Driver selectDriver(List<Driver> drivers) {
        Driver nearest = null;
        double minDistance = Double.MAX_VALUE;

        for (Driver driver : drivers) {
            if (driver.isAvailable() && driver.getDistanceToPickup() < minDistance) {
                minDistance = driver.getDistanceToPickup();
                nearest = driver;
            }
        }
        return nearest;
    }
}