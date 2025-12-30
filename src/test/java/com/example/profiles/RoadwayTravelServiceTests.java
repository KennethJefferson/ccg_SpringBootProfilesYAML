package com.example.profiles;

import com.example.profiles.service.TravelService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Roadway Travel Service profile.
 *
 * Uses @ActiveProfiles("roadway") to activate roadway travel service.
 */
@SpringBootTest
@ActiveProfiles("roadway")
class RoadwayTravelServiceTests {

    @Autowired
    private TravelService travelService;

    @Test
    void testRoadwayTravelServiceActivated() {
        String travelType = travelService.getTravelType();

        assertNotNull(travelType, "Travel type should not be null");
        assertTrue(travelType.contains("ROADWAY"),
                "Travel type should be ROADWAY, but was: " + travelType);
    }

    @Test
    void testRoadwayTravelTime() {
        // Test travel time calculation for 400km road trip
        double travelTime = travelService.getEstimatedTravelTime(400);

        // 400km / 80km/h = 5 hours
        assertEquals(5.0, travelTime, 0.1,
                "400km road trip should take approximately 5 hours at 80km/h");
    }

    @Test
    void testRoadwayCostPerKm() {
        double costPerKm = travelService.getCostPerKm();

        // Roadway cost per km should be $0.50
        assertEquals(0.50, costPerKm, 0.01,
                "Roadway cost per km should be $0.50");
    }

    @Test
    void testRoadwayVsAirwayCostComparison() {
        // For short distances, roadway is more economical due to no base fee
        double distance = 100; // 100 km

        double roadwayCost = distance * travelService.getCostPerKm(); // $50
        // Airways would be: $100 base + $15 = $115

        assertTrue(roadwayCost < 100,
                "Roadway should be cheaper for short distances (no base fee)");
    }
}
