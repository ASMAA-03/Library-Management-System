# Library Management System (LMS)

A simple **Library Management System** built with Java. The project allows a librarian to manage books and members through a menu-driven console application.

## Features

### Book Management
- Add new books.
- Remove books using their IDs.
- Display all books.
- Search for a book by ID.
- Update book information:
  - Book name
  - Author name
  - Category
- Choose book categories from predefined categories using an `enum`.

### Member Management
- Register new members.
- Remove members using their IDs.
- Display all registered members.
- Search for a member by ID.

### Member Features
- Search for books.
- Browse books by category.
- Check book availability.
- Borrow and return books. *(Planned feature)*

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
    ├── java.java.Main.java
    │
    ├── main.Model/
    │   ├── Book.java
    │   ├── Member.java
    │   └── Category.java
    │
    └── main.Service/
        ├── BookService.java
        └── MemberService.java
```

## Concepts Practiced
- Encapsulation
- Classes and Objects
- Constructors
- Getters and Setters
- Enums
- HashMap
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
