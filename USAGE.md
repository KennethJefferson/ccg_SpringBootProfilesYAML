# Usage Guide - Spring Boot Profiles Demo

## Detailed Usage Examples

### 1. Running the Application

#### From IDE (Spring Tool Suite / IntelliJ)
1. Right-click on `SpringBootProfilesDemoApplication.java`
2. Select "Run As" → "Spring Boot App"
3. To change profile, go to Run Configurations:
   - Add `--spring.profiles.active=prod` to Program Arguments
   - Or add `SPRING_PROFILES_ACTIVE=prod` to Environment Variables

#### From Command Line
```bash
# Build first
mvn clean package -DskipTests

# Run with default profile
java -jar target/springboot-profiles-demo-1.0.0.jar

# Run with specific profile
java -jar target/springboot-profiles-demo-1.0.0.jar --spring.profiles.active=test

# Run with multiple profiles
java -jar target/springboot-profiles-demo-1.0.0.jar --spring.profiles.active=dev,airways
```

#### Using Maven
```bash
# Run with Spring Boot Maven plugin
mvn spring-boot:run

# Run with specific profile
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

---

### 2. Profile Combinations

#### Environment + Service Profile
You can combine environment and service profiles:

```bash
# Development environment with Airways service
java -jar app.jar --spring.profiles.active=dev,airways

# Production environment with default Roadway service
java -jar app.jar --spring.profiles.active=prod

# Test environment with Airways service
java -jar app.jar --spring.profiles.active=test,airways
```

---

### 3. Testing Different Profiles

#### Run Tests with Specific Profile
```bash
# Run all tests with dev profile
mvn test -Dspring.profiles.active=dev

# Run specific test class
mvn test -Dtest=TravelServiceProfileTests

# Run tests matching pattern
mvn test -Dtest=*ProfileTests
```

#### In Test Classes
```java
@SpringBootTest
@ActiveProfiles("prod")
class ProductionTests {
    // Tests run with production profile
}

@SpringBootTest
@ActiveProfiles({"dev", "airways"})
class DevAirwaysTests {
    // Tests run with multiple profiles
}
```

---

### 4. Configuration Override Priority

Spring Boot loads properties in this order (later overrides earlier):

1. `application.properties` (base configuration)
2. `application-{profile}.properties` (profile-specific)
3. Command line arguments
4. Environment variables

**Example:**
```properties
# application.properties
server.port=8080

# application-dev.properties
server.port=8081  # Overrides 8080 for dev profile

# Command line (highest priority)
--server.port=9000  # Overrides all for this run
```

---

### 5. Programmatic Profile Setting

#### In Application Code
```java
public static void main(String[] args) {
    SpringApplication app = new SpringApplication(MyApplication.class);
    app.setAdditionalProfiles("dev", "airways");
    app.run(args);
}
```

#### Using System Properties
```java
System.setProperty("spring.profiles.active", "prod");
SpringApplication.run(MyApplication.class, args);
```

---

### 6. Profile-Specific Bean Examples

#### Conditional Bean Creation
```java
@Service
@Profile("airways")
public class AirwayTravelServiceImpl implements TravelService {
    // Only created when 'airways' profile is active
}

@Configuration
@Profile("!prod")  // NOT production (dev or test)
public class DevToolsConfig {
    // Development-only configuration
}

@Bean
@Profile({"dev", "test"})
public DataSource testDataSource() {
    // H2 in-memory for dev/test
}

@Bean
@Profile("prod")
public DataSource productionDataSource() {
    // PostgreSQL for production
}
```

---

### 7. Database Configuration Per Environment

This project demonstrates loading database configs per profile:

**Dev Environment (application-dev.yml):**
```yaml
data:
  profile-environment: dev
  db-details:
    - db-name: dev_database
      user: dev_user
      password: dev_pass
      host: localhost
```

**Production Environment (application-prod.yml):**
```yaml
data:
  profile-environment: production
  db-details:
    - db-name: prod_database
      user: prod_user
      password: ${DB_PASSWORD}  # Use environment variable
      host: prod.database.company.com
```

---

### 8. Verifying Active Profile

#### Check Logs
Look for this message at startup:
```
The following 1 profile is active: "dev"
```

#### Check Programmatically
```java
@Autowired
private Environment environment;

public void checkProfiles() {
    String[] activeProfiles = environment.getActiveProfiles();
    for (String profile : activeProfiles) {
        System.out.println("Active profile: " + profile);
    }
}
```

#### Via Actuator (if enabled)
```bash
curl http://localhost:8080/actuator/env | grep activeProfiles
```

---

### 9. Common Use Cases

#### Scenario 1: Different Databases
```
Dev team → dev profile → localhost database
QA team → test profile → test server database
Prod deployment → prod profile → production database cluster
```

#### Scenario 2: Different Service Implementations
```
Standard shipping → roadway profile → Ground transport calculations
Express shipping → airways profile → Air transport calculations
```

#### Scenario 3: Feature Toggles
```
@Profile("feature-new-ui")
@Controller
public class NewUIController { }

# Enable with: --spring.profiles.active=dev,feature-new-ui
```

---

### 10. Troubleshooting

#### Profile Not Loading
1. Check spelling in `application-{profile}.properties`
2. Verify `spring.profiles.active` is set correctly
3. Check for typos in `@Profile("profileName")`

#### Bean Not Found
- Ensure at least one bean matches the active profile
- Add `default` to profile annotation if needed:
  ```java
  @Profile({"myprofile", "default"})
  ```

#### Properties Overriding Unexpectedly
- Check property precedence (command line > env var > file)
- Use `--debug` to see which properties are loaded:
  ```bash
  java -jar app.jar --debug
  ```

---

### 11. Production Deployment Tips

1. **Never hardcode credentials** - Use environment variables:
   ```yaml
   data:
     db-details:
       - password: ${DB_PASSWORD}
   ```

2. **Use external configuration** - Override at deployment:
   ```bash
   java -jar app.jar --spring.config.location=/etc/myapp/config/
   ```

3. **Profile-specific logging**:
   ```yaml
   # application-prod.yml
   logging:
     level:
       root: WARN
       org.springframework.security: ERROR
   ```

4. **Validate configuration at startup**:
   ```java
   @ConfigurationProperties(prefix = "data")
   @Validated
   public class DatabaseConfig {
       @NotNull
       private String profileEnvironment;
   }
   ```
