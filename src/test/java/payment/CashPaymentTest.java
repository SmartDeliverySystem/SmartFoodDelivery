package payment;

import domain.Menu;
import domain.Order;
import domain.OrderItem;
import domain.Restaurant;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CashPaymentTest
{
    @Test
    public void CheckCashGreaterThan()
    {
        CashPayment cp=new CashPayment();
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        Menu m = new Menu("pizzahut", 25, true, "elite");
        OrderItem r=new OrderItem(m,3);
        i.additems(r);
        i.setDeliveryFee(5);
        PaymentResult res= cp.checkCash(i.calculateTotal(),90);
       assertEquals(true,res.getSuccess());
       assertEquals(10,res.getChange());
    }

    @Test
    public void CheckCashBelow()
    {
        CashPayment cp=new CashPayment();
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        Menu m = new Menu("pizzahut", 25, true, "elite");
        OrderItem r=new OrderItem(m,3);
        i.additems(r);
        i.setDeliveryFee(5);
        PaymentResult res= cp.checkCash(i.calculateTotal(),70);
        assertEquals(false,res.getSuccess());
        assertEquals(0,res.getChange());
    }


    @Test
    public void CheckCashEqual()
    {
        CashPayment cp=new CashPayment();
        Restaurant e = new Restaurant("noor", true, "awarta");
        Order i = new Order("walee@gmail.com", e, "123");
        Menu m = new Menu("pizzahut", 25, true, "elite");
        OrderItem r=new OrderItem(m,3);
        i.additems(r);
        i.setDeliveryFee(5);
        PaymentResult res= cp.checkCash(i.calculateTotal(),80);
        assertEquals(true,res.getSuccess());
        assertEquals(0,res.getChange());
    }

}
