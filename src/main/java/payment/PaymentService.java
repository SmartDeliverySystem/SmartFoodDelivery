/**package payment;

import domain.Order;

public class PaymentService
{
        private final CashPayment cashPayment;
        public PaymentService()
        {
            cashPayment = new CashPayment();
        }
    public PaymentResult processPayment(Order order, double amountPaid)
    {
        PaymentResult pay= cashPayment.CheckCash(order,amountPaid);

      if(pay.getSuccess())
      {
          order.SetpaymentStatus(PaymentStatus.PAID);

      }
      else if(!pay.getSuccess())
      {
          order.SetpaymentStatus(PaymentStatus.FAILED);
      }

      return pay;
    }
}**/
package payment;

import domain.Order;

public class PaymentService {

    private final CashPayment cashPayment;

    public PaymentService() {
        cashPayment = new CashPayment();
    }

    public PaymentResult processPayment(
            Order order,
            double finalTotal,
            double amountPaid) {

        if (order == null) {
            return new PaymentResult(false, 0);
        }

        PaymentResult result =
                cashPayment.checkCash(finalTotal, amountPaid);

        if (result.getSuccess()) {
            order.SetpaymentStatus(PaymentStatus.PAID);
        } else {
            order.SetpaymentStatus(PaymentStatus.FAILED);
        }

        return result;
    }
}
