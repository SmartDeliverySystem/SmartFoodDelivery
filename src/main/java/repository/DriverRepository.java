package repository;

import domain.*;
import java.util.ArrayList;
import java.util.List;

public class DriverRepository {
    private List<Driver> drivers = new ArrayList<>();

    public DriverRepository() {
        // إضافة سائقين يمثلون التعددية الشكلية (Polymorphism) لـ Sprint 5
        drivers.add(new BicycleDriver("Ahmad (Bike Driver)", null, "Available", 1.0, 5.0));
        drivers.add(new ElectricVehicleDriver("Omar (EV Driver)", null, "Available", 1.5, 6.0, 15));
        drivers.add(new MotorcycleDriver("Khaled (Moto Driver)", null, "Available", 2.0, 8.0));
        drivers.add(new CarDriver("Sami (Car Driver)", null, "Available", 0.5, 3.0));
    }

    // الدالة الخاصة بالسائقين المتاحين
    public List<Driver> getAvailableDrivers() {
        List<Driver> available = new ArrayList<>();
        for (Driver d : drivers) {
            if (d.isAvailable()) {
                available.add(d);
            }
        }
        return available;
    }

    // الدالة المطلوبة لكلاسات التست و DeliveryAssignmentService
    public List<Driver> getAllDrivers() {
        return drivers;
    }
}