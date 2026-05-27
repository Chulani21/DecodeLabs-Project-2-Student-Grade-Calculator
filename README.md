# DecodeLabs-Project-2-Student-Grade-Calculator

## Overview
This project is part of my industrial training at **DecodeLabs**. It is a Java-based application designed to process student performance data, calculate averages, and automatically assign grades based on logical conditional branching.

## Logic Architecture
The program operates on a data-pipeline model:
1. **Input Collection**: Captures dynamic subject names and marks via user input.
2. **Data Processing**: Aggregates total marks and calculates percentages.
3. **Logic Mapping**: Evaluates the average percentage against a grading scale to assign a final grade and pass/fail status.
4. **Validation**: Includes robust checks to ensure all input marks fall within a valid range.

## Key Technical Implementation
* **Data Processing**: Managed collections of marks for arithmetic aggregation.
* **Conditional Logic**: Implemented tiered grading scales using `if-else` or `switch` statements.
* **Input Validation**: Added checks to handle non-numeric input and range violations.
* **Control Flow**: Utilized iterative structures to support multiple subject entries.

## How to Run
1. Ensure you have the Java Development Kit (JDK) installed.
2. Compile the code: `javac StudentGradeCalculator.java`
3. Run the program: `java StudentGradeCalculator`

## Status
- [x] Input Validation Implemented
- [x] Grade Calculation Logic Operational
- [x] Pass/Fail Status Automated
