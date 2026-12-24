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
