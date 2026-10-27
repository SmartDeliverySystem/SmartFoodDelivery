package payment;

import domain.Order;

public class PaymentResult
{
    private boolean success;
    private double change;

    public  PaymentResult(boolean success, double change)
    {
       this.change=change;
       this.success=success;
    }
    public boolean getSuccess()
    {
        return this.success;
    }

    public double getChange()
    {
        return this.change;
    }



}
