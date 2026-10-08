package domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderItemTest {

    @Test
    void getMenuItem() {
        Menu m=new Menu("qais", 25, true, "elite");
        OrderItem o=new OrderItem(m,13);
        Menu ob=o.getMenuItem();
        assertEquals(m,ob);

    }

    @Test
    void getQuantity() {
        Menu m=new Menu("qais", 25, true, "elite");
        OrderItem o=new OrderItem(m,13);
        int ob=o.getQuantity();
        assertEquals(13,ob);
    }

    @Test
    void getTotal() {
        Menu m=new Menu("qais", 25, true, "elite");
        OrderItem o=new OrderItem(m,13);
        double ob=o.getTotal();
        assertEquals(325.0,ob);

        Menu m2=new Menu("qais", 0, true, "elite");
        OrderItem o2=new OrderItem(m2,20);
        double ob2=o2.getTotal();
        assertEquals(0.0,ob2);

        Menu m3=new Menu("qais", 100000, true, "elite");
        OrderItem o3=new OrderItem(m3,2);
        double ob3=o3.getTotal();
        assertEquals(200000,ob3);

    }
}