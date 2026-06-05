# Cline Memorybank - java-demo Project

## Project Overview
- **Type**: Spring Boot 3.3.4 Web Application with Security
- **Java Version**: 21 (JDK 21)
- **Database**: SQLite (`demo.db`) via JDBC
- **Git Remote**: `https://github.com/kutaycanerdogan/java-demo.git`

## Technology Stack

### Core Frameworks
- Spring Boot 3.3.4
- Spring Security
- Spring Data JPA
- Lombok (optional, annotated)

### Dependencies
| Dependency | Purpose | Notes |
|------------|---------|-------|
| `spring-boot-starter-web` | REST API | Core web functionality |
| `spring-boot-starter-security` | Authentication/Authorization | JWT token support |
| `spring-boot-starter-data-jpa` | ORM/Data Access | JPA/Hibernate integration |
| `spring-boot-starter-actuator` | Actuator endpoints | Health/readiness checks |
| `sqlite-jdbc` (3.46.0.0) | SQLite driver | Physical `demo.db` file |
| `hibernate-community-dialects` (6.5.3.Final) | SQLite dialect | Uses `SQLiteDialect` |
| `jjwt-api` (0.12.5) + impl/jackson | JWT Token Generation/Validation | Runtime scope |
| `lombok` | Code generation | Data classes, builders |

### Build Tool
- Maven with `spring-boot-maven-plugin` and `maven-compiler-plugin` configured for Lombok annotations

## Project Structure

```
src/main/java/com/kutaycan/demo/
├── DemoApplication.java          # Spring Boot entry point
├── controller/
│   └── ProductController.java    # REST endpoints
├── entity/
│   ├── Product.java              # Product entity (@Entity, @Builder)
│   ├── Category.java             # Category parent entity
│   └── User.java                 # User entity (implements UserDetails)
├── repository/
│   ├── ProductRepository.java    # JPA repository interface
│   ├── CategoryRepository.java   # Category repository
│   └── UserRepository.java       # User repository
├── service/
│   ├── ProductService.java       # Service contract
│   ├── ProductServiceImpl.java   # Product business logic
│   └── UserDetailsServiceImpl.java # Security userDetailsService
└── enums/
    └── Role.java                 # Authentication roles

src/main/resources/
└── application.properties        # Configuration
```

## Data Models

### Product Entity (`Product.java`)
```java
@Entity @Table(name = "products") @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
- id: Long (primary key, auto-generated)
- name: String (required, nullable=false)
- price: Double (optional)
- stock: Integer (optional)
- category: Category (ManyToOne, joined on category_id)
```

### User Entity (`User.java`)
```java
@Entity @Table(name = "users") @Data @NoArgsConstructor @AllArgsConstructor @Builder
implements UserDetails
- id: Long (primary key, auto-generated)
- username: String (unique, required)
- password: String (required)
- role: Role (Enum, see Role.java)
```

### Category Entity (`Category.java`)
- Parent entity for product categorization
- Joined via `@JoinColumn(name = "category_id", nullable = false)`

## REST API Endpoints (`ProductController.java`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/categories` | Create a new category (test data) |
| GET | `/api/products` | List all products |
| GET | `/api/products/{id}` | Get product by ID |
| POST | `/api/categories/{categoryId}/products` | Add product to category |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

## Security Configuration (`User.java`, `pom.xml`)
- JWT token-based authentication (jjwt libraries)
- `UserDetailsService` implementation for Spring Security loadUserByUsername
- Role enum for authority mapping: `ROLE_{role.name()}`

## Database Configuration (`application.properties`)
```properties
spring.application.name=demo
# SQLite setup
spring.datasource.url=jdbc:sqlite:demo.db
spring.datasource.driverClassName=org.sqlite.JDBC
spring.datasource.username=
spring.datasource.password=
# JPA/Hibernate
spring.jpa.properties.hibernate.dialect=org.hibernate.community.dialect.SQLiteDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### H2 Console (Commented - for dev/debug)
```properties
# spring.h2.console.enabled=true
# spring.h2.console.path=/h2-console
```

## Lombok Annotations Used
- `@Data` / `@Getter` / `@Setter` - Property accessors
- `@NoArgsConstructor` / `@AllArgsConstructor` - Constructors
- `@Builder` - Builder pattern for object creation
- `@Entity` - JPA entity marking
- `@Table(name = "...")` - Custom table name
- `@Id` + `@GeneratedValue(strategy = GenerationType.IDENTITY)` - Auto ID

## JWT Token Flow (Inferred from pom.xml)
1. User authenticates via security filters
2. JWT tokens generated using jjwt libraries
3. Tokens validated on subsequent requests
4. Claims stored/extracted from token payload

## Notes & Observations
1. **Test Data Endpoint**: `/api/categories` is a quick method to insert test categories
2. **SQLite Dialect**: Uses `org.hibernate.community.dialect.SQLiteDialect` for proper SQLite syntax support
3. **Lombok Excluded from JAR**: Configured in Spring Boot Maven plugin
4. **Compiler Plugin**: Separate executions for compile and test-compile with Lombok annotation processor paths

## Git Information
- Latest commit hash: `f92785c4b4d32212aa82e4fb79c577f636c7600e`
- Remote: `origin: https://github.com/kutaycanerdogan/java-demo.git`

## Common Tasks

### Adding a new entity
1. Create entity class with Lombok annotations
2. Add to `application.properties` or configure via annotations
3. Create repository interface extending `JpaRepository`
4. Create service interface and implementation
5. Update controller for API endpoints

### JWT Token Configuration
- Check `UserDetailsServiceImpl.java` for user loading logic
- JWT secret/key should be configured in properties (not currently visible)
- Filter chain configured via SecurityConfig (to be located if needed)
