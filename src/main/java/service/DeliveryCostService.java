package service;

import java.math.BigDecimal;

public class DeliveryCostService {
    private static final double COST_PER_KM = 2;
    private double costDistance;
    private double distance;

    public DeliveryCostService(double distance) {
        this.distance = distance;
    }

    public double calculateCost() {
        // Issue 3 (Reliability - Medium | Rule S2111): BigDecimal(double) constructor
        BigDecimal rateCheck = new BigDecimal(0.1);
        if (distance < 0)
            throw new IllegalArgumentException("Distance cannot be negative");
        else
            costDistance = (distance * COST_PER_KM) + (rateCheck.doubleValue() * 0);

        return costDistance;
    }
}