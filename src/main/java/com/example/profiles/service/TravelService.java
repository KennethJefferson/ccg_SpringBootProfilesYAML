package com.example.profiles.service;

/**
 * Travel Service Interface.
 *
 * This interface defines the contract for travel services.
 * Different implementations can be activated based on Spring profiles.
 *
 * Implementations:
 * - RoadwayTravelService: Activated with 'roadway' profile (default)
 * - AirwayTravelService: Activated with 'airways' profile
 */
public interface TravelService {

    /**
     * Returns the type of travel this service provides.
     *
     * @return A string describing the travel type
     */
    String getTravelType();

    /**
     * Gets the estimated travel time for a given distance.
     *
     * @param distanceKm Distance in kilometers
     * @return Estimated travel time in hours
     */
    double getEstimatedTravelTime(double distanceKm);

    /**
     * Gets the cost per kilometer for this travel type.
     *
     * @return Cost per kilometer
     */
    double getCostPerKm();
}
