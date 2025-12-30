# Changelog

All notable changes to the Spring Boot Profiles Demo project.

## [1.0.0] - 2024-12-29

### Added
- Initial project setup with Spring Boot 3.2.0
- TravelService interface with profile-specific implementations
  - RoadwayTravelServiceImpl (default profile)
  - AirwayTravelServiceImpl (airways profile)
- DatabaseConfig class demonstrating @ConfigurationProperties
- Environment-specific configuration files:
  - application-dev.properties/.yml (development)
  - application-test.properties/.yml (QA/testing)
  - application-prod.properties/.yml (production)
- Comprehensive test suite:
  - SpringBootProfilesDemoApplicationTests
  - TravelServiceProfileTests
  - RoadwayTravelServiceTests
  - DatabaseConfigProfileTests
  - ProfileSystemPropertyTests
- Documentation:
  - README.md with setup and usage instructions
  - USAGE.md with detailed examples
  - CLAUDE.md for AI assistant guidance

### Technical Details
- Java 17 target
- Maven build system
- Spring Boot configuration processor for IDE metadata
- Both .properties and .yml configuration formats

### Configuration Features
- Profile-based service bean selection using @Profile
- Profile-specific database configuration loading
- Multiple profile combination support (e.g., dev,airways)
- Command line profile activation
- System property profile setting
- Environment variable profile configuration

## Course Reference

This project is based on lectures 80-85 from the "Java Spring Boot Advanced" course:
- Lecture 80: Advanced Spring Boot Profile Introduction
- Lecture 81: Creating Advanced Spring Boot Profile
- Lecture 82: Creating Advanced Spring Boot Profile (Continues)
- Lecture 83: Profile Properties and YAML Example
- Lecture 84: Example of Profile Properties and YAML
- Lecture 85: Output of Profile Properties and YAML
