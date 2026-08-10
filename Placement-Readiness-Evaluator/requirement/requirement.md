# Requirement 1 — Placement Readiness Evaluator

## Problem Statement

Create a Java program that evaluates whether a student is ready to attend a placement drive.

## Hard-Coded Details

Declare values for:

* Student name
* Academic percentage
* Attendance percentage
* Active backlogs
* Project completion status
* Communication score
* Aptitude score

## Eligibility Rules

A student is placement-ready only when:

* Academic percentage is at least `60`
* Attendance percentage is at least `75`
* Active backlogs are `0`
* Project is completed
* Communication score is at least `60`
* Aptitude score is at least `60`

## Program Requirements

Display:

* Student name
* Academic status
* Attendance status
* Backlog status
* Project status
* Communication status
* Aptitude status
* Final placement-readiness result
* Areas that require improvement

Use a loop to evaluate at least two different student profiles by changing or resetting hard-coded values inside the program.

## Mandatory Concepts

* Primitive data types
* `String`
* Boolean values
* Relational operators
* Logical operators
* Compound conditions
* Nested conditions
* Ternary operator
* `while` or `do-while`

## Sample Values

```text
Student Name: Ananya
Academic Percentage: 72.5
Attendance Percentage: 81
Active Backlogs: 0
Project Completed: true
Communication Score: 68
Aptitude Score: 74
```

## Sample Output

```text
PLACEMENT READINESS REPORT

Student Name: Ananya
Academic Status: Eligible
Attendance Status: Eligible
Backlog Status: Eligible
Project Status: Completed
Communication Status: Eligible
Aptitude Status: Eligible

Final Result: PLACEMENT READY
Message: All placement requirements are satisfied.
```

## Another Possible Output

```text
Student Name: Kiran
Academic Status: Eligible
Attendance Status: Not Eligible
Backlog Status: Eligible
Project Status: Not Completed
Communication Status: Eligible
Aptitude Status: Needs Improvement

Final Result: NOT PLACEMENT READY

Areas to Improve:
Attendance
Project Completion
Aptitude Score
```
