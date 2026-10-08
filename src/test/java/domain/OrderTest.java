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
        assertEquals(225.0,i.calculateTotal());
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

        assertEquals(expectedItems, i.getItems());
    }

    @Test
    void getStatus() {
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        assertEquals(OrderStatus.PENDING,i.getStatus());
    }

    @Test
    void getCustomerEmail() {
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        assertEquals("walee@gmail.com",i.getCustomerEmail());
    }

    @Test
    void getdeliveryAddress() {
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        assertEquals("123",i.getdeliveryAddress());
    }
}