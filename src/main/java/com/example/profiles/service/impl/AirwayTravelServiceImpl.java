package com.example.profiles.service.impl;

import com.example.profiles.service.TravelService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

/**
 * Airway Travel Service Implementation.
 *
 * This service is activated when the 'airways' profile is active.
 * Use this for air travel calculations and services.
 *
 * Usage:
 * - Set spring.profiles.active=airways in application.properties
 * - Or use command line: --spring.profiles.active=airways
 */
@Service
@Profile("airways")
public class AirwayTravelServiceImpl implements TravelService {

    private static final double AVERAGE_SPEED_KMH = 800.0;  // Average flight speed
    private static final double COST_PER_KM = 0.15;         // Cost per kilometer (cheaper per km for long distances)
    private static final double BASE_FEE = 100.0;           // Base airport/handling fee

    @Override
    public String getTravelType() {
        return "This is an AIRWAYS travel service - Air transportation via commercial flights";
    }

    @Override
    public double getEstimatedTravelTime(double distanceKm) {
        // Time = Distance / Speed + 2 hours (check-in, security, boarding, etc.)
        return (distanceKm / AVERAGE_SPEED_KMH) + 2.0;
    }

    @Override
    public double getCostPerKm() {
        return COST_PER_KM;
    }

    /**
     * Calculate total cost including base fee.
     *
     * @param distanceKm Distance in kilometers
     * @return Total cost including base fee
     */
    public double getTotalCost(double distanceKm) {
        return BASE_FEE + (distanceKm * COST_PER_KM);
    }

    @Override
    public String toString() {
        return "AirwayTravelService{" +
                "averageSpeed=" + AVERAGE_SPEED_KMH + " km/h, " +
                "costPerKm=$" + COST_PER_KM + ", " +
                "baseFee=$" + BASE_FEE +
                '}';
    }
}
