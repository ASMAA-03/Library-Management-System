# Library Management System

A **console-based Library Management System** developed using Java. The project allows librarians to manage books and members, while members can search for books and borrow or return them.

## Features

### Librarian
- Add new books.
- Remove books.
- Search for books by ID and name.
- Display all books.
- Search and display books by category.
- Update book information.
- Add and remove library members.
- Search for members.

### Member
- Search for books.
- Display available books.
- Borrow books.
- Return borrowed books.

### Book Management
- Automatically generate unique IDs for books.
- Track book availability using `AVAILABLE` and `UNAVAILABLE` statuses.
- Organize books using categories.

### Member Management
- Automatically generate unique IDs for members.
- Add, remove, and search for members.

## Project Structure

The project is organized into the following packages:

- **Model:** Contains the main entities and enums, such as `Book`, `Member`, `Librarian`, `Category`, and `Status`.
- **Service:** Contains the business logic for managing books and members.
- **Menu:** Handles user interaction through the Librarian and Member menus.

## Data Management

- Uses `HashMap` to store books and members.
- Uses shared `BookService` and `MemberService` instances across the Librarian and Member menus.
- Ensures that changes made through one menu are reflected in the other menus during the application session.

## Testing

The project uses **JUnit 5** for unit testing.

- `BookServiceTest` tests book management operations.
- `MemberServiceTest` tests member management operations.
- Tests cover adding, removing, searching, and displaying books and members.
- Uses assertions to verify expected results.
- Uses `ByteArrayOutputStream` and `PrintStream` to capture and test console output.
- Uses `ByteArrayInputStream` to simulate user input during tests.

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Maven dependencies are installed.
4. Run the `Library` main class.

## Running Tests

Run the tests using Maven:

```bash
mvn test
```
