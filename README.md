# Library Management System (LMS)

A simple **Library Management System** built with Java. This project is a menu-driven console application that allows librarians to manage books and members, while members can search for books, check their availability, and borrow or return them.

## Features

### Book Management
- Add new books.
- Remove books using their IDs.
- Display all books.
- Search for books by:
  - ID
  - Name
  - Author
- Update book information:
  - Book name
  - Author name
  - Category
- Manage book availability using an enum-based status.

### Member Management
- Register new members.
- Remove members using their IDs.
- Display all registered members.
- Search for members by ID.

### Member Features
- Search for books.
- Browse books by category.
- Check book availability.
- Borrow available books.
- Return borrowed books.

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- HashMap
- Enum
- Java Collections Framework

## Project Structure

```text
LibraryManagementSystem/
│
└── src/
<<<<<<< HEAD
    ├── java.java.Main.java
    │
    ├── main.Model/
=======
    ├── Model/
>>>>>>> aea616798ed2ad5eed209e4a8c8718e9df3636e3
    │   ├── Book.java
    │   ├── Category.java
    │   ├── Librarian.java
    │   ├── Library.java
    │   ├── Member.java
    │   └── Status.java
    │
<<<<<<< HEAD
    └── main.Service/
        ├── BookService.java
        └── MemberService.java
=======
    ├── Service/
    │   ├── BookService.java
    │   └── MemberService.java
    │
    └── Main.java
>>>>>>> aea616798ed2ad5eed209e4a8c8718e9df3636e3
```

## Concepts Practiced
- Encapsulation
- Classes and Objects
- Constructors
- Getters and Setters
- Enums
- HashMap
- Java Collections Framework
- CRUD Operations
- Object References
- Loops and Conditional Statements
- Methods and Packages

## How to Run

1. Clone the repository:

```bash
git clone REPOSITORY_URL
```

2. Open the project in your preferred Java IDE.

3. Run `java.java.Main.java`.

4. Follow the menu instructions in the console.
