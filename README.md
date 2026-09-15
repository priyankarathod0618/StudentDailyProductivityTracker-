# Student Productivity — Daily Expense & Productivity Tracker

<p align="center">
  <strong>Console-Based Student Productivity & Expense Management System</strong>
</p>

<p align="center">
  Track daily activities, productivity, expenses, savings goals, and important reminders through a simple Java application.
</p>

<p align="center">

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=flat-square\&logo=openjdk\&logoColor=white)
![OOP](https://img.shields.io/badge/OOP-Java-007396?style=flat-square)
![Console](https://img.shields.io/badge/Application-Console-555555?style=flat-square)

</p>

> Developed as a **B.Tech CSE 1st-semester academic project**.

---

## Overview

**Student Productivity** is a console-based Java application that combines **daily productivity tracking with personal expense management**.

Users can record activities and productivity ratings, track daily expenses, set spending and saving goals, and create reminders for upcoming tasks.

---

## What It Does

| Capability               | Description                                                          |
| ------------------------ | -------------------------------------------------------------------- |
| **Activity Tracking**    | Record activities, hours spent, productivity ratings, and timestamps |
| **Expense Tracking**     | Record daily expenses with amount and category                       |
| **Expense Limit**        | Set and monitor a daily spending limit                               |
| **Saving Goal**          | Set a daily saving target and track savings                          |
| **Productivity Summary** | Calculate average daily productivity                                 |
| **Reminders**            | Create reminders for upcoming important tasks                        |
| **Input Validation**     | Validate numbers, text, ratings, yes/no inputs, and dates            |
| **Daily Report**         | Display activity, expense, and productivity summaries                |

---

## Architecture

```text
                  ┌─────────────────────┐
                  │        User         │
                  └──────────┬──────────┘
                             │
                             ▼
                  ┌─────────────────────┐
                  │  InputHelper        │
                  │ Input & Validation  │
                  └──────────┬──────────┘
                             │
                             ▼
                  ┌─────────────────────┐
                  │ Application Logic   │
                  │ Activity / Expense  │
                  │ Reminder / Profile  │
                  └──────────┬──────────┘
                             │
                             ▼
                  ┌─────────────────────┐
                  │       Report        │
                  │ Summary & Analysis  │
                  └─────────────────────┘
```

---

## Tech Stack

| Technology        | Usage                                                |
| ----------------- | ---------------------------------------------------- |
| **Java**          | Application development                              |
| **OOP**           | Classes, inheritance, polymorphism and encapsulation |
| **Java Time API** | Date and time handling                               |
| **IntelliJ IDEA** | Development environment                              |

---

## Project Structure

```text
src/
├── DailyExpenseProductivityTracker.java
├── UserProfile.java
├── Activity.java
├── Expense.java
├── Reminder.java
├── Record.java
├── Report.java
└── InputHelper.java
```

---

## Java Concepts Demonstrated

* Classes & Objects
* Inheritance
* Method Overriding
* Method Overloading
* Encapsulation
* Arrays
* Loops & Conditional Logic
* Exception-safe input validation
* `LocalDate` and `LocalTime`
* `Scanner`
* Modular class design

---

## Getting Started

### Requirements

* JDK 17 or later
* IntelliJ IDEA or any Java IDE

### Run

Clone the repository:

```bash
git clone <repository-url>
```

Open the project in your IDE and run:

```text
DailyExpenseProductivityTracker.java
```

The application runs directly in the console and guides the user through the required inputs.

---

## Sample Workflow

```text
Set daily expense limit
        ↓
Set saving goal
        ↓
Add important reminder
        ↓
Record daily activities
        ↓
Record daily expenses
        ↓
Generate productivity report
        ↓
View saving & expense status
```

---

## Project Context

**Student Productivity** was developed during the **1st semester of B.Tech Computer Science & Engineering** as an introductory Java project.

The project focuses on applying fundamental programming and object-oriented concepts to a practical everyday problem: **managing productivity and personal expenses in a single application**.

---

## Author

**Priyanka Rathod**

B.Tech Computer Science & Engineering
L. J. Institute of Engineering & Technology
Batch: 2025–2029

---

## License

Academic project developed for educational purposes.
