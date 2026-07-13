# Version B — AI-Assisted Course Registration System

Console-based **Course Registration System** written in Java using an **AI-assisted** development approach (Cursor / ChatGPT-style tooling). Solves the same problem as Version A with improved structure, validation, and error handling.

## Overview

Version B lets an administrator manage students, courses, and course registrations through a text menu. Data is stored in memory for the duration of the program run (no database).

Compared with Version A, this version was designed and coded with AI assistance to apply:

- Repository pattern (instead of public static lists)
- Custom domain exceptions
- Stronger input validation
- Duplicate ID / duplicate registration prevention
- Registration timestamps
- Shared, safe console input helpers

## Features

1. Register a student  
2. Add a course  
3. View all students  
4. View all courses  
5. Register a student to a course  
6. View courses for a student  
7. Drop a course for a student  
8. Exit  

## Project Structure

```
VersionB_AiAssisted/
├── README.md
└── src/
    ├── Main.java                      # Menu and dependency wiring
    ├── model/
    │   ├── Student.java
    │   ├── Course.java
    │   └── Registration.java         # Includes registration timestamp
    ├── repository/
    │   ├── StudentRepository.java
    │   ├── CourseRepository.java
    │   └── RegistrationRepository.java
    ├── exception/
    │   ├── ValidationException.java
    │   ├── EntityNotFoundException.java
    │   └── DuplicateEntityException.java
    ├── service/
    │   ├── StudentService.java
    │   ├── CourseService.java
    │   └── RegistrationService.java
    └── util/
        └── ConsoleInput.java          # Validated console input
```

### Layer responsibilities

| Package       | Role |
|---------------|------|
| `model`       | Domain classes |
| `repository`  | Encapsulated in-memory storage and queries |
| `exception`   | Domain-specific runtime exceptions |
| `service`     | Business logic and console workflows |
| `util`        | Validated input helpers |
| *(root)*      | `Main` — menu loop and wiring |

## Requirements

- JDK 8 or later  
- Command line (or any Java IDE)

## How to Compile and Run

From the `VersionB_AiAssisted` folder:

```bash
javac -d bin -sourcepath src src/Main.java src/model/*.java src/repository/*.java src/exception/*.java src/service/*.java src/util/*.java
java -cp bin Main
```

## Sample Menu Flow

```
==============================
 COURSE REGISTRATION SYSTEM
      (AI-Assisted Version)
==============================
1. Register Student
2. Add Course
3. View Students
4. View Courses
5. Register Student to Course
6. View Student Courses
7. Drop Course
8. Exit
Enter Choice:
```

## Manual vs AI-Assisted Code Sections

| Section | Approach |
|---------|----------|
| Feature list and menu options (same as Version A) | Manually defined (aligned with Version A) |
| Package/folder layout decision | AI-assisted suggestion |
| `model` classes | AI-generated, then lightly reviewed |
| `repository` layer | AI-generated (replaces Version A `DataStore`) |
| Custom `exception` classes | AI-generated |
| `ConsoleInput` validation helpers | AI-generated |
| `service` classes (workflows + try/catch) | AI-generated |
| `Main` menu wiring | AI-generated |
| Compile/run verification and README | AI-assisted |

> Use this table in the report under Task 2 when identifying which sections were manual vs AI-assisted.

## AI Prompts Used During Development

Copy these into the report under Task 2 (AI prompts).

### Prompt 1 — Overall design

```
Create a Java console Course Registration System (Version B, AI-assisted)
with the same features as my Version A: register student, add course,
view students/courses, register student to course, view student courses,
drop course, exit.

Improve on Version A by using:
- repository pattern instead of public static ArrayLists
- custom exceptions for validation, not found, and duplicates
- safer console input (handle non-integer input, blank strings, email format)
- prevent duplicate student/course IDs and duplicate registrations
- add a registration timestamp

Keep it console-based, JDK 8+, no external libraries.
```

### Prompt 2 — Input utility

```
Write a ConsoleInput utility in Java that:
- safely reads integers (retry on InputMismatchException)
- reads positive integers only
- reads non-blank strings
- validates email with a simple regex
Use a single shared Scanner.
```

### Prompt 3 — Registration service

```
Implement RegistrationService that uses StudentService, CourseService,
and RegistrationRepository. Handle EntityNotFoundException and
DuplicateEntityException with clear console error messages for:
register, view student courses, and drop course.
```

## Comparison Notes (for Task 2 report)

| Criteria | Version A (Traditional) | Version B (AI-Assisted) |
|----------|-------------------------|-------------------------|
| Development time | Longer (manual design & coding) | Faster with AI scaffolding |
| Code quality | Basic OOP, public static store | Repositories, encapsulation, Optional |
| Error handling | Limited null checks | Custom exceptions + input validation |
| Readability / maintainability | Simple but loosely structured | Clearer layers; easier to extend |

## Design Notes (AI-Assisted Approach)

- Encapsulated repositories instead of mutable public static lists  
- Domain exceptions instead of only `null` / print messages  
- Central `ConsoleInput` reduces duplicated Scanner usage  
- Duplicate and format validation reduce invalid state  
- Same user-facing features as Version A for a fair comparison  

## Author

IT-3003 Individual Project — Version B (AI-Assisted)
