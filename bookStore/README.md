# BookStore API Test Framework

This framework is designed for automated API testing of a BookStore application using Java, TestNG, RestAssured, and ExtentReports.

## Features
- Automated API tests for Book and User endpoints
- Random test data generation using Java Faker
- JSON payload serialization/deserialization
- ExtentReports for rich HTML reporting
- TestNG for test management and execution

## Project Structure
- `src/main/java/com/bookStore/` - Main Java classes and utilities
- `src/main/resources/` - JSON payloads and endpoint properties
- `src/test/java/com/bookStore/` - Test classes
- `src/test/resources/` - TestNG configuration
- `target/` - Compiled classes and test reports

## Setup
1. Ensure you have Java 8+ and Maven installed.
2. Clone the repository or copy the project files.
3. Install dependencies:
   ```
   mvn clean install
   ```

## Running Tests
To run all tests:
```
mvn test
```
To run a specific test method:
```
mvn -Dtest=BookStoreApiTest#testAddBook test
```

## ExtentReports
After running tests, view the HTML report at `ExtentReport.html` in the project root.

## Customizing Test Data
- Book payloads are generated randomly for each test run using the Faker library.
- You can modify payload generation logic in `BookPayloadGenerator.java`.

## Adding New Tests
- Add new test methods to `BookStoreApiTest.java` or create new test classes in `src/test/java/com/bookStore/`.
- Use RestAssured for API requests and TestNG for assertions.

## Contact
For questions or issues, please contact the project maintainer.
