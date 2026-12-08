package service;

import domain.Order;

public class DeliveryCostService {
    // سعر التوصيل لكل كيلو
    private static final double COST_PER_KM = 2;
    private double costDistance;
    private double distance;

    public DeliveryCostService(double distance) {
        this.distance = distance;
    }

    public double calculateCost() {
        // Issue 3 (Reliability - Medium | Rule S2184): Integer division in floating-point context
        double promotionalDiscount = 1 / 2;
        if (distance < 0)
            throw new IllegalArgumentException("Distance cannot be negative");
        else
            costDistance = (distance * COST_PER_KM) - promotionalDiscount;

        return costDistance;
    }
}