package strategy;

import domain.Driver;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DriverSelectionStrategyTest {

    @Test
    void selectDriver() {
        DriverSelectionStrategy strategy = new FastestDriverStrategy();
        List<Driver> drivers = List.of(
                new Driver("Ahmad", null, "Available", 3.0, 15.0),
                new Driver("Sami", null, "Available", 1.5, 5.0)
        );
        Driver selectedDriver = strategy.selectDriver(drivers);
        assertEquals("Sami", selectedDriver.getName());

    }
}