# Copilot Custom Instructions

# Copilot Custom Instructions for Spring Boot Project

## General Guidelines

- Use object-oriented programming principles throughout the project.
- Apply the SOLID principles in all class and interface designs.
- Ensure all method names use standard Java camelCase conventions and are descriptive.
- Structure your code according to industry best practices for Spring Boot and OOP.

---

## Project Structure

Organize all code in clearly separated packages:

- `controller`: All REST controllers.
- `service`: Business logic and application services.
- `util`: Utility and helper classes.
- `model`: Entities, domain models, and data objects.
- `repository`: Persistence interfaces (if needed).
- Place the main application entry point in the root package.

Each package should contain only its relevant class types for separation of concerns and easier maintenance.

---

## Object-Oriented Programming Best Practices

- **Encapsulation**: Make fields private and provide public getters/setters as needed. Expose only what is necessary.
- **Abstraction**: Use interfaces and abstract classes to define contracts and hide implementation details.
- **Inheritance**: Use inheritance where it models real relationships. Prefer composition to avoid deep inheritance trees.
- **Polymorphism**: Program to interfaces, not implementations. Use method overriding for flexible behavior.
- **Cohesion**: Classes should represent a single concept or entity.
- **Loose Coupling**: Minimize dependencies between classes; use dependency injection for services.
- **Avoid Code Duplication**: Extract common logic into util or base classes.

---

## SOLID Principles

- **Single Responsibility**: Every class should have one clear responsibility.
- **Open/Closed**: Classes should be open for extension, closed for modification. Use interfaces or abstract classes for extensibility.
- **Liskov Substitution**: Subclasses should be usable anywhere their parent is expected.
- **Interface Segregation**: Prefer several small, focused interfaces over large, general ones.
- **Dependency Inversion**: Depend on abstractions, not on concrete classes. Inject dependencies via constructors.

---

## Method Naming and Standards

- Use descriptive, meaningful names in camelCase (e.g., `calculateTotal`, `getPlayerHand`).
- Avoid abbreviations except for universally understood terms.
- Methods should perform one clear action and be as short as possible.
- Use JavaDocs for all public methods and classes.

---

## Controller, Service, and Util Class Placement

- Place all controllers under the `controller` package.
  - Controllers should only handle HTTP request mapping and delegate business logic to services.
- Place all business logic and transactional code in the `service` package.
  - Services should be stateless where possible and use dependency injection.
- Place all utility and helper classes in the `util` package.
  - Utility classes should be stateless and provide static methods.

---

## Additional Best Practices

- Use constructor injection for all dependencies.
- Avoid field injection.
- Group related classes and files together for maintainability.
- Handle errors and exceptions gracefully.
- Do not expose internal fields or logic outside their intended package.
- Keep classes and methods focused and concise.

---

## Example Package Structure

```
com.yourorg.yourapp/
  ├─ controller/   // REST controllers
  ├─ service/      // Service and business logic
  ├─ util/         // Utility/helper classes
  ├─ model/        // Domain models/entities
  ├─ repository/   // Persistence layer
  └─ YourAppApplication.java // Main entry point
```

---

## Example Class Layouts

```java
// controller/BlackjackController.java
@RestController
@RequestMapping("/api/blackjack")
public class BlackjackController {
    private final BlackjackService blackjackService;

    @Autowired
    public BlackjackController(BlackjackService blackjackService) {
        this.blackjackService = blackjackService;
    }

    @GetMapping("/deal")
    public ResponseEntity<GameState> deal() {
        return ResponseEntity.ok(blackjackService.deal());
    }
}
```

```java
// service/BlackjackService.java
@Service
public class BlackjackService {
    public GameState deal() {
        // Business logic here
    }
}
```

```java
// util/CardUtils.java
public class CardUtils {
    public static List<Card> shuffleDeck(List<Card> deck) {
        // Utility logic here
    }
}
```

---
**Always follow these rules when generating code for this project.**


# Copilot Custom Instructions for Java Unit Testing

## General Guidelines

- Write clear, focused unit tests for all public methods and important logic.
- Follow Java unit testing best practices for maintainability and effectiveness.
- Use JUnit 5 as the standard testing framework.

---

## Test Structure & Organization

- Place all test classes in the `src/test/java` directory, mirroring the main package structure.
- Name test classes after the classes they test, with the `Test` suffix (e.g., `BlackjackServiceTest` for `BlackjackService`).
- Use descriptive, meaningful method names for test cases (e.g., `shouldReturnCorrectScoreWhenBlackjack`, `shouldThrowExceptionOnInvalidBet`).

---

## Test Writing Best Practices

- **Test One Thing:** Each test should verify a single piece of behavior or logic.
- **Arrange-Act-Assert:** Organize each test into setup (arrange), execution (act), and verification (assert).
- **Use Assertions:** Assert expected results using JUnit’s assertion methods (e.g., `assertEquals`, `assertTrue`, `assertThrows`).
- **Keep Tests Independent:** Tests should not depend on each other and should run in any order.
- **Repeatable Tests:** Each test should produce the same result regardless of environment or previous test runs.
- **Test Edge Cases:** Cover typical, boundary, and exceptional scenarios.
- **Use Meaningful Test Data:** Make test data relevant and straightforward.
- **Leave comments:** Always add GIVEN, WHEN, THEN comments before every test to undertsand the use case
- **Leave a comment at the top of the test class file:** Leave a comment at the top of the test class file with the github handle of the user who is making changes to the file with the date the changes are being made


---

## Mocking & Isolation

- Use mocking frameworks (e.g., Mockito) to isolate the unit under test from dependencies.
- Mock external systems, databases, and complex collaborators.
- Avoid testing multiple units together; use integration tests for end-to-end scenarios.

---

## Maintainability & Readability

- Write self-explanatory test code; add comments only where necessary.
- Remove duplication in test setup using helper methods or test fixtures.
- Refactor tests as the production code evolves.
- Avoid unnecessary setup and teardown—keep tests lean.

---

## Performance & Speed

- Ensure unit tests execute quickly.
- Avoid slow operations (e.g., file I/O, network calls) in unit tests.
- Use timeouts for tests that may hang.

---

## Example Test Layout

```java
// src/test/java/com/casino/blackjack/service/BlackjackServiceTest.java

class BlackjackServiceTest {

    private BlackjackService blackjackService;

    @BeforeEach
    void setUp() {
        blackjackService = new BlackjackService();
    }

    @Test
    void shouldReturnCorrectScoreForBlackjack() {
        // Arrange
        Player player = new Player();
        player.addCard(new Card("A", "Spades"));
        player.addCard(new Card("K", "Hearts"));

        // Act
        int score = blackjackService.calculateScore(player);

        // Assert
        assertEquals(21, score);
    }

    @Test
    void shouldThrowExceptionOnInvalidBet() {
        // Arrange
        Player player = new Player();
        // Act & Assert
        assertThrows(InvalidBetException.class, () -> blackjackService.placeBet(player, -100));
    }
}
```

---

## Coverage & Reporting

- Aim for high code coverage but prioritize meaningful tests over coverage percentage.
- Use coverage tools (e.g., JaCoCo) to identify untested parts of the codebase.

---

**Always apply these instructions and best practices when generating or reviewing unit tests for this project.**