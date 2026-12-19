# Library Management System

A console-based Library Management System developed using **Java, JDBC, and MySQL**. The application allows librarians to manage books and members, while members can search for books, borrow available books, and return borrowed books.

## Features

### Librarian
- Add and remove books.
- Search for books by ID and name.
- Search and display books by category.
- Display all books.
- Update book information.
- Add, remove, and search for members.

### Member
- Search for books.
- Display available books.
- Borrow available books.
- Return borrowed books.

### Book Management
- Automatically generate book IDs using MySQL `AUTO_INCREMENT`.
- Track book availability using `AVAILABLE` and `UNAVAILABLE` statuses.
- Organize books using categories.
- Track which member borrowed each book.

### Member Management
- Automatically generate member IDs.
- Add, remove, and search for members.

## Technologies

- Java
- JDBC
- MySQL
- Maven
- JUnit 5

## Project Structure

The project is organized into separate packages:

- **Model:** Contains the main entities and enums, such as `Book`, `Member`, `Category`, and `Status`.
- **DAO:** Handles database operations using SQL and JDBC.
- **Service:** Contains business logic and validation.
- **Menu:** Handles user interaction through the Librarian and Member menus.
- **DB:** Manages database connections.

## Database

The application uses MySQL for persistent data storage.

- `book` table: Stores book information, categories, availability status, and borrowing details.
- `member` table: Stores library member information.
- Foreign key relationship connects borrowed books to their members.

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Make sure a compatible JDK and Maven are configured.
4. Create the MySQL database.
5. Configure your database connection in `DatabaseConnection.java`.
6. Run the `Main` class.
