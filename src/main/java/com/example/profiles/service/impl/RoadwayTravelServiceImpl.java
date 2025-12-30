package com.example.profiles.service.impl;

import com.example.profiles.service.TravelService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

/**
 * Roadway Travel Service Implementation.
 *
 * This service is activated when the 'roadway' profile is active.
 * It is also the default implementation when no specific profile is set.
 *
 * Usage:
 * - Set spring.profiles.active=roadway in application.properties
 * - Or use command line: --spring.profiles.active=roadway
 * - Or this is the default when no travel profile is specified
 */
@Service
@Profile({"roadway", "default"})
public class RoadwayTravelServiceImpl implements TravelService {

    private static final double AVERAGE_SPEED_KMH = 80.0;  // Average road speed
    private static final double COST_PER_KM = 0.50;        // Cost per kilometer

    @Override
    public String getTravelType() {
        return "This is a ROADWAY travel service - Ground transportation via highways and roads";
    }

    @Override
    public double getEstimatedTravelTime(double distanceKm) {
        // Time = Distance / Speed
        return distanceKm / AVERAGE_SPEED_KMH;
    }

    @Override
    public double getCostPerKm() {
        return COST_PER_KM;
    }

    @Override
    public String toString() {
        return "RoadwayTravelService{" +
                "averageSpeed=" + AVERAGE_SPEED_KMH + " km/h, " +
                "costPerKm=$" + COST_PER_KM +
                '}';
    }
}
