# AGENTS.md - Vibecoding Guidelines for java-demo

## 🎯 Project Context
This is a **Spring Boot 3.3.4 + Java 21** REST API project with:
- **SQLite** database (`demo.db`)
- **JWT token-based authentication** (jjwt)
- **Spring Security** integration
- **Lombok** for data classes

## 🏗️ Architecture Overview

```
┌─────────────────────────────────────────────────────────┐
│                    REST API Layer                        │
│  ProductController → Handles all CRUD endpoints          │
└─────────────────────────────────────────────────────────┘
                          ▼
┌─────────────────────────────────────────────────────────┐
│                   Service Layer                          │
│  ProductService, UserDetailsServiceImpl                  │
└─────────────────────────────────────────────────────────┘
                          ▼
┌─────────────────────────────────────────────────────────┐
│              Repository Layer (JPA/Hibernate)            │
│  ProductRepo, CategoryRepo, UserRepo                     │
└─────────────────────────────────────────────────────────┘
                          ▼
┌─────────────────────────────────────────────────────────┐
│                  Entity Layer                            │
│  Product, Category, User (with @Entity annotations)      │
└─────────────────────────────────────────────────────────┘
                          ▼
┌─────────────────────────────────────────────────────────┐
│                   Database                               │
│              SQLite (demo.db)                            │
└─────────────────────────────────────────────────────────┘
```

## 📋 Common Task Patterns

### 1. Adding a New Entity

```java
// src/main/java/com/kutaycan/demo/entity/YourEntity.java
package com.kutaycan.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Entity
@Table(name = "your_table")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class YourEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Your fields...
}
```

**Steps:**
1. Create entity with Lombok annotations
2. Add to `application.properties` or use `@ConfigurationProperties`
3. Create repository extending `JpaRepository<YourEntity, Long>`
4. Create service interface + implementation
5. Update controller (optional)

### 2. Creating a New Endpoint

```java
// Example: src/main/java/com/kutaycan/demo/controller/YourController.java
@RestController
@RequestMapping("/api")
public class YourController {

    private final YourService yourService;

    public YourController(YourService yourService) {
        this.yourService = yourService;
    }

    @GetMapping("/your-endpoint")
    public ResponseEntity<YourEntity> getYourData() {
        return ResponseEntity.ok(yourService.getYourData());
    }
}
```

### 3. JWT Authentication Pattern

The project uses **JWT tokens** for authentication. When adding security:

- User authenticates via credentials
- JWT token generated using jjwt libraries
- Token stored in response or extracted from headers
- Subsequent requests include Bearer token

**Security Config Location:** Check for `SecurityConfig.java` or similar in config/ or main package

### 4. Database Operations

**CRUD Pattern:**
```java
// Repository (extend JpaRepository)
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Custom queries if needed
}

// Service
@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepo;

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();  // JPA handles pagination automatically
    }

    @Override
    public Product getProductById(Long id) {
        return productRepo.findById(id)  // .orElseThrow(...) for null handling
            .orElseThrow(() -> new EntityNotFoundException("Product not found: " + id));
    }
}
```

## 🔧 Configuration Tips

### application.properties Common Settings

```properties
# Database (SQLite)
spring.datasource.url=jdbc:sqlite:demo.db
spring.datasource.driverClassName=org.sqlite.JDBC
spring.datasource.username=
spring.datasource.password=

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update        # Auto-create/alter tables
spring.jpa.show-sql=true                    # Debug SQL queries
spring.jpa.properties.hibernate.dialect=org.hibernate.community.dialect.SQLiteDialect

# Actuator (for health checks)
management.endpoints.web.exposure.include=health,info
```

### Lombok Annotations Cheat Sheet

| Annotation | Usage |
|------------|--------|
| `@Data` | Generates @Getter + @Setter for all fields |
| `@Getter` | Generates getters only |
| `@Setter` | Generates setters only |
| `@NoArgsConstructor` | No-arg constructor |
| `@AllArgsConstructor` | All-field constructor |
| `@Builder` | Builder pattern support |
| `@Immutable` | Makes fields final |
| `@Slf4j` | Auto-generes log field |

## 🔐 Security Notes

- **User entity** implements `UserDetails` for Spring Security
- **Role enum** maps to authorities: `ROLE_{role.name()}`
- JWT tokens handle stateless authentication
- Password should be hashed (currently stored as-is - consider BCrypt/Argon2)

## 📁 File Locations Reference

```
src/main/java/com/kutaycan/demo/
├── DemoApplication.java              # Spring Boot main
├── controller/
│   └── ProductController.java        # REST endpoints
├── entity/
│   ├── Product.java                  # Main data model
│   ├── Category.java                 # Parent category
│   └── User.java                     # Security user
├── repository/
│   ├── ProductRepository.java
│   ├── CategoryRepository.java
│   └── UserRepository.java
├── service/
│   ├── ProductService.java           # Interface
│   ├── ProductServiceImpl.java       # Implementation
│   └── UserDetailsServiceImpl.java   # Security
└── enums/
    └── Role.java                     # Auth roles

src/main/resources/
└── application.properties            # Configuration
```

## 🚀 Build & Run Commands

```bash
# Compile and run
mvnw clean install
mvnw spring-boot:run

# Package JAR
mvnw package

# Test
mvnw test
```

## ⚠️ Important Considerations

1. **SQLite Dialect**: Uses `org.hibernate.community.dialect.SQLiteDialect` - don't use standard H2/MySQL dialects
2. **Lombok Processing**: Configured in Maven compiler plugin - works on JDK 21+
3. **JWT Secret**: Should be configured in properties (add if missing)
4. **Database Auto-Create**: `ddl-auto=update` runs migrations on startup - be careful in production

## 🛠️ Quick Fixes

| Issue | Solution |
|-------|----------|
| Entity not found | Check table name in `@Table(name = "...")` matches DB |
| JWT validation fails | Ensure secret/key is configured and token is passed correctly |
| Lombok errors | Verify JDK 21, check Maven compiler plugin config |
| Database issues | SQLite file location is relative to classpath/resources |

## 📊 Project Stats

- **Lines of Code**: ~300 (entities + services)
- **Endpoints**: 6 REST API endpoints
- **Entities**: Product, Category, User, Role
- **Security**: JWT + Spring Security integration

---

**Last Updated**: 2026-06-05  
**Git Hash**: f92785c4b4d32212aa82e4fb79c577f636c7600e  
**Remote**: https://github.com/kutaycanerdogan/java-demo.git
