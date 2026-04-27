# oc-spring-test

Spring Boot 4.0.6 REST API starter with generic CRUD endpoints.

## Requirements

- Java 25
- Maven 3.9+

## Commands

```bash
./mvnw clean package   # Build
./mvnw test            # Run tests
./mvnw spring-boot:run # Run application
```

## API Endpoints

| Method | Path            | Description       |
|--------|-----------------|-------------------|
| GET    | /api/items      | List all items    |
| GET    | /api/items/{id} | Get item by ID    |
| POST   | /api/items      | Create item       |
| PUT    | /api/items/{id} | Update item       |
| DELETE | /api/items/{id} | Delete item       |
