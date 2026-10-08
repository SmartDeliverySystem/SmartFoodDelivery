package domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RestaurantTest {

    @Test
    void getName() {
        Restaurant res=new Restaurant("Ameen",false,"Beita");
        String r=res.getName();
        assertEquals("Ameen",r);
    }

    @Test
    void isOpen() {
        Restaurant res=new Restaurant("Ameen",false,"Beita");
        boolean r=res.isOpen();
        assertEquals(false,r);
    }

    @Test
    void getdeliveryZone() {
        Restaurant res=new Restaurant("Ameen",false,"Beita");
        String r=res.getdeliveryZone();
        assertEquals("Beita",r);
    }
}