package com.example.profiles;

import com.example.profiles.service.TravelService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests demonstrating programmatic profile setting using System properties.
 *
 * This shows how to set profiles at runtime via System.setProperty(),
 * similar to using command line arguments:
 * java -jar app.jar --spring.profiles.active=prod
 */
class ProfileSystemPropertyTests {

    @BeforeEach
    void setUp() {
        // Clean up any previous profile settings
        System.clearProperty("spring.profiles.active");
    }

    @Test
    void testSetProfileViaSystemProperty() {
        // Set profile using System property (similar to command line)
        System.setProperty("spring.profiles.active", "airways");

        // Create application context
        try (ConfigurableApplicationContext context =
                     SpringApplication.run(SpringBootProfilesDemoApplication.class)) {

            // Get the travel service bean
            TravelService travelService = context.getBean(TravelService.class);

            // Verify airways profile is active
            String travelType = travelService.getTravelType();
            assertTrue(travelType.contains("AIRWAYS"),
                    "Airways profile should be active");
        }
    }

    @Test
    void testSetProdProfileViaSystemProperty() {
        // Set production profile
        System.setProperty("spring.profiles.active", "prod");

        try (ConfigurableApplicationContext context =
                     SpringApplication.run(SpringBootProfilesDemoApplication.class)) {

            // Verify context loads with prod profile
            String[] activeProfiles = context.getEnvironment().getActiveProfiles();
            assertEquals(1, activeProfiles.length);
            assertEquals("prod", activeProfiles[0]);
        }
    }

    @Test
    void testMultipleProfilesViaSystemProperty() {
        // Set multiple profiles: dev environment with airways travel
        System.setProperty("spring.profiles.active", "dev,airways");

        try (ConfigurableApplicationContext context =
                     SpringApplication.run(SpringBootProfilesDemoApplication.class)) {

            // Verify both profiles are active
            String[] activeProfiles = context.getEnvironment().getActiveProfiles();
            assertTrue(activeProfiles.length >= 2,
                    "Should have at least 2 active profiles");

            // Travel service should be airways
            TravelService travelService = context.getBean(TravelService.class);
            assertTrue(travelService.getTravelType().contains("AIRWAYS"),
                    "Airways travel service should be active");
        }
    }
}
