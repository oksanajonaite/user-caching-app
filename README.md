# User Caching App

A Spring Boot demo project that demonstrates **two different caching strategies** side by side — built as part of the Kodo Kelias Java learning program.

## What This Project Demonstrates

This app intentionally implements caching in two different ways to compare the approaches:

### 1. Manual In-Memory Cache (`UserCache`)
- Uses a static `ConcurrentHashMap` for thread-safe in-memory caching
- Manually managed: `put`, `get`, `evict`, `clear`
- Applied in `UserService` for full control over cache behavior
- Good for understanding the fundamentals of how caching works

### 2. Spring Cache Abstraction (`@Cacheable`)
- Uses Spring annotations: `@Cacheable`, `@CachePut`, `@CacheEvict`
- Applied in `CountryService` — clean, declarative approach
- Simulates slow DB calls with `Thread.sleep(5000)` to make caching benefits visible

## Tech Stack

- Java 17
- Spring Boot 4.0.3
- Spring Data JPA
- Spring Cache (`spring-boot-starter-cache`)
- H2 in-memory database
- Lombok
- JUnit 5 + Mockito (unit tests)

## Project Structure

```
src/main/java/com/example/caching/
├── controller/
│   ├── UserController.java       # REST endpoints for users
│   └── CountryController.java    # REST endpoints for countries
├── service/
│   ├── UserService.java          # Business logic with manual cache
│   ├── UserCache.java            # Manual ConcurrentHashMap cache
│   └── CountryService.java       # Business logic with Spring Cache
├── model/
│   ├── User.java
│   └── Country.java
├── repository/
│   ├── UserRepository.java
│   └── CountryRepository.java
└── dto/
    ├── RequestCountryDTO.java
    └── ResponseCountryDTO.java
```

## API Endpoints

### Users (Manual Cache)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/users` | Create user |
| GET | `/users/{id}` | Get user (checks cache first) |
| DELETE | `/users/{id}` | Delete user and evict from cache |
| DELETE | `/users/all` | Clear all users and cache |

### Countries (Spring Cache)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/countries` | Create country |
| GET | `/api/v1/countries` | Get all countries (cached) |
| GET | `/api/v1/countries/{id}` | Get country by ID (cached) |
| PUT | `/api/v1/countries/{id}` | Update country (cache updated) |

## How to Run

```bash
./mvnw spring-boot:run
```

The app starts on `http://localhost:8080`.

H2 console is available at `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:project`
- Username: `admin`
- Password: `admin`

## Tests

```bash
./mvnw test
```

Includes unit tests for:
- `UserCacheTest` — direct tests for manual cache operations
- `UserServiceTest` — verifies cache-first logic using Mockito
