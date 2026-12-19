# Lab 3 Description

For this lab I moved my Lab 2 pizza factory project into Maven.

Lab 2 already used the standard `src/main/java` and `src/test/java` layout, so I copied
`src/` into a new project folder and added a `pom.xml`. The `pom.xml` sets the project
coordinates, sets the Java release to 17, and declares JUnit 4.13.2 as a test-scope
dependency. This replaces the manual `lib/` jars and the long `javac -cp ...` commands
from Lab 2. I also pinned the Surefire plugin to 3.2.5 so `mvn test` runs the JUnit 4 tests.

I used two Maven commands:

- `mvn clean compile` deletes the old `target/` folder and compiles the source. Result: BUILD SUCCESS.
- `mvn test` compiles and runs the unit tests. Result: 8 tests run, 0 failures, BUILD SUCCESS.

The 8 unit tests in `PizzaFactoryTest` check that the factory returns the right pizza class
for each type, that every pizza works through the `Pizza` interface (Liskov principle), that a
null type returns null instead of crashing, and that `PizzaStore` can order a pizza end to end.

The video shows both Maven commands running and the passing results.