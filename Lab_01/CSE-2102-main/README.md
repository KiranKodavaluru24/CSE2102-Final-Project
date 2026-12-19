# Lab 1: Java Inheritance and JUnit 4 — Hybrid Vehicle MPG/MPGe

This project models a `HybridVehicle` that implements a `GasolineInterface`
and an `ElectricInterface`, computes gas MPG, electric MPGe, and an
averaged hybrid-mode MPG, and is verified with JUnit 4 unit tests.

## Project layout

```
c/  GasolineInterface.java, ElectricInterface.java,
    HybridVehicle.java, CarRunner.java
u/  HybridVehicleTests.java
```

## Requirements

- JDK (version 27.0.1.1)
- Internet access to download the JUnit 4 and Hamcrest jars

## 1. Get the JUnit 4 / Hamcrest jars

From the repo root:

```bash
curl -O https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar
curl -O https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar
```

## 2. Build (compile)

```bash
javac -cp junit-4.13.2.jar c/GasolineInterface.java c/ElectricInterface.java c/HybridVehicle.java c/CarRunner.java u/HybridVehicleTests.java
```

## 3. Run the program

```bash
java -cp "./" c.CarRunner
```

Expected output:

```
==== HybridVehicle CarRunner ====
Fully-gas MPG:  20.00 MPG
Fully-Electric MPGe:  144.43 MPGe
Half-gas/half-electric avg:  82.21 (MPG+MPGe)/2
```

## 4. Run the unit tests

```bash
java -cp "junit-4.13.2.jar:hamcrest-core-1.3.jar:./" org.junit.runner.JUnitCore u.HybridVehicleTests
```

Expected output (your time will differ):

```
JUnit version 4.13.2
.......
Time: 0.015

OK (7 tests)
```

## Architecture

```mermaid
classDiagram
    class GasolineInterface
    <<interface>> GasolineInterface
    class ElectricInterface
    <<interface>> ElectricInterface
    GasolineInterface <|.. HybridVehicle : implements
    ElectricInterface <|.. HybridVehicle : implements
    CarRunner ..> HybridVehicle : uses
    HybridVehicleTests ..> HybridVehicle : tests
```

### Pattern discussion

The project keeps gasoline and electric behavior in separate interfaces because they are two different capabilities with different inputs: miles and gallons for one, miles and kWh for the other. A gas-only or electric-only car could implement just the one it needs.

Because `HybridVehicle` implements both interfaces, it must provide every method they declare: the efficiency calculations (`calcGasMPG` and `calcMPGe`), the setters for miles and fuel or energy used, and the get and set methods for cost. It also adds its own method, `calcAverageHybridMPG`.

`CarRunner` creates a `HybridVehicle`, gives it sample prices, miles, gallons and kWh, then calls the three calculations and prints the results.

See `LAB_REPORT.md` for the AI system used and the prompt log.