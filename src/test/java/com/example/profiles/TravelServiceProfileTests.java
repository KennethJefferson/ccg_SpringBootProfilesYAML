package com.example.profiles;

import com.example.profiles.service.TravelService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Travel Service with different profiles.
 *
 * This test class demonstrates testing profile-specific beans.
 */
@SpringBootTest
@ActiveProfiles("airways")
class TravelServiceProfileTests {

    @Autowired
    private TravelService travelService;

    @Test
    void testAirwaysTravelServiceActivated() {
        // With airways profile, should get AirwayTravelService
        String travelType = travelService.getTravelType();

        assertNotNull(travelType, "Travel type should not be null");
        assertTrue(travelType.contains("AIRWAYS"),
                "Travel type should be AIRWAYS, but was: " + travelType);
    }

    @Test
    void testAirwaysTravelTime() {
        // Test travel time calculation for 800km flight
        double travelTime = travelService.getEstimatedTravelTime(800);

        // 800km / 800km/h = 1 hour + 2 hours overhead = 3 hours
        assertEquals(3.0, travelTime, 0.1,
                "800km flight should take approximately 3 hours (including 2hr overhead)");
    }

    @Test
    void testAirwaysCostPerKm() {
        double costPerKm = travelService.getCostPerKm();

        // Airways cost per km should be $0.15
        assertEquals(0.15, costPerKm, 0.01,
                "Airways cost per km should be $0.15");
    }
}
