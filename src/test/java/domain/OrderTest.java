package domain;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void additems() {
        Restaurant r = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", r, "123");
        Menu m = new Menu("qais", 25, true, "elite");
        OrderItem t = new OrderItem(m, 3);
        i.additems(t);
        assertTrue(i.getItems().contains(t));
    }

    @Test
    void calculateTotal() {
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        Menu m = new Menu("qais", 25, true, "elite");
        Menu mw = new Menu("ali", 25, true, "yuu");
        Menu mq = new Menu("qaw", 25, true, "hjh");

        OrderItem r=new OrderItem(m,3);
        OrderItem re=new OrderItem(mw,3);
        OrderItem rr=new OrderItem(mq,3);

        i.additems(r);
        i.additems(re);
        i.additems(rr);
        i.setDeliveryFee(5);
        double actualTotal = i.calculateTotal();
        assertEquals(230.0,actualTotal);
    }

    @Test
    void setStatus() {
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        i.setStatus(OrderStatus.DELIVERED);
        assertEquals(OrderStatus.DELIVERED, i.getStatus());
    }

    @Test
    void getItems() {
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        Menu m = new Menu("qais", 25, true, "elite");

        OrderItem r = new OrderItem(m, 3);
        OrderItem rb = new OrderItem(m, 3);
        OrderItem rm = new OrderItem(m, 3);

        i.additems(r);
        i.additems(rb);
        i.additems(rm);

        List<OrderItem> expectedItems = List.of(r, rb, rm);
        List<OrderItem> actualItems = i.getItems();

        assertEquals(expectedItems, actualItems);
    }

    @Test
    void getStatus() {
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        OrderStatus actualStatus = i.getStatus();
        assertEquals(OrderStatus.PENDING,actualStatus);
    }

    @Test
    void getCustomerEmail() {
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        String actualEmail = i.getCustomerEmail();
        assertEquals("walee@gmail.com",actualEmail);
    }

    @Test
    void getdeliveryAddress() {
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        String actualAddress = i.getdeliveryAddress();
        assertEquals("123",actualAddress);
    }
    @Test
    void assignDriver() {
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order order = new Order("walee@gmail.com", e, "123");
        Driver driver = new Driver("Sami", null, "Available", 2.0, 10.0);

        order.assignDriver(driver);

        assertEquals(driver, order.getAssignedDriver());
        assertEquals("Busy", driver.get_status());
    }

    @Test
    void getAssignedDriver() {
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order order = new Order("walee@gmail.com", e, "123");
        Driver driver = new Driver("Sami", null, "Available", 2.0, 10.0);
        order.assignDriver(driver);

        Driver actualDriver = order.getAssignedDriver();

        assertEquals(driver, actualDriver);
    }

    @Test
    void addObserver() {
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order order = new Order("walee@gmail.com", e, "123");
        final boolean[] isNotified = {false};

        order.addObserver(message -> isNotified[0] = true);
        order.setStatus(OrderStatus.OUT_FOR_DELIVERY);

        assertTrue(isNotified[0]);
    }

    @Test
    void notifyObservers() {
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order order = new Order("walee@gmail.com", e, "123");
        Driver driver = new Driver("Sami", null, "Available", 2.0, 10.0);
        final boolean[] isNotified = {false};

        order.addObserver(message -> isNotified[0] = true);
        order.assignDriver(driver);

        assertTrue(isNotified[0]);
    }
}