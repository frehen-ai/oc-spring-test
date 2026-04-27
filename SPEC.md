# Spec: oc-spring-test

## Objective

A greenfield Spring Boot 4.0.6 REST API template project with generic CRUD example endpoints. Consumed by other services. No database, no auth — a clean starting point demonstrating best practices.

## Tech Stack

- Java 25
- Spring Boot 4.0.6
- Maven
- No database (in-memory data structures)
- No authentication

## Commands

```bash
./mvnw clean package   # Build
./mvnw test            # Run tests
./mvnw spring-boot:run # Run application
```

## Project Structure

```
src/main/java/ai/frehen/ocspringtest/
├── Application.java            → Entry point
├── controller/                 → REST controllers
├── service/                    → Business logic
├── model/                      → Domain objects / DTOs (records)
└── exception/                  → Error handling

src/test/java/ai/frehen/ocspringtest/
├── controller/                 → @WebMvcTest controller tests
└── service/                    → Unit tests
```

## Code Style

- Standard Java conventions, no Lombok
- Records for DTOs/models
- Constructor injection (no `@Autowired` on fields)
- `@RestController` + `@RequestMapping` for routing

```java
@RestController
@RequestMapping("/api/items")
public class ItemController {
    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public List<Item> findAll() {
        return itemService.findAll();
    }
}
```

## Testing Strategy

- **Framework:** JUnit 5 + Spring Boot Test
- **Controller tests:** `@WebMvcTest` with `MockMvc` + `@MockitoBean`
- **Service tests:** Plain unit tests with AssertJ
- **Coverage:** All endpoints have at least one happy-path and one error test

### Boot 4 Testing Notes

- `@MockBean` replaced by `@MockitoBean` (`org.springframework.test.context.bean.override.mockito`)
- `@WebMvcTest` moved to `org.springframework.boot.webmvc.test.autoconfigure` (requires `spring-boot-starter-webmvc-test`)
- `ObjectMapper` not auto-configured in WebMvc test slice — instantiate manually

## Boundaries

- **Always:** Run `./mvnw clean package` before commits; follow naming conventions; return proper HTTP status codes
- **Ask first:** Adding dependencies; changing package structure; adding database
- **Never:** Commit secrets; commit IDE-specific files; commit build artifacts

## Success Criteria

- [x] `./mvnw clean package` passes
- [x] `./mvnw test` passes (14 tests)
- [x] CRUD endpoints (GET all, GET by ID, POST, PUT, DELETE) for Item resource
- [x] Proper HTTP status codes (200, 201, 204, 404)
- [x] Global exception handling with consistent error response format
- [x] Project published to `frehen-ai` GitHub org

## Decisions

| Decision | Rationale |
|----------|-----------|
| Maven over Gradle | Gradle 8.14's embedded Kotlin cannot parse Java 25 version strings |
| No Actuator | Keep it minimal per requirements |
| ConcurrentHashMap storage | No database requested; thread-safe in-memory store |
| Records for models | Immutable, concise, idiomatic Java 25 |
