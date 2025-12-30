package com.example.profiles.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Database Configuration class that loads profile-specific database settings.
 *
 * This class demonstrates @ConfigurationProperties for binding
 * external configuration to a strongly-typed bean.
 *
 * The configuration is loaded from:
 * - application-dev.properties (or .yml) for dev profile
 * - application-test.properties (or .yml) for test profile
 * - application-prod.properties (or .yml) for prod profile
 *
 * All properties are prefixed with "data." in the configuration files.
 */
@Component
@ConfigurationProperties(prefix = "data")
public class DatabaseConfig {

    /**
     * The current profile environment (dev, test, prod)
     */
    private String profileEnvironment;

    /**
     * List of database connection details
     * Supports multiple database configurations
     */
    private List<DbDetails> dbDetails = new ArrayList<>();

    // Getters and Setters

    public String getProfileEnvironment() {
        return profileEnvironment;
    }

    public void setProfileEnvironment(String profileEnvironment) {
        this.profileEnvironment = profileEnvironment;
    }

    public List<DbDetails> getDbDetails() {
        return dbDetails;
    }

    public void setDbDetails(List<DbDetails> dbDetails) {
        this.dbDetails = dbDetails;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DatabaseConfig {\n");
        sb.append("  profileEnvironment='").append(profileEnvironment).append("'\n");
        sb.append("  dbDetails=[\n");
        for (DbDetails details : dbDetails) {
            sb.append("    ").append(details).append("\n");
        }
        sb.append("  ]\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Inner class representing individual database connection details.
     */
    public static class DbDetails {

        private String dbName;
        private String user;
        private String password;
        private String host;

        // Getters and Setters

        public String getDbName() {
            return dbName;
        }

        public void setDbName(String dbName) {
            this.dbName = dbName;
        }

        public String getUser() {
            return user;
        }

        public void setUser(String user) {
            this.user = user;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public String getHost() {
            return host;
        }

        public void setHost(String host) {
            this.host = host;
        }

        @Override
        public String toString() {
            return "DbDetails{" +
                    "dbName='" + dbName + '\'' +
                    ", user='" + user + '\'' +
                    ", password='****'" +  // Mask password in logs
                    ", host='" + host + '\'' +
                    '}';
        }
    }
}
