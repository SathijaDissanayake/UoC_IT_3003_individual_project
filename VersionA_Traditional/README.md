# Version A — Traditional Course Registration System

Console-based **Course Registration System** written in Java using a traditional OOP approach (manual design and coding, without AI assistance).

## Overview

Version A lets an administrator manage students, courses, and course registrations through a text menu. Data is stored in memory for the duration of the program run (no database or file persistence).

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
VersionA_Traditional/
├── README.md
└── src/
    ├── Main.java                 # Menu and application entry point
    ├── model/
    │   ├── Student.java
    │   ├── Course.java
    │   └── Registration.java
    ├── data/
    │   └── DataStore.java        # In-memory ArrayList storage
    ├── service/
    │   ├── StudentService.java
    │   ├── CourseService.java
    │   └── RegistrationService.java
    └── util/
        └── Input.java            # Helper for console input
```

### Layer responsibilities

| Package   | Role |
|-----------|------|
| `model`   | Domain classes (`Student`, `Course`, `Registration`) |
| `data`    | Shared in-memory lists (`DataStore`) |
| `service` | Business logic and user interaction for each feature |
| `util`    | Reusable input helpers |
| *(root)*  | `Main` — menu loop and wiring of services |

## Requirements

- JDK 8 or later  
- Command line (or any Java IDE)

## How to Compile and Run

From the `VersionA_Traditional` folder:

```bash
javac -d bin -sourcepath src src/Main.java src/model/*.java src/data/*.java src/service/*.java src/util/*.java
java -cp bin Main
```

Or from `src` (if your IDE uses `src` as the source root), run the `Main` class directly.

## Sample Menu Flow

```
==============================
 COURSE REGISTRATION SYSTEM
==============================
1. Register Student
2. Add Course
3. View Students
4. View Courses
5. Register Student to Course
6. View Student Courses
7. Drop Course
8. Exit
Enter Choice :
```

Typical use:

1. Add one or more students (option 1).  
2. Add one or more courses (option 2).  
3. Register a student to a course using their IDs (option 5).  
4. View or drop registrations as needed (options 6–7).

## Design Notes (Traditional Approach)

- Clear separation of **model**, **data**, and **service** packages  
- Encapsulation via private fields and getters/setters  
- Services use `DataStore` static lists for students, courses, and registrations  
- Console UI driven by a `switch` menu in `Main`  
- No external libraries — standard Java only  

## Author

IT-3003 Individual Project — Version A (Traditional)
