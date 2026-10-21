package domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MenuTest {

    @Test
    void getName() {
        Menu m=new Menu("qais", 25, true, "elite");
        String actualName = m.getName();
        assertEquals("qais",actualName);

    }

    @Test
    void getPrice() {
        Menu m=new Menu("qais", 25, true, "elite");
        double actualPrice = m.getPrice();
        assertEquals(25,actualPrice);
    }

    @Test
    void isAvailable() {
        Menu m=new Menu("qais", 25, true, "elite");
        boolean actualAvailable = m.isAvailable();
        assertEquals(true,actualAvailable);
    }

    @Test
    void getRestaurantName() {
        Menu m=new Menu("qais", 25, true, "elite");
        String actualRestaurantName = m.getRestaurantName();
        assertEquals("elite",actualRestaurantName);
    }
}