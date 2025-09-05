# Shopify Pair Programming Practice

A minimal Java project template for pair programming interviews with Shopify.

## Dependencies
- **JUnit 5**: Testing framework
- **Guice**: Dependency injection
- **Lombok**: Boilerplate code reduction

## Project Structure
```
src/
├── main/java/com/interview/
│   ├── Solution.java              # Main entry point
│   ├── config/AppModule.java      # Guice configuration
│   └── service/
│       ├── GreetingService.java   # Interface
│       └── impl/GreetingServiceImpl.java
└── test/java/com/interview/
    ├── SolutionTest.java          # Integration tests
    └── service/impl/GreetingServiceImplTest.java
```

## Quick Commands
```bash
# Compile and run
mvn compile exec:java -Dexec.mainClass="com.interview.Solution"

# Run tests
mvn test

# Run specific test
mvn test -Dtest=SolutionTest
```

## Interview Template
Replace the `solve()` method in `Solution.java` with your interview problem implementation while keeping the dependency injection structure intact.
