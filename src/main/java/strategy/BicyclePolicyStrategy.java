package strategy;

import domain.Driver;

/**
 * Strategy implementation for verifying delivery policies related to Bicycle Drivers.
 * Evaluates whether a bicycle driver meets the constraints required for a delivery,
 * specifically ensuring the distance does not exceed the safe limit for bicycles.
 *
 * @author Qais
 * @version 1.0
 */
public class BicyclePolicyStrategy implements DriverPolicyStrategy {

    /**
     * The maximum allowable delivery distance in kilometers for a bicycle driver.
     */
    private static final double MAX_BICYCLE_DISTANCE = 3.0;

    /**
     * Determines whether the assigned driver can fulfill the delivery based on vehicle limits.
     *
     * @param driver     The driver evaluated for the delivery task.
     * @param distanceKm The total delivery distance in kilometers.
     * @return true if the driver is available and the distance is within 3.0 km; false otherwise.
     */
    @Override
    public boolean canDeliver(Driver driver, double distanceKm) {
        return driver.isAvailable() && distanceKm <= MAX_BICYCLE_DISTANCE;
    }
}