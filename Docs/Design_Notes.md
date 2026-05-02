# LearnTrack Design Notes

This document provides an overview of the architectural and design decisions made in the **LearnTrack** Java application. As a backend system, it focuses on clarity, separation of concerns, and robust object-oriented programming (OOP) principles.

---

## 1. Project Architecture

The application is built using a **Layered Architecture**. This pattern divides the system into distinct layers, each with a specific responsibility. 

The flow of data looks like this: **UI → Service → Repository → Entity**

*   **UI (User Interface)**: Handles interactions with the user (reading input and displaying output). Examples: `Students.java`.
*   **Service**: Contains the core business logic. It takes requests from the UI, validates them, and applies business rules before talking to the data layer. Examples: `StudentService.java`.
*   **Repository**: Responsible for all data access and storage operations. It acts as a collection of objects in memory. Examples: `StudentRepositoryImpl.java`.
*   **Entity**: Plain Java objects (POJOs) that represent real-world concepts (like `Student`, `Course`). They hold the state (data) of the application.

**Why Separation of Concerns?**
This design makes the codebase highly maintainable. If we want to change how data is stored (e.g., switch to a real database), we only need to change the Repository layer. The Service and UI layers remain unaffected.

---

## 2. Data Storage Choice

Currently, the application uses **`ArrayList`** as its primary data structure within the Repository layer.

**Why ArrayList?**
*   Unlike standard arrays, `ArrayList` can grow dynamically, making it easy to add new records without worrying about fixed sizes.
*   It is beginner-friendly and sufficient for a simple in-memory system.
*   *Note: This is an in-memory data store, meaning data is lost when the program terminates.*

---

## 3. OOP Principles Used

The project heavily relies on core Object-Oriented Programming principles:

*   **Encapsulation**: All fields in Entity classes (like `Course`, `Person`) are declared as `private`. They are accessed only through public `getter` and `setter` methods. This protects the internal state from unintended modifications.
*   **Inheritance**: The `Student` class `extends` the `Person` class. This allows `Student` to reuse common attributes (like `firstName`, `lastName`, `email`) while adding its own specific fields (like `batch`).
*   **Polymorphism**: The system uses interfaces (like `StudentRepository`). The Service layer depends on this interface rather than the concrete implementation (`StudentRepositoryImpl`), allowing for flexible and interchangeable data access implementations.

---

## 4. Use of Interfaces & Dependency Injection

The Repository layer defines interfaces (e.g., `StudentRepository`) which are then implemented by specific classes (e.g., `StudentRepositoryImpl`). 

Furthermore, the Services use **Dependency Injection**. For example, `StudentService` takes a `StudentRepository` in its constructor:
`public StudentService(StudentRepository studentRepository)`

**Why this approach?**
By depending on abstractions (interfaces) rather than concrete implementations, the code becomes loosely coupled. It makes unit testing significantly easier (we can inject mock repositories) and makes future upgrades (like moving to a SQL database) seamless.

---

## 5. Use of Static (IdGenerator)

The `IdGenerator` class utilizes `static` variables and methods to generate unique IDs for courses, students, and enrollments.

**Why static?**
Static members belong to the class itself, not to instances of the class. This ensures that there is only one shared counter across the entire application running in memory. It prevents ID duplication without needing to instantiate the generator class.

---

## 6. Exception Handling

The application defines custom exceptions such as `EntityNotFoundException` and `InvalidInputException`.

**Why custom exceptions?**
Instead of using generic exceptions (like `RuntimeException`), custom exceptions provide clear, domain-specific error messages. When the UI catches these exceptions, it knows exactly what went wrong (e.g., an ID was not found or input was blank) and can display a friendly error message to the user, thereby preventing the program from crashing abruptly and improving overall reliability.

---

## 7. Input Handling Design

In the UI layer, user input is consistently handled using `Scanner.nextLine()` followed by parsing (e.g., `Integer.parseInt(sc.nextLine())` or `Boolean.parseBoolean(sc.nextLine())`).

**Why `nextLine()` over `nextInt()`?**
Using methods like `nextInt()` leaves a "newline" character (`\n`) in the scanner buffer. If `nextLine()` is called immediately after, it consumes that leftover newline instead of waiting for user input, causing silent bugs. By standardizing on `nextLine()` and parsing manually, we avoid this common pitfall completely.

---

## 8. Key Design Decisions

*   **"Soft" Delete (Active Flag)**: Instead of permanently deleting records from the `ArrayList`, entities have a boolean `active` flag. When a user is "deleted", they are simply deactivated (`setActive(false)`). This preserves historical data and referential integrity (e.g., preventing errors if an enrollment points to a deleted student).
*   **Centralized Validation**: Input validation is moved out of the UI and into a dedicated `InputValidator` utility class. This ensures validation rules (like "email must contain @") are consistently applied across the app and keeps the Service and UI classes clean.
*   **Enums for Statuses**: `EnrollmentStatus` is managed via Enums. This restricts values to a predefined set (preventing typos like "ACTV" instead of "ACTIVE") and makes the code type-safe.

---

## 9. Limitations & Future Improvements

While structurally sound, the current implementation has a few limitations that can be addressed in future iterations:

*   **In-Memory Storage**: Data is lost on restart. **Improvement**: Integrate a persistent database (e.g., MySQL or PostgreSQL) using JDBC or an ORM like Hibernate.
*   **ArrayList Search Performance**: Looking up a student by ID requires iterating through the entire list ($O(N)$ time complexity). **Improvement**: Switch to a `HashMap<Integer, Student>` in the repositories for instant $O(1)$ lookups.
*   **Lack of Automated Testing**: Currently, the system relies on manual testing via the console UI. **Improvement**: Implement unit tests using JUnit and Mockito to automatically verify Service and Repository logic.
