package payment;
import domain.Order;

/**public class CashPayment
{
    private double RemainingPayment;
    private boolean success;
    public PaymentResult CheckCash(Order order, double amountPaid)
    {
         if(order.calculateTotal()<=amountPaid)
         {
             success=true;
             RemainingPayment=amountPaid-order.calculateTotal();
            return new PaymentResult(success ,RemainingPayment);
         }
         else if(order.calculateTotal()>amountPaid)
         {
             success=false;
             RemainingPayment=0;
            return new PaymentResult(success ,RemainingPayment);
         }

        return new PaymentResult(false, 0);
    }
}**/
public class CashPayment {

    public PaymentResult checkCash(double finalTotal, double amountPaid) {

        if (!Double.isFinite(finalTotal)
                || !Double.isFinite(amountPaid)
                || finalTotal < 0
                || amountPaid < finalTotal) {
            return new PaymentResult(false, 0);
        }

        return new PaymentResult(true, amountPaid - finalTotal);
    }
}
