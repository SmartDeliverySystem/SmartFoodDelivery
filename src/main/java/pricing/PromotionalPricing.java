package pricing;

public class PromotionalPricing implements PricingStrategy
{
   // نسبة الخصم اذا اشترى الزبون اكثر من 100 هي 40%
   private static final double DISCOUNT_PERCENT = 40.0;
    private static final double MINIMUM_FOOD_TOTAL = 100.0;

    @Override
    public double applyPricing(double costTotal, double deliveryCost)
    {

        double foodTotal = costTotal - deliveryCost;

        if (foodTotal > MINIMUM_FOOD_TOTAL) {
            double discountedFood =
                    foodTotal * (1 - DISCOUNT_PERCENT / 100.0);

            return discountedFood + deliveryCost;
        }

        return costTotal;
    }
}
