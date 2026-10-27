package pricingTest;
import domain.Menu;
import domain.Order;
import domain.OrderItem;
import domain.Restaurant;
import org.junit.jupiter.api.Test;
import pricing.PromotionalPricing;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PromotionalPricingTest
{
 /**   @Test
    void constructor_discountOver100()
    {
        assertThrows(IllegalArgumentException.class, () ->
                new PromotionalPricing(150));
    }
    @Test
    void constructor_discountOver0()
    {
        assertThrows(IllegalArgumentException.class, () ->
                new PromotionalPricing(-2));
    }**/
    @Test
    void applyPricing()
    {
        PromotionalPricing prom=new PromotionalPricing();
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        Menu m = new Menu("pizzahut", 30, true, "elite");
        OrderItem r=new OrderItem(m,4);
        i.additems(r);
        i.setDeliveryFee(5);
        double actual=prom.applyPricing(i.calculateTotal(),i.getDeliveryFee());
        assertEquals(77,actual);
    }


}
