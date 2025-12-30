package com.example.profiles;

import com.example.profiles.config.DatabaseConfig;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Database Configuration across different profiles.
 *
 * Uses nested test classes to test each profile independently.
 */
class DatabaseConfigProfileTests {

    @Nested
    @SpringBootTest
    @ActiveProfiles("dev")
    class DevProfileTests {

        @Autowired
        private DatabaseConfig databaseConfig;

        @Test
        void testDevEnvironment() {
            assertEquals("dev", databaseConfig.getProfileEnvironment());
        }

        @Test
        void testDevDatabaseDetails() {
            assertFalse(databaseConfig.getDbDetails().isEmpty());

            DatabaseConfig.DbDetails devDb = databaseConfig.getDbDetails().get(0);
            assertEquals("dev_database", devDb.getDbName());
            assertEquals("dev_user", devDb.getUser());
            assertEquals("dev_pass", devDb.getPassword());
            assertEquals("localhost", devDb.getHost());
        }

        @Test
        void testDevHasMultipleDatabases() {
            assertTrue(databaseConfig.getDbDetails().size() >= 2,
                    "Dev should have at least 2 database configurations");
        }
    }

    @Nested
    @SpringBootTest
    @ActiveProfiles("test")
    class TestProfileTests {

        @Autowired
        private DatabaseConfig databaseConfig;

        @Test
        void testTestEnvironment() {
            assertEquals("test", databaseConfig.getProfileEnvironment());
        }

        @Test
        void testTestDatabaseDetails() {
            assertFalse(databaseConfig.getDbDetails().isEmpty());

            DatabaseConfig.DbDetails testDb = databaseConfig.getDbDetails().get(0);
            assertEquals("test_database", testDb.getDbName());
            assertEquals("test_user", testDb.getUser());
            assertEquals("test.database.local", testDb.getHost());
        }
    }

    @Nested
    @SpringBootTest
    @ActiveProfiles("prod")
    class ProdProfileTests {

        @Autowired
        private DatabaseConfig databaseConfig;

        @Test
        void testProdEnvironment() {
            assertEquals("production", databaseConfig.getProfileEnvironment());
        }

        @Test
        void testProdDatabaseDetails() {
            assertFalse(databaseConfig.getDbDetails().isEmpty());

            DatabaseConfig.DbDetails prodDb = databaseConfig.getDbDetails().get(0);
            assertEquals("prod_database", prodDb.getDbName());
            assertEquals("prod_user", prodDb.getUser());
            assertEquals("prod.database.company.com", prodDb.getHost());
        }

        @Test
        void testProdHasReplicaDatabase() {
            assertTrue(databaseConfig.getDbDetails().size() >= 2,
                    "Prod should have primary and replica databases");

            DatabaseConfig.DbDetails replica = databaseConfig.getDbDetails().get(1);
            assertTrue(replica.getDbName().contains("replica"),
                    "Second database should be a replica");
        }
    }
}
