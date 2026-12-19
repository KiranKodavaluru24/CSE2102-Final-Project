# CSE 2102 - Lab 7: Thymeleaf Quiz Application (Spring Boot)

An interactive True/False quiz web application built with **Spring Boot 3.3.5**, **Java 17**, and **Thymeleaf**, featuring topic filtering, question shuffling, live progress tracking, attempt history, and JUnit 5 / `MockMvc` tests.

## Requirements

-Java 17
-Maven Wrapper (`.\mvnw.cmd` on Windows, `./mvnw` on Linux/Mac)[cite: 26, 27, 28]

## Project Layout

-`pom.xml` - Spring Boot 3.3.5 dependencies (Web, Thymeleaf, Lombok, Test)
-`src/main/java/com/example/demo/controller/HomeController.java` - Route handlers and session flow
-`src/main/java/com/example/demo/model/` - `QuizSession`, `QuizAttemptRecord`, helper models, and `questions/` True/False classes
-`src/main/resources/templates/` - `home.html`, `question.html`, `quiz-result.html`, `result.html`, `greeting.html`
-`src/test/java/com/example/demo/` - `ModelUnitTests`, `QuizFunctionalTests`, `WebsiteApplicationTests`

## Run Tests

Windows (PowerShell):

```powershell
.\mvnw.cmd test
```

Linux/Mac:

```bash
./mvnw test
```

## Run the Server

Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

Linux/Mac:

```bash
./mvnw spring-boot:run
```

Open `http://localhost:8080` in your browser.

## Architecture

```mermaid
flowchart LR
    B["<b>Browser / MockMvc</b><br/>HTTP requests & forms"] --> C["<b>HomeController</b><br/>Routes & session state"]
    C --> M["<b>Models & Questions</b><br/>QuizSession, QuizAttemptRecord,<br/>ArrayQuestionsTrueFalse"]
    C --> V["<b>Thymeleaf Views</b><br/>home, question,<br/>quiz-result, result, greeting"]
    T["<b>JUnit 5 + MockMvc</b><br/>ModelUnitTests,<br/>QuizFunctionalTests"] -.-> C
    T -.-> M
```

### Key Fixes & Features

-Starter Bug Fixes:Removed the static list bug in `ArrayQuestionsTrueFalse` that duplicated questions across instances, fixed 0-based indexing and infinite modulo looping, and added validation for empty submissions.
-Quiz Experience:Supports player name entry, category filtering (`All Topics`, `Astronomy`, `Software Engineering`), shuffling, progress bar + feedback banners, final score summary (`quiz-result.html`), and session attempt history[cite: 28].
-Verification: Covers model logic with JUnit 5 (`ModelUnitTests`) and end-to-end routes with Spring `MockMvc` (`QuizFunctionalTests`) alongside context startup (`WebsiteApplicationTests`).