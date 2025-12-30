package com.example.profiles;

import com.example.profiles.config.DatabaseConfig;
import com.example.profiles.service.TravelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application demonstrating profile-based configuration.
 *
 * This application shows:
 * 1. Profile-specific service implementations (roadway vs airway travel)
 * 2. Profile-specific configuration files (dev, test, prod)
 * 3. Database configuration per environment
 *
 * Run with different profiles:
 * - Default: java -jar app.jar
 * - Dev: java -jar app.jar --spring.profiles.active=dev
 * - Test: java -jar app.jar --spring.profiles.active=test
 * - Prod: java -jar app.jar --spring.profiles.active=prod
 * - Airways: java -jar app.jar --spring.profiles.active=airways
 */
@SpringBootApplication
public class SpringBootProfilesDemoApplication implements CommandLineRunner {

    @Autowired
    private TravelService travelService;

    @Autowired
    private DatabaseConfig databaseConfig;

    public static void main(String[] args) {
        SpringApplication.run(SpringBootProfilesDemoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n========================================");
        System.out.println("Spring Boot Profiles Demo");
        System.out.println("========================================\n");

        // Display travel service profile
        System.out.println("Travel Service Profile:");
        System.out.println("  " + travelService.getTravelType());
        System.out.println();

        // Display database configuration
        System.out.println("Database Configuration:");
        System.out.println(databaseConfig);
        System.out.println("\n========================================\n");
    }
}
