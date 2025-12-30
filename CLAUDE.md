# CLAUDE.md - AI Assistant Guide

## Project Overview

This is a Spring Boot 3.2.0 project demonstrating profile-based configuration. It shows how to:
1. Create profile-specific service implementations
2. Load environment-specific configuration files
3. Use @ConfigurationProperties for type-safe configuration
4. Test with different profiles

## Key Files

### Source Code
- `SpringBootProfilesDemoApplication.java` - Main entry point, implements CommandLineRunner
- `TravelService.java` - Interface for travel calculations
- `RoadwayTravelServiceImpl.java` - Ground transport implementation (@Profile("roadway", "default"))
- `AirwayTravelServiceImpl.java` - Air transport implementation (@Profile("airways"))
- `DatabaseConfig.java` - Configuration class with @ConfigurationProperties(prefix = "data")

### Configuration
- `application.properties` - Base configuration, sets default profile to "dev"
- `application-{dev|test|prod}.properties` - Environment-specific settings
- `application-{dev|test|prod}.yml` - YAML equivalents (properties takes precedence)

### Tests
- Test classes use `@ActiveProfiles` annotation to test specific profiles
- `ProfileSystemPropertyTests` shows programmatic profile setting

## Common Tasks

### Build and Run
```bash
mvn clean package
java -jar target/springboot-profiles-demo-1.0.0.jar --spring.profiles.active=dev
```

### Run Tests
```bash
mvn test
```

### Change Active Profile
Edit `spring.profiles.active` in `application.properties` or use command line:
```bash
--spring.profiles.active=prod,airways
```

## Configuration Structure

The `DatabaseConfig` class maps to properties prefixed with `data.`:
```yaml
data:
  profile-environment: dev
  db-details:
    - db-name: dev_database
      user: dev_user
      password: dev_pass
      host: localhost
```

## Profile Behavior

| Profile   | Service Bean              | Config File             |
|-----------|---------------------------|-------------------------|
| default   | RoadwayTravelServiceImpl  | application.properties  |
| roadway   | RoadwayTravelServiceImpl  | application.properties  |
| airways   | AirwayTravelServiceImpl   | application.properties  |
| dev       | (uses default service)    | application-dev.*       |
| test      | (uses default service)    | application-test.*      |
| prod      | (uses default service)    | application-prod.*      |

## Notes for Modifications

1. **Adding new profiles**: Create `application-{newprofile}.properties` file
2. **Adding new services**: Annotate with `@Service` and `@Profile("profilename")`
3. **Testing profiles**: Use `@ActiveProfiles("profilename")` annotation
4. **Multiple profiles**: Can combine like `dev,airways` for environment + service

## Dependencies

- spring-boot-starter-web
- spring-boot-configuration-processor (for IDE metadata)
- spring-boot-starter-test
- lombok (optional)
