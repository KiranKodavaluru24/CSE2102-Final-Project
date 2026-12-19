# CSE2102-Final-Project

This repository compiles the software engineering labs completed during CSE 2102 into a single clean, artifact-free baseline. Each lab includes source code, automated tests, a `.gitignore`, a lab-specific `README.md` (overview, build/run/test instructions), and an architecture diagram with design pattern discussion.

## Labs Included

- Lab 01 (`Lab_01/`) — Initial CSE 2102 lab (migrated prior to Lab 02); see the folder for its `README.md`, architecture diagram, `.gitignore`, and tests.
- Lab 02 (`Lab_02/cse2102-lab02-main/`) — Java/JUnit 4 pizza ordering system demonstrating the Factory pattern (`Lab02_Architechure.pdf`, `PizzaFactoryTest.java`).
- Lab 03 (`Lab_03/`) — Maven-structured Java version of the Pizza Factory project (`pom.xml`, `Lab03_architecture.pdf`, `PizzaFactoryTest.java`).
- Lab 04 (`Lab_04/`) — Python/Flask HTTP service with prime factorization (`factoring.py`, `FlaskHttpExample.py`, `Lab4_Architechure.pdf`, `test_factors.py`).
- Lab 05 (`Lab_05/`) — Python/Flask publish–subscribe service (`FlaskPubSub.py`, `Lab05_architecture.pdf`, `test_pubsub.py`).
- Lab 07 (`Lab_07/basic-quiz-server-spring-boot/`) — Spring Boot/Maven True/False quiz server using MVC (`Lab7_architecture.pdf`, `ModelUnitTests.java`, `QuizFunctionalTests.java`, `WebsiteApplicationTests.java`).
- Lab 08 (`Lab_08/quiz/`) — React/Jest quiz app with MVC-style folders (`components/`, `controller/`, `model/`, `Lab8_architecture.pdf`, unit and flow tests).

## Repository Notes

- All build artifacts (`target/`, `node_modules/`, `build/`, `__pycache__/`) are excluded via per-lab `.gitignore` files.
- Each lab can be built, run, and tested independently by following the `README.md` inside its respective folder.
