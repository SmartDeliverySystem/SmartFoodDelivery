package domain;
import org.junit.jupiter.api.Test;
import service.DeliveryCostService;
import static org.junit.jupiter.api.Assertions.*;
public class DeliveryCostServiceTest
{
    @Test
    void calculateCost()
    {
        DeliveryCostService deliveryCost1=new DeliveryCostService(2);
      double actualCost=  deliveryCost1.calculateCost();
      assertEquals(4,actualCost);

    }
    @Test
    void InValidDistance()
    {
        DeliveryCostService deliveryCost2=new DeliveryCostService(-1);
        assertThrows(
                IllegalArgumentException.class,
                () -> deliveryCost2.calculateCost()
        );
    }
}
