package domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DriverTest {

    @Test
    void getName() {
        Restaurant restaurant = new Restaurant("Elite", true, "Nablus");
        Order order = new Order("qais@example.com", restaurant, "Nablus");
        Driver dr = new Driver("saad", order, "Available", 1, 35);

        String actualName = dr.getName();

        assertEquals("saad", actualName);
    }

    @Test
    void get_status() {
        Restaurant restaurant = new Restaurant("Elite", true, "Nablus");
        Order order = new Order("qais@example.com", restaurant, "Nablus");
        Driver dr = new Driver("saad", order, "Available", 1, 35);

        String actualStatus = dr.get_status();

        assertEquals("Available", actualStatus);
    }

    @Test
    void setStatus() {
        Restaurant restaurant = new Restaurant("Elite", true, "Nablus");
        Order order = new Order("qais@example.com", restaurant, "Nablus");
        Driver dr = new Driver("saad", order, "Available", 1, 35);

        dr.setStatus("busy");

        assertEquals("busy", dr.get_status());
    }

    @Test
    void getDistanceToPickup() {
        Restaurant restaurant = new Restaurant("Elite", true, "Nablus");
        Order order = new Order("qais@example.com", restaurant, "Nablus");
        Driver dr = new Driver("saad", order, "Available", 1, 35);

        double actualDistance = dr.getDistanceToPickup();

        assertEquals(1, actualDistance);
    }

    @Test
    void getEstimatedArrivalTime() {
        Restaurant restaurant = new Restaurant("Elite", true, "Nablus");
        Order order = new Order("qais@example.com", restaurant, "Nablus");
        Driver dr = new Driver("saad", order, "Available", 1, 35);

        double actualTime = dr.getEstimatedArrivalTime();

        assertEquals(35, actualTime);
    }

    @Test
    void isAvailable() {
        Restaurant restaurant = new Restaurant("Elite", true, "Nablus");
        Order order = new Order("qais@example.com", restaurant, "Nablus");
        Driver dr = new Driver("saad", order, "Available", 1, 35);

        boolean actualAvailability = dr.isAvailable();

        assertEquals(true, actualAvailability);
    }

    @Test
    void setOrderAssign() {
        Restaurant restaurant = new Restaurant("Elite", true, "Nablus");
        Order order = new Order("qais@example.com", restaurant, "Nablus");
        Driver driver = new Driver("Saad", null, "Available", 1.0, 35.0);

        driver.setOrderAssign(order);

        assertEquals(order, driver.getOrderAssign());
    }
}