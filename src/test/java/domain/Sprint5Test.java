package domain;

import org.junit.jupiter.api.Test;
import strategy.BicyclePolicyStrategy;
import strategy.ElectricVehiclePolicyStrategy;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class Sprint5Test {

    @Test
    public void testExpressOrderTotal() {
        ExpressOrder order = new ExpressOrder("qais@example.com", null, "Jerusalem", 5.0);
        order.setDeliveryFee(10.0);
        assertEquals(15.0, order.calculateTotal());
    }

    @Test
    public void testScheduledOrderInvalidTime() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ScheduledOrder("qais@example.com", null, "Jerusalem", LocalDateTime.now().minusDays(1));
        });
    }

    @Test
    public void testBicycleStrategy() {
        BicycleDriver driver = new BicycleDriver("Ahmad", null, "Available", 1.0, 5.0);
        BicyclePolicyStrategy strategy = new BicyclePolicyStrategy();

        // نمرر كائن السائق driver أولاً، ثم المسافة
        assertTrue(strategy.canDeliver(driver, 2.0));  // مسافة 2 كم -> مقبول
        assertFalse(strategy.canDeliver(driver, 5.0)); // مسافة 5 كم -> مرفوض
    }

    @Test
    public void testElectricVehicleBatteryStrategy() {
        ElectricVehicleDriver lowBatteryDriver = new ElectricVehicleDriver("Sami", null, "Available", 1.0, 5.0, 15);
        ElectricVehiclePolicyStrategy strategy = new ElectricVehiclePolicyStrategy();

        assertFalse(strategy.canDeliver(lowBatteryDriver, 3.0)); // بطارية 15% -> مرفوض
    }
}