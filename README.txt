# Java Numerical Methods and Computational Math Exercises

## Overview

This repository contains a small collection of Java programs created for computational mathematics / numerical analysis practice. The programs demonstrate polynomial evaluation, Newton’s Method for solving nonlinear equations, and a basic experiment with large-number computation and modular arithmetic.

The main mathematical focus is the cubic equation:

```text
f(x) = x^3 + 2x^2 + 10x - 20
```

One program evaluates a sexagesimal-style approximation of the solution, while another program uses Newton’s Method to approximate the root numerically.

## Files

| File             | Description                                                                                                 |
| ---------------- | ----------------------------------------------------------------------------------------------------------- |
| `Fibanacci.java` | Converts a sexagesimal number into decimal form and evaluates the polynomial expression `x^3 + 2x^2 + 10x`. |
| `Newton.java`    | Uses Newton’s Method to solve `x^3 + 2x^2 + 10x = 20` with a tolerance of `10^-15`.                         |
| `test.java`      | Experiments with computing `9^203` and taking the result modulo 100.                                        |

## Program Details

### 1. Sexagesimal Approximation Check

`Fibanacci.java` converts the following sexagesimal-style number into decimal form:

```text
1 + 22/60 + 7/60^2 + 42/60^3 + 33/60^4 + 4/60^5 + 40/60^6
```

This produces an approximation near:

```text
1.3688081078532237
```

The program then evaluates:

```text
x^3 + 2x^2 + 10x
```

Using this value of `x`, the result is very close to `20`, which verifies that the approximation is close to a root of:

```text
x^3 + 2x^2 + 10x - 20 = 0
```

### 2. Newton’s Method Solver

`Newton.java` applies Newton’s Method to solve:

```text
x^3 + 2x^2 + 10x - 20 = 0
```

Newton’s Method uses the update formula:

```text
x_next = x_current - f(x_current) / f'(x_current)
```

For this equation:

```text
f(x) = x^3 + 2x^2 + 10x - 20
f'(x) = 3x^2 + 4x + 10
```

The program starts with:

```text
x_0 = 1.5
```

and stops when the difference between two consecutive approximations is less than:

```text
10^-15
```

### 3. Large Number and Modulo Test

`test.java` calculates:

```text
9^203
```

and then computes:

```text
9^203 mod 100
```

This program is useful as a basic experiment with exponentiation and modulo operations. However, because it uses `double`, the modulo result may not be exact for very large integers due to floating-point precision limitations. For exact modular arithmetic in Java, `BigInteger` would be more appropriate.

## How to Run

Compile the Java files:

```bash
javac Fibanacci.java Newton.java test.java
```

Run each program:

```bash
java Fibanacci
java Newton
java test
```

## Key Concepts Demonstrated

* Java programming fundamentals
* Polynomial evaluation
* Sexagesimal-to-decimal conversion
* Newton’s Method for nonlinear equations
* Numerical approximation and tolerance-based stopping conditions
* Floating-point arithmetic limitations
* Basic modular arithmetic experiment

## Possible Improvements

* Rename `Fibanacci.java` to a more descriptive name such as `PolynomialApproximation.java`.
* Rename `test.java` to `ModuloExperiment.java` and use Java class naming conventions.
* Replace `double` with `BigInteger` in `test.java` for exact modular arithmetic.
* Add comments explaining the mathematical purpose of each program.
* Add sample outputs for each file.
* Combine related programs into a structured numerical methods project.

## Project Summary

This project demonstrates early Java practice in numerical methods and computational problem solving. It shows how Java can be used to evaluate mathematical expressions, implement iterative root-finding algorithms, and explore the limitations of floating-point arithmetic.
