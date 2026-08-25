# Task Manager REST API (Spring Boot)

A Java/Spring Boot rebuild of my earlier [FastAPI task manager](https://github.com/Sakshi-source/task-manager-fastapi-react), done to pick up the Spring ecosystem end-to-end.

## Stack
- Java 17, Spring Boot 3 (Spring MVC, Spring Data JPA, Spring Security)
- H2 in-memory database (JPA-mapped, swappable for SQL Server/Oracle via `application.properties`)
- Maven build
- JUnit 5 + Mockito (unit tests on the service layer), Spring MockMvc + `spring-security-test` (controller/component-level tests), PIT (Pitest) configured for mutation testing on the service layer

## Structure
- `entity/Task.java` — JPA entity
- `repository/TaskRepository.java` — Spring Data repository with a derived query and a JPQL search query
- `service/TaskService.java` — business logic, isolated from the web layer for unit testing
- `controller/TaskController.java` — REST controller (`/api/tasks`) with full CRUD
- `config/SecurityConfig.java` — HTTP Basic auth, endpoint-level authorization rules
- `exception/GlobalExceptionHandler.java` — centralized `@RestControllerAdvice` error handling with bean-validation error responses

## Running
```
mvn spring-boot:run
```

## Testing
```
mvn test          # JUnit/Mockito unit tests + MockMvc component tests
mvn org.pitest:pitest-maven:mutationCoverage   # mutation testing
```
