# Core Java OOP, Collections Framework & Exception Hierarchy

A Java 17 Maven project for the RabTech Academy Task 03 brief. It models a small employee business-management engine and demonstrates OOP, records, generic collections, Streams/Lambdas, and custom checked/unchecked exceptions.

## Requirements
- JDK 17+
- Maven 3.8+

## Run
```bash
mvn clean test
```

## Features
- **Encapsulation:** private fields with validated accessors in `Employee`.
- **Inheritance & abstraction:** abstract `Employee`; concrete `Manager` and `Developer`; polymorphic bonus calculation.
- **Records:** immutable `Department` and `EmployeeSummary` value/projection types.
- **Collections:** `List<Employee>` preserves insertion order, `Set<String>` enforces unique IDs, and `Map<String, Employee>` supports direct lookup.
- **Streams & lambdas:** role filtering, salary filtering and sorting, name sorting, grouping, and payroll reduction.
- **Custom exceptions:** checked `EmployeeAlreadyExistsException` and `EmployeeNotFoundException`; unchecked `InvalidEmployeeDataException` plus constructor validation.
- **JUnit 5:** tests for inheritance, bonuses, duplicates, missing records, filtering, grouping, payroll, records, invalid input, and removal consistency.

## Project structure
```
src/main/java/com/rabtech/core/
  model/       Employee, Manager, Developer, Department, EmployeeSummary
  exception/   checked and unchecked business exceptions
  service/     EmployeeManagementService
src/test/java/com/rabtech/core/
  EmployeeManagementServiceTest.java
```

## GitHub submission
1. Extract this ZIP.
2. Open the extracted folder in IntelliJ IDEA as a Maven project.
3. Run `mvn clean test` and confirm all tests pass.
4. Create a public GitHub repository, for example `rabtech-core-java-business-engine`.
5. From this project folder run:
   ```bash
   git init
   git add .
   git commit -m "Complete Core Java OOP and Collections task"
   git branch -M main
   git remote add origin https://github.com/YOUR-USERNAME/rabtech-core-java-business-engine.git
   git push -u origin main
   ```
6. Paste the public repository URL into RabTech Task 03 submission.

Replace `YOUR-USERNAME` with your GitHub username. Do not submit until you have run the tests locally and reviewed the code.
