# Lab Task 03 — Student Modular Grading System

## Program description
The program asks for the student's number, name, course, and year level. It accepts three grades, calculates their average, and asks whether to display a letter grade or numeric grade.

## Methods
- `getAverage()`: computes the average of three grades.
- `getRemarks()`: returns Passed for an average of 60 or higher; otherwise Failed.
- `studInfo()`: displays the student's information.
- `getEquiv()`: converts the average based on the selected format.
- `displayResult()`: prints the average, equivalent grade, and remarks.

## Grade conversion
**Letter mode (L/l):** A (90+), B (83–89.99), C (75–82.99), D (60–74.99), F (below 60).

**Numeric mode (N/n):** 4.00 (96+), 3.50 (90–95.99), 3.00 (84–89.99), 2.50 (77–83.99), 2.00 (70–76.99), 1.00 (below 70).

## Sample run
Example grades: 90, 85, and 88. Average: 87.67. In Letter mode, the equivalent is B and the remarks are Passed.

*The sample output is illustrative, not a screenshot of an actual program run.*
