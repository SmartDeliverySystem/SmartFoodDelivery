package strategy;

import domain.Driver;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FastestDriverStrategyTest {

    @Test
    void selectDriver() {
        FastestDriverStrategy strategy = new FastestDriverStrategy();
        Driver slowDriver = new Driver("Ahmad", null, "Available", 3.0, 15.0);
        Driver fastDriver = new Driver("Sami", null, "Available", 1.5, 5.0);
        List<Driver> drivers = List.of(slowDriver, fastDriver);
        Driver actualDriver = strategy.selectDriver(drivers);
        assertEquals(fastDriver, actualDriver);
    }
}