# Community Health-Centre Appointment and Queue Management System

**Course:** CSA09 – Programming in Java  
**Assignment:** Assignment 1 – CO1 (Object-Oriented System Design and Implementation)  
**Student:** Darun Kathir  
**Register Number:** 1925260009  
**Repository:** https://github.com/DARUN-KATHIR02/CSA09-1925260009-Assignment1

## Overview
A Java 17 console prototype for a community health centre. It demonstrates patient registration, appointment allocation, doctor schedules, unique tokens, priority-based queues, consultation billing, teleconsultation, and subsidised fees.

## Assignment coverage
All ten questions are answered in `docs/ASSIGNMENT-REPORT.md` and in the question-wise folders under `questions/`. The integrated implementation is in `src/`. Screenshot/evidence placeholders are intentionally omitted so the student can add their own execution screenshots later.

## Requirements
- JDK 17 or later
- Terminal / command prompt
- No third-party libraries or database required

## Compile
From the repository root:

```bash
javac -d out src/model/*.java src/service/*.java src/app/*.java
```

## Run
```bash
java -cp out app.Main
```

The demonstration registers walk-in, appointment and emergency patients, allocates an appointment, processes the waiting queue, calculates bills (including a teleconsultation and an eligible subsidy), and prints a daily summary.

## Project structure
```text
src/
  model/       Patient types, Doctor, Appointment, Bill and interfaces
  service/     HealthCentreService and fee policies
  app/         Console entry point
questions/
  Q1/ ... Q10/ Question-wise analysis and design answers
docs/
  ASSIGNMENT-REPORT.md  Consolidated report, test plan, UML and conclusions
```

## Design notes
- Patient categories are represented by subclasses; emergency status is explicit and receives the highest queue priority.
- Appointment conflict detection is performed per doctor and date/time slot.
- Tokens are unique within one running centre instance. A production multi-branch system should use a database sequence or distributed ID service.
- Money uses `BigDecimal` to avoid binary floating-point rounding.
- The in-memory prototype does not persist records after the program exits.

## Test execution
The demonstration output is deterministic for its sample data. A test matrix with expected and observed behaviour is documented in the report. Run the program locally and add your own screenshots to the submission if required.

## Academic integrity
Review and understand the implementation, execute it yourself, and adapt the sample data or design decisions as appropriate before submission.

## Question-wise Java programs

Each question folder now contains a standalone `Main.java` and its own `README.md` with compile/run commands. Run the following commands from the selected question folder:

```bash
javac Main.java
java Main
```

| Question | Source code | Main concept demonstrated |
|---|---|---|
| Q1 | [questions/Q1/Main.java](questions/Q1/Main.java) | Candidate classes, objects and business rules |
| Q2 | [questions/Q2/Main.java](questions/Q2/Main.java) | Data types, jagged arrays, parsing and validation |
| Q3 | [questions/Q3/Main.java](questions/Q3/Main.java) | Slot allocation, loops and priority queue selection |
| Q4 | [questions/Q4/Main.java](questions/Q4/Main.java) | Classes, constructors, object relationships |
| Q5 | [questions/Q5/Main.java](questions/Q5/Main.java) | Static members and multi-branch limitation |
| Q6 | [questions/Q6/Main.java](questions/Q6/Main.java) | Inheritance hierarchy and super constructor |
| Q7 | [questions/Q7/Main.java](questions/Q7/Main.java) | Overriding, overloading and runtime polymorphism |
| Q8 | [questions/Q8/Main.java](questions/Q8/Main.java) | Abstract class and multiple interfaces |
| Q9 | [questions/Q9/Main.java](questions/Q9/Main.java) | Encapsulation, access control and validation |
| Q10 | [questions/Q10/Main.java](questions/Q10/Main.java) | Integrated registration, booking, queue and billing prototype |

The shared, package-based implementation remains under `src/`; Q10's standalone program is a compact question-folder demonstration. Evidence screenshots are intentionally left for the student to capture after running the programs locally.
