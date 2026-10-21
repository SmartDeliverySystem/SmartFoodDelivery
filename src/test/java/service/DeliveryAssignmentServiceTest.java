package service;

import domain.Driver;
import domain.Order;
import domain.Restaurant;
import org.junit.jupiter.api.Test;
import repository.DriverRepository;
import strategy.DriverSelectionStrategy;

import static org.junit.jupiter.api.Assertions.*;

class DeliveryAssignmentServiceTest {

    @Test
    void assignDriver() {
        DriverRepository driverRepository = new DriverRepository();
        DeliveryAssignmentService deliveryAssignmentService = new DeliveryAssignmentService(driverRepository);
        Restaurant restaurant = new Restaurant("noor", true, "awarta");
        Order order = new Order("walee@gmail.com", restaurant, "123");
        DriverSelectionStrategy strategy = drivers -> drivers.stream()
                .filter(Driver::isAvailable)
                .findFirst()
                .orElse(null);

        boolean isAssigned = deliveryAssignmentService.assignDriver(order, strategy);

        assertTrue(isAssigned);
    }
}