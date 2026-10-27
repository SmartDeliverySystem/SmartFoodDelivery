package pricing;

public class NormalPricing implements PricingStrategy
{
    public double applyPricing(double grandTotal,double baseDeliveryCost)
    {
      return grandTotal;
    }
}
