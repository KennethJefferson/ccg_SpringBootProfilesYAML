package com.example.profiles;

import com.example.profiles.config.DatabaseConfig;
import com.example.profiles.service.TravelService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for Spring Boot Profiles Demo.
 *
 * These tests demonstrate how to use @ActiveProfiles annotation
 * to test different profile configurations.
 */
@SpringBootTest
@ActiveProfiles("dev")
class SpringBootProfilesDemoApplicationTests {

    @Autowired
    private TravelService travelService;

    @Autowired
    private DatabaseConfig databaseConfig;

    @Test
    void contextLoads() {
        assertNotNull(travelService, "TravelService should be autowired");
        assertNotNull(databaseConfig, "DatabaseConfig should be autowired");
    }

    @Test
    void testDevProfileLoaded() {
        // Verify dev profile is active
        assertEquals("dev", databaseConfig.getProfileEnvironment(),
                "Profile environment should be 'dev'");
    }

    @Test
    void testDevDatabaseConfiguration() {
        // Verify dev database details are loaded
        assertNotNull(databaseConfig.getDbDetails(), "DB details should not be null");
        assertFalse(databaseConfig.getDbDetails().isEmpty(), "DB details should not be empty");

        DatabaseConfig.DbDetails firstDb = databaseConfig.getDbDetails().get(0);
        assertEquals("dev_database", firstDb.getDbName());
        assertEquals("dev_user", firstDb.getUser());
        assertEquals("localhost", firstDb.getHost());
    }

    @Test
    void testDefaultTravelService() {
        // With dev profile (no travel profile specified), should use default (roadway)
        String travelType = travelService.getTravelType();
        assertTrue(travelType.contains("ROADWAY"),
                "Default travel type should be ROADWAY");
    }
}
