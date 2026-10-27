package pricing;
import service.TimeService;
public class PeakHourPricing implements PricingStrategy
{
    // هذا الكلاس يختار الوقت حسب الساعة الي موجودة على الجهاز
    private TimeService timeService;
    public PeakHourPricing(TimeService timeService) {
        this.timeService = timeService;
    }
    public double applyPricing(double costTotal,double baseDeliveryCost)
    {
        int hour = timeService.now().getHour();
        boolean isPeak = (hour >= 18 && hour <= 23) || (hour>=10&& hour<=11);
        return isPeak ? baseDeliveryCost * 2 : baseDeliveryCost;
    }
}
