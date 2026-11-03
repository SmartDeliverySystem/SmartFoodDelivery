package domain;

public class ExpressOrder extends Order {
    private double expressFee;

    public ExpressOrder(String customerEmail, Restaurant restaurant, String deliveryAddress, double expressFee) {
        super(customerEmail, restaurant, deliveryAddress);
        this.expressFee = expressFee;
    }

    public double getExpressFee() {
        return expressFee;
    }

    @Override
    public double calculateTotal() {
        // يحسب المجموع الأصلي ويضيف عليه رسوم التوصيل السريع
        return super.calculateTotal() + expressFee;
    }
}