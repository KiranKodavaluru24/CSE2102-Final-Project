# CSE 2102 - Lab 3: Pizza Factory with Maven

Lab 2 (Factory pattern pizza store) converted to a Maven project.

## Requirements

- Java 17 or newer
- Maven 3.9 or newer

JUnit 4.13.2 is downloaded automatically by Maven, so no manual jars are needed.

## Build

    mvn clean compile

## Test

    mvn test

Expected result: `Tests run: 8, Failures: 0, Errors: 0` and `BUILD SUCCESS`.

## Run

Compile first, then run the PizzaStore main class:

    java -cp target/classes PizzaStore

This orders one of every pizza type (Cheese, Greek, Pepperoni, Gluten Free, Vegan)
through the PizzaFactory and prints each step.

## Project Structure
    pom.xml
    src/main/java/   source code (Pizza, PizzaFactory, PizzaStore, pizza types)
    src/test/java/   JUnit 4 tests (PizzaFactoryTest)

### Pattern Discussion

 -Factory Method Pattern: `PizzaFactory.pizzaOrder(PizzaType)` centralizes object creation so `PizzaStore` never instantiates concrete pizza classes directly.
 -Liskov Substitution Principle (LSP):`PizzaStore` and the tests interact with every pizza strictly through the `Pizza` interface.
 -Maven Build Automation: Moving to `pom.xml` replaces Lab 2's manual `lib/` JARs and long `javac -cp` commands with declarative dependency management and automated test execution via `maven-surefire-plugin` 3.2.5.

See `DESCRIPTION.md` for full migration notes.