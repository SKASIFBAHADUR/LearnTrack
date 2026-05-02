## LearnTrack
A Core Java-based Student & Course Management System.

## Overview
LearnTrack is a robust, console-based application designed to efficiently manage students, courses, and course enrollments. Built purely with Core Java, it serves as a backend management engine that solves the problem of organizing educational records without the complexity of a database. It is intended for administrators, educators, and institutions looking for a lightweight, in-memory system to streamline academic tracking.

## Features
Student Management: Add new students, view all students, find students by their unique ID, update student details, and safely deactivate (soft delete) student records.
Course Management: Create new courses, list all available courses, search courses by ID, update course descriptions and durations, and deactivate courses.
Enrollment Management: Enroll active students into active courses, track enrollment status (ACTIVE, COMPLETED, CANCELLED) via Enums, and retrieve enrollments by student ID.
Input Validation: Centralized validation utility to ensure all inputs (e.g., non-empty names, valid emails containing @, correct IDs) are strictly sanitized before processing.
Robust Error Handling: Custom exception handling prevents application crashes and provides user-friendly error messages for invalid operations.
Architecture
LearnTrack strictly adheres to a Layered Architecture, ensuring a clean separation of concerns:

## UI Layer
Menu-driven console interfaces (Main, Students, CourseUI, EnrollmentUI) handle user interactions, reading input, and displaying output.
Service Layer: Acts as the brain of the application. It receives data from the UI, applies business rules, validates the input using InputValidator, and coordinates with the data layer.
Repository Layer: Responsible for data persistence. It utilizes ArrayList to manage collections of entities in memory and abstracts data access away from the business logic.
Entity Layer: Plain Old Java Objects (POJOs) like Student, Course, and Enrollment that represent the core domain models.
Data Flow: User Input → UI Layer → Service Layer → Repository Layer → Entity Model.

## Project Structure
src/
└── com/airtribe/learntrack/
    ├── entity/
    │   ├── Course.java
    │   ├── Enrollment.java
    │   ├── Person.java
    │   └── Student.java
    ├── enums/
    │   └── EnrollmentStatus.java
    ├── exception/
    │   ├── EntityNotFoundException.java
    │   └── InvalidInputException.java
    ├── repository/
    │   ├── CourseRepository.java
    │   ├── CourseRepositoryImpl.java
    │   ├── EnrollmentRepository.java
    │   ├── EnrollmentRepositoryImpl.java
    │   ├── StudentRepository.java
    │   └── StudentRepositoryImpl.java
    ├── service/
    │   ├── CourseService.java
    │   ├── EnrollmentService.java
    │   └── StudentService.java
    ├── ui/
    │   ├── CourseUI.java
    │   ├── EnrollmentUI.java
    │   └── Students.java
    ├── util/
    │   ├── IdGenerator.java
    │   └── InputValidator.java
    └── Main.java
## Tech Stack
Language: Java (Core)
Concepts Used: Object-Oriented Programming (OOP), Collections Framework (ArrayList), Exception Handling, Dependency Injection (Constructor-based).
Key Concepts Demonstrated
Encapsulation: Domain models tightly control their internal state using private access modifiers alongside public getters and setters.
Inheritance: The Student class efficiently inherits common properties (ID, name, email) from the Person base class while introducing specific traits (batch, active status).
Abstraction & Polymorphism: Repository interfaces (StudentRepository, etc.) abstract the underlying storage mechanisms, allowing services to interact with data generically.
Exception Handling: Dedicated custom exceptions (EntityNotFoundException, InvalidInputException) create a highly resilient application that recovers gracefully from invalid user behaviors.
Validation: The InputValidator class centralizes all sanitization logic, maintaining the Single Responsibility Principle (SRP) by keeping UI and Service layers uncluttered.
## How It Works
Launch: The application starts via Main.java, initializing Repositories and injecting them into the Services, which are then passed to the UI components.
Interaction: The user is presented with a primary menu to manage Students, Courses, or Enrollments.
Processing: When an action is selected (e.g., Add Student), the UI collects data using Scanner.nextLine() to avoid buffer bugs.
Validation & Storage: The data is passed to the Service, validated, assigned a unique ID via IdGenerator, and subsequently saved into the Repository's ArrayList.
Feedback: The user receives a clear success message or a specific error message if constraints were violated.
## How to Run
Ensure you have the Java Development Kit (JDK) installed on your system.
Clone or download the repository to your local machine.
Open your terminal or command prompt and navigate to the src directory of the project.
Compile the Java files using the following command:
bash
javac com/airtribe/learntrack/Main.java
Run the compiled application:
bash
java com.airtribe.learntrack.Main
Sample Usage
=== LearnTrack Menu ===
1) Student Management
2) Course Management
3) Enrollment Management
4) Exit
Choice: 1
--- Student Menu ---
1) Add Student
2) View All Students
3) Find Student by ID
4) Deactivate Student
5) Update Student
Choice: 1
Enter first name: John
Enter last name: Doe
Enter email: john.doe@example.com
Enter batch: Fall 2026
Is student active (true/false): true
Student added successfully: Student{id=100, firstName='John', lastName='Doe', email='john.doe@example.com', batch='Fall 2026', active=true}
Documentation
Additional documentation can be found in the Docs directory:

## Design_Notes.md: Deep dive into architectural decisions and code rationale.
Setup_Instructions.md: Detailed environment configuration guidelines.
JVM_Basics.md: Notes regarding underlying Java Virtual Machine operations.
IMAGES/img.png: Project class diagrams.
Limitations
In-Memory Storage: Due to the reliance on ArrayList, all data is ephemeral. Records will be permanently lost when the application process terminates.
Search Complexity: Searching for entities by ID involves an $O(N)$ linear scan across the arrays.
UI Constraints: The command-line interface lacks a Graphical User Interface (GUI).
Future Improvements
Database Integration: Replace the in-memory array lists with a persistent relational database (MySQL/PostgreSQL) utilizing JDBC or Hibernate.
Data Structures: Implement HashMap within the repository layers to achieve $O(1)$ constant time lookups.
REST API: Expose the backend services via Spring Boot to support web and mobile frontends.
Testing Suite: Introduce comprehensive automated unit and integration tests using JUnit and Mockito.

## Submission Status
This project satisfies all submission requirements:
- Default constructors added in Course and Enrollment
- README.md created with full documentation
- Documentation file corrected (JVM_Basics.md)
- All functional requirements implemented (UI, validations, exceptions)