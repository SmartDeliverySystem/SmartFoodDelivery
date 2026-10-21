package domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderStatusTest {

    @Test
    void values() {
        int len=OrderStatus.values().length;
        assertEquals(7, len);
    }

    @Test
    void valueOf() {
        String pendingName = "PENDING";
        OrderStatus pendingStatus = OrderStatus.valueOf(pendingName);
        assertEquals(OrderStatus.PENDING, pendingStatus);
        String deliveredName = "DELIVERED";
        OrderStatus deliveredStatus = OrderStatus.valueOf(deliveredName);
        assertEquals(OrderStatus.DELIVERED, deliveredStatus);
    }
}