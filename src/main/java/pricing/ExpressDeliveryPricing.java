package pricing;

public class ExpressDeliveryPricing implements PricingStrategy
{
    // افترضت ان سعر التوصيل السريع=5
    private static final double EXPRESS = 5.0;
    public double applyPricing(double costTotal,double baseDeliveryCost)
    {
        return baseDeliveryCost + EXPRESS;
    }


}
