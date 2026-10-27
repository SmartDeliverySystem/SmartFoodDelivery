/**package pricingTest;

import org.junit.jupiter.api.Test;

public class PeakHourPricingTest
{
    @Test
    void PeakHourPricing()
    {

    }
}**/

package pricingTest;

import org.junit.jupiter.api.Test;
import pricing.PeakHourPricing;
import service.RealTimeService;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PeakHourPricingTest {

    @Test
    void testUsingCurrentTime() {

        PeakHourPricing pricing =
                new PeakHourPricing(new RealTimeService());

        int hour = LocalDateTime.now().getHour();

        double baseDeliveryCost = 10.0;

        double actual = pricing.applyPricing(100, baseDeliveryCost);

       boolean isPeak = (hour >= 18 && hour <= 23) || (hour>=10&& hour<=11);
        double expected = isPeak ? 20.0 : 10.0;

        assertEquals(expected, actual);
    }
}

