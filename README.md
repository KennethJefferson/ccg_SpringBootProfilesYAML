# Spring Boot Profiles Demo

A comprehensive demonstration of Spring Boot profile-based configuration for managing different environments (development, test, production) and service implementations.

## Overview

This project demonstrates:
- **Profile-specific service implementations** - Different service classes activated by profiles
- **Environment-specific configuration** - Separate settings for dev, test, and production
- **Properties and YAML configuration** - Both formats for comparison
- **Database configuration per environment** - Using `@ConfigurationProperties`
- **Testing with profiles** - Using `@ActiveProfiles` in tests

## Project Structure

```
src/
├── main/
│   ├── java/com/example/profiles/
│   │   ├── SpringBootProfilesDemoApplication.java
│   │   ├── config/
│   │   │   └── DatabaseConfig.java
│   │   └── service/
│   │       ├── TravelService.java
│   │       └── impl/
│   │           ├── RoadwayTravelServiceImpl.java
│   │           └── AirwayTravelServiceImpl.java
│   └── resources/
│       ├── application.properties / application.yml
│       ├── application-dev.properties / application-dev.yml
│       ├── application-test.properties / application-test.yml
│       └── application-prod.properties / application-prod.yml
└── test/
    └── java/com/example/profiles/
        ├── SpringBootProfilesDemoApplicationTests.java
        ├── TravelServiceProfileTests.java
        ├── RoadwayTravelServiceTests.java
        ├── DatabaseConfigProfileTests.java
        └── ProfileSystemPropertyTests.java
```

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Spring Boot 3.2.0

## Quick Start

### 1. Build the Project

```bash
mvn clean package
```

### 2. Run with Default Profile (dev)

```bash
java -jar target/springboot-profiles-demo-1.0.0.jar
```

### 3. Run with Specific Profile

```bash
# Development
java -jar target/springboot-profiles-demo-1.0.0.jar --spring.profiles.active=dev

# Test/QA
java -jar target/springboot-profiles-demo-1.0.0.jar --spring.profiles.active=test

# Production
java -jar target/springboot-profiles-demo-1.0.0.jar --spring.profiles.active=prod
```

### 4. Run with Multiple Profiles

```bash
# Dev environment with Airways travel service
java -jar target/springboot-profiles-demo-1.0.0.jar --spring.profiles.active=dev,airways
```

## Profile Types

### Environment Profiles

| Profile | Port | Logging Level | Use Case |
|---------|------|---------------|----------|
| `dev`   | 8081 | DEBUG         | Local development |
| `test`  | 8082 | INFO          | QA/Testing environment |
| `prod`  | 80   | WARN          | Production deployment |

### Service Profiles

| Profile   | Service Implementation | Description |
|-----------|------------------------|-------------|
| `roadway` | RoadwayTravelServiceImpl | Ground transportation (default) |
| `airways` | AirwayTravelServiceImpl | Air transportation |

## Configuration Examples

### Setting Active Profile

**In application.properties:**
```properties
spring.profiles.active=dev
```

**Via Command Line:**
```bash
java -jar app.jar --spring.profiles.active=prod
```

**Via Environment Variable:**
```bash
export SPRING_PROFILES_ACTIVE=prod
java -jar app.jar
```

**In Code (for tests):**
```java
@ActiveProfiles("dev")
@SpringBootTest
class MyTest { }
```

### Profile-Specific Bean

```java
@Service
@Profile("airways")
public class AirwayTravelServiceImpl implements TravelService {
    // Only loaded when 'airways' profile is active
}

@Service
@Profile({"roadway", "default"})
public class RoadwayTravelServiceImpl implements TravelService {
    // Loaded when 'roadway' profile is active OR no specific profile
}
```

### @ConfigurationProperties Usage

```java
@Component
@ConfigurationProperties(prefix = "data")
public class DatabaseConfig {
    private String profileEnvironment;
    private List<DbDetails> dbDetails;
    // ...
}
```

**Corresponding YAML:**
```yaml
data:
  profile-environment: dev
  db-details:
    - db-name: dev_database
      user: dev_user
      password: dev_pass
      host: localhost
```

## Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=TravelServiceProfileTests

# Run with specific profile
mvn test -Dspring.profiles.active=prod
```

## Sample Output

```
========================================
Spring Boot Profiles Demo
========================================

Travel Service Profile:
  This is a ROADWAY travel service - Ground transportation via highways and roads

Database Configuration:
DatabaseConfig {
  profileEnvironment='dev'
  dbDetails=[
    DbDetails{dbName='dev_database', user='dev_user', password='****', host='localhost'}
    DbDetails{dbName='dev_database_secondary', user='dev_user_2', password='****', host='localhost:5433'}
  ]
}

========================================
```

## Key Concepts

### 1. Profile Annotation
```java
@Profile("airways")  // Only active when 'airways' profile is set
```

### 2. Default Profile
- Spring Boot's default profile is named `default`
- Use `@Profile({"myprofile", "default"})` to include default behavior

### 3. Profile Includes
```properties
spring.profiles.include=common,logging
```
Always activates these profiles regardless of active profile.

### 4. Profile-Specific Files
- `application-{profile}.properties` or `.yml`
- Automatically loaded when profile is active
- Properties override values in main `application.properties`

## Best Practices

1. **Never commit production credentials** - Use environment variables or secrets management
2. **Keep sensitive data out of YAML/properties** - Use `${ENV_VAR}` placeholders
3. **Use profiles for environment differences** - Not for feature flags
4. **Test each profile configuration** - Use `@ActiveProfiles` in tests
5. **Document profile differences** - Maintain clear documentation

## Common Issues

### "No qualifying bean" Error
If you see this error, ensure at least one profile-specific bean is available:
- Add `default` to the profile annotation: `@Profile({"myprofile", "default"})`
- Or set an active profile in `application.properties`

### Properties Not Loading
- Check file naming: `application-{profile}.properties`
- Verify profile is active: Check logs for "The following profiles are active"
- Note: `.properties` takes precedence over `.yml` if both exist

## License

This project is for educational purposes as part of the Java Spring Boot Complete Course Bundle.
