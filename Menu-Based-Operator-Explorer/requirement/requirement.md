# Requirement 7 — Menu-Based Operator Explorer

## Problem Statement

Create a menu-driven Java program that performs operations on two hard-coded numbers.

## Hard-Coded Values

Declare:

* First number
* Second number
* A sequence of menu choices

Since runtime input is not allowed, menu choices must also be hard-coded.

Example concept:

```text
First operation choice: Addition
Second operation choice: Increment
Third operation choice: Comparison
Final operation choice: Exit
```

Create numeric values for the menu choices.

## Menu Options

```text
1. Addition
2. Subtraction
3. Multiplication
4. Division
5. Remainder
6. Increment First Number
7. Decrement Second Number
8. Compare Numbers
9. Change Sign
10. Exit
```

## Program Requirements

The program must:

* Display the selected operation
* Perform multiple operations using a loop
* Update values after increment, decrement, or sign change
* Handle division by zero
* Handle an invalid hard-coded menu choice
* Stop when the exit choice is reached

## Mandatory Concepts

* `switch`
* `do-while`
* Arithmetic operators
* Assignment operators
* Relational operators
* Unary plus
* Unary minus
* Increment
* Decrement
* Ternary operator

## Sample Output

```text
Initial First Number: 12
Initial Second Number: 5

Selected Operation: Addition
Result: 17

Selected Operation: Increment First Number
Updated First Number: 13

Selected Operation: Compare Numbers
Result: First number is greater.

Selected Operation: Change Sign
Updated First Number: -13

Selected Operation: Exit
Operator Explorer Closed.
```
