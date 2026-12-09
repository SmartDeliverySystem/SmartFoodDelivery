package service;

import java.math.BigDecimal;

public class DeliveryCostService {
    private static final double COST_PER_KM = 2.0;
    private final double distance;

    public DeliveryCostService(double distance) {
        this.distance = distance;
    }

    public double calculateCost() {
        if (distance < 0) {
            throw new IllegalArgumentException("Distance cannot be negative");
        }
        BigDecimal costDistance = BigDecimal.valueOf(distance * COST_PER_KM);
        return costDistance.doubleValue();
    }
}