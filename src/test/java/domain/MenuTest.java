package domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MenuTest {

    @Test
    void getName() {
        Menu m=new Menu("qais", 25, true, "elite");
        assertEquals("qais",m.getName());

    }

    @Test
    void getPrice() {
        Menu m=new Menu("qais", 25, true, "elite");
        assertEquals(25,m.getPrice());
    }

    @Test
    void isAvailable() {
        Menu m=new Menu("qais", 25, true, "elite");
        assertEquals(true,m.isAvailable());
    }

    @Test
    void getRestaurantName() {
        Menu m=new Menu("qais", 25, true, "elite");
        assertEquals("elite",m.getRestaurantName());
    }
}