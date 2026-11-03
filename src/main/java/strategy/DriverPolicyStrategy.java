package strategy;

import domain.Driver;

public interface DriverPolicyStrategy {
    boolean canDeliver(Driver driver, double distanceKm);
}