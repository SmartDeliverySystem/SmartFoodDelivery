package repository;

import domain.Driver;
import java.util.ArrayList;
import java.util.List;

public class DriverRepository {
    private final List<Driver> drivers = new ArrayList<>();

    public DriverRepository() {
        // سائقين وهميين للاختبار
        drivers.add(new Driver("Ahmad (Driver 1)", null, "Available", 3.0, 8.0));
        drivers.add(new Driver("Sami (Driver 2)", null, "Available", 1.5, 12.0));
        drivers.add(new Driver("Khaled (Driver 3)", null, "Busy", 0.5, 4.0));
    }

    public List<Driver> getAllDrivers() {
        return drivers;
    }
}