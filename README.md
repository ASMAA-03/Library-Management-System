# Library Management System (LMS)

A console-based Library Management System built with Java and Object-Oriented Programming (OOP) principles. The application allows librarians to manage books and members, while members can browse the library, search for books, and borrow or return them.

## Features

### Librarian
- Add new books to the library.
- Manage book information.
- Register and manage library members.
- View available books.

### Member
- Browse the library's books.
- Search for books.
- Check book availability.
- Borrow available books.
- Return borrowed books.

## Technologies & Concepts

- **Java 25** – Main programming language.
- **Maven** – Dependency management and build automation.
- **JUnit 5** – Unit testing framework.
- **Object-Oriented Programming (OOP)** – Classes, objects, encapsulation, and relationships.
- **Collections Framework** – Using HashMap to manage books and members.
- **Enums** – Representing book categories and availability status.

## Project Structure

```text
LibraryManagementSystem/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── Model/
│   │   │   ├── Service/
│   │   │   └── Main.java
│   │   │
│   │   └── resources/
│   │
│   └── test/
│       ├── java/
│       │   └── library/
│       │       └── Service/
│       │           ├── BookServiceTest.java
│       │           └── MemberServiceTest.java
│       └── resources/
│
├── pom.xml
└── README.md
```

## Testing

JUnit 5 is used for unit testing the application's service classes.

The project includes unit tests for:

- **BookService** – Testing book management operations.
- **MemberService** – Testing member management operations.

Tests cover successful operations, invalid operations, and edge cases to verify the expected behavior of the application.

Maven is used to manage testing dependencies and run the test suite.

## Build & Run

1. Clone the repository:

```bash
git clone <repository-url>
```

2. Open the project in IntelliJ IDEA.

3. Load the Maven project and its dependencies.

4. Run `Main.java` to start the application.

5. To run the unit tests using Maven:

```bash
mvn test
```
