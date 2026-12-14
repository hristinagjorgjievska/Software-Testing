# Software Testing Laboratory Exercises
### 1. Laboratory exercise 1 - Static Analysis and JUnit Testing
- Ran Checkstyle static analysis on a small Java shop project and fixed the reported issues (magic numbers, missing braces, unused imports). Wrote JUnit 5 unit tests for Product, PriceCalculator and OrderService, using parameterized tests for boundary values and Mockito mocks for the repositories and the notifier.

### 2. Laboratory exercise 2 - Integration Testing
- Set up the test environment for two Spring Boot applications (test dependencies, Maven Failsafe and an in-memory H2 test profile). Wrote integration tests bottom-up: repositories with the database, the service, the HTTP client against a local test server, the full REST API with MockMvc and batch transaction rollback.

  
### 3. Laboratory exercise 3 - Selenium UI Testing
- Wrote Selenium UI tests for adding, searching and deleting users in the OrangeHRM demo application, using the Page Object pattern. Each test creates its own unique users and deletes them afterwards, and saves a screenshot and the page HTML when it fails.



### 4. Laboratory exercise 4 - API Testing with Postman
- Wrote automated Postman tests for the GoRest v3 REST API, covering create, read, update and delete for users, posts and comments. The tests cover missing and invalid fields, non-existent records, requests without a token or with a wrong token, and attempts to change the sample data. After every change a GET request checks the new state. Each folder creates its own data and deletes only the records it created. The collection runs from the command line with Newman and can be repeated several times in a row.
