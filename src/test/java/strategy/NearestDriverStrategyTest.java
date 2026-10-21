package strategy;

import domain.Driver;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NearestDriverStrategyTest {

    @Test
    void selectDriver() {
        NearestDriverStrategy strategy = new NearestDriverStrategy();
        Driver farDriver = new Driver("Ahmad", null, "Available", 5.0, 10.0);
        Driver nearDriver = new Driver("Sami", null, "Available", 1.2, 10.0);
        List<Driver> drivers = List.of(farDriver, nearDriver);
        Driver actualDriver = strategy.selectDriver(drivers);
        assertEquals(nearDriver, actualDriver);
    }
}