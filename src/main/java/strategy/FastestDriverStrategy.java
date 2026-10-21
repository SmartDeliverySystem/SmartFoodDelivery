package strategy;

import domain.Driver;
import java.util.List;

public class FastestDriverStrategy implements DriverSelectionStrategy {
    @Override
    public Driver selectDriver(List<Driver> drivers) {
        Driver fastest = null;
        double minTime = Double.MAX_VALUE;

        for (Driver driver : drivers) {
            if (driver.isAvailable() && driver.getEstimatedArrivalTime() < minTime) {
                minTime = driver.getEstimatedArrivalTime();
                fastest = driver;
            }
        }
        return fastest;
    }
}