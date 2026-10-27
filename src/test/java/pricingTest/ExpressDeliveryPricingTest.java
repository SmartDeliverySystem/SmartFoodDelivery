package pricingTest;

import domain.Menu;
import domain.Order;
import domain.OrderItem;
import domain.Restaurant;
import org.junit.jupiter.api.Test;
import pricing.ExpressDeliveryPricing;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExpressDeliveryPricingTest
{
    @Test
    void ExpressDeliveryPricing()
    {
        ExpressDeliveryPricing Express=new ExpressDeliveryPricing();
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        Menu m = new Menu("pizzahut", 25, true, "elite");
        OrderItem r=new OrderItem(m,3);
        i.additems(r);
        i.setDeliveryFee(5);
        double actualTotal = i.calculateTotal();
       double actual= Express.applyPricing(actualTotal,i.getDeliveryFee());
       i.setDeliveryFee(actual);
        assertEquals(10,actual);

assertEquals(85,i.calculateTotal());

    }
}
