package service;

import domain.Driver;
import domain.Order;
import repository.DriverRepository;
import strategy.DriverSelectionStrategy;

import java.util.List;

public class DeliveryAssignmentService {
    private final DriverRepository driverRepository;

    public DeliveryAssignmentService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public boolean assignDriver(Order order, DriverSelectionStrategy strategy) {
        List<Driver> drivers = driverRepository.getAvailableDrivers();
        Driver selectedDriver = strategy.selectDriver(drivers);

        if (selectedDriver != null && selectedDriver.isAvailable()) {
            order.assignDriver(selectedDriver);
            selectedDriver.setOrderAssign(order);
            return true;
        } else {
            System.out.println("Driver Assignment Failed: No available drivers.");
            return false;
        }
    }
}