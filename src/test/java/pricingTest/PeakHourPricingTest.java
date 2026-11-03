package pricingTest;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pricing.PeakHourPricing;
import service.TimeService;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PeakHourPricingTest {

    @Mock
    private TimeService timeService;

    @Test
    void testPeakHourPricingWithMockito() {
        // Arrange: محاكاة تثبيت الوقت على الساعة 19:00 (ساعة ذروة)
        LocalDateTime peakTime = LocalDateTime.of(2026, 11, 3, 19, 0);
        when(timeService.now()).thenReturn(peakTime);

        PeakHourPricing pricing = new PeakHourPricing(timeService);
        double baseDeliveryCost = 10.0;

        // Act
        double actualCost = pricing.applyPricing(100.0, baseDeliveryCost);

        // Assert: السعر يتضاعف في وقت الذروة ليصبح 20.0
        assertEquals(20.0, actualCost);
    }

    @Test
    void testNonPeakHourPricingWithMockito() {
        // Arrange: محاكاة تثبيت الوقت على الساعة 14:00 (ساعة عادية)
        LocalDateTime normalTime = LocalDateTime.of(2026, 11, 3, 14, 0);
        when(timeService.now()).thenReturn(normalTime);

        PeakHourPricing pricing = new PeakHourPricing(timeService);
        double baseDeliveryCost = 10.0;

        // Act
        double actualCost = pricing.applyPricing(100.0, baseDeliveryCost);

        // Assert: السعر يبقى كما هو 10.0
        assertEquals(10.0, actualCost);
    }
}