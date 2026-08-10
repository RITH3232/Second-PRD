# Requirement 9 — Login Attempt and Account Security Simulator

## Problem Statement

Create a Java program that simulates repeated login attempts using hard-coded credentials.

## Hard-Coded Details

Declare:

* Correct username
* Correct PIN
* Username used in attempt 1
* PIN used in attempt 1
* Username used in attempt 2
* PIN used in attempt 2
* Username used in attempt 3
* PIN used in attempt 3

## Rules

* Maximum attempts are `3`
* Both username and PIN must be correct
* Stop when login is successful
* Lock the account after three failed attempts
* Display remaining attempts

## Program Requirements

Display:

* Attempt number
* Username status
* PIN status
* Login success or failure
* Remaining attempts
* Account-lock status
* Final message

## Mandatory Concepts

* `while` or `do-while`
* `String`
* Relational operators
* Logical operators
* Increment or decrement operator
* Nested conditions
* Ternary operator

## Sample Output

```text
LOGIN SECURITY REPORT

Attempt 1
Username Status: Correct
PIN Status: Incorrect
Login Result: Failed
Remaining Attempts: 2

Attempt 2
Username Status: Correct
PIN Status: Correct
Login Result: Successful

Welcome, learner01.
```
