package repository;

import domain.Driver;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DriverRepositoryTest {

    @Test
    void getAllDrivers() {
        DriverRepository driverRepository = new DriverRepository();
        List<Driver> actualDrivers = driverRepository.getAllDrivers();
        assertEquals(3, actualDrivers.size());
    }
}