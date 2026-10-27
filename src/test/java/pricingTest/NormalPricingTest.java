package pricingTest;
import domain.Menu;
import domain.Order;
import domain.OrderItem;
import domain.Restaurant;
import pricing.NormalPricing;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NormalPricingTest
{
    @Test
    void  NormalPricing()
    {
        NormalPricing Normal =new NormalPricing();
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        Menu m = new Menu("pizzahut", 25, true, "elite");
        OrderItem r=new OrderItem(m,3);
        i.additems(r);
        i.setDeliveryFee(5);
        double actualTotal = i.calculateTotal();
       double actual= Normal.applyPricing(actualTotal,i.getDeliveryFee());
        assertEquals(80,actual);
    }
}
