package library.Service;
import Model.Book;
import Model.Category;
import Model.Status;
import Service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class BookServiceTest {

    BookService bookService;
    Book book;
    String bookName;
    String authorName;
    Category category;

    @BeforeEach
    void setUp() {
        bookService = new BookService();

        bookName = "Clean Code";
        authorName = "Robert Martin";
        category = Category.PROGRAMMING;

        book = new Book(bookName, authorName, category);
    }

    @Test
    void testAddBook() {
        int bookID = 1;
        bookService.addBook(bookID, book);

        assertEquals(Status.AVAILABLE, book.getStatus());
        assertNotNull(bookService.searchBookByID(bookID));
    }

    @Test
    void testSearchBookByID() {
        int firstBookID = 1;
        int secBookID = 2;
        bookService.addBook(firstBookID, book);
        assertEquals(book, bookService.searchBookByID(firstBookID));
        assertNull(bookService.searchBookByID(secBookID));
    }

    @Test
    void testRemoveBook() {

        bookService.addBook(1, book);
        bookService.removeBook(1);
        assertNull(bookService.searchBookByID(1));
        int nonExistingID =2;
        bookService.removeBook(nonExistingID);
        assertNull(bookService.searchBookByID(2));
    }

    @Test
    void testDisplayBooks() {
        PrintStream og = System.out;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        try {
            bookService.addBook(1, book);
            bookService.displayAllBooks();
            String result = out.toString();
            assertTrue(result.contains("Clean Code"));
        } finally {
            System.setOut(og);
        }
    }

    @Test
    void testBorrowBook(){
        bookService.addBook(1,book);
        bookService.borrowBook(bookName);
        assertEquals(Status.UNAVAILABLE, book.getStatus());
    }

    @Test
    void testBorrowNonExistingBook() {
        PrintStream og = System.out;
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        System.setOut(new PrintStream(out));

        try {
            bookService.borrowBook("Unknown Book");

            String result = out.toString();

            assertTrue(result.contains("Book is Not Found"));

        } finally {
            System.setOut(og);
        }
    }

    @Test
    void testReturningBook(){
      bookService.addBook(1,book);
      bookService.borrowBook(bookName);
      bookService.returnBook(1);
      assertEquals(Status.AVAILABLE,book.getStatus());
    }

   @Test
    void testDisplayAllBooks(){
        PrintStream saveOG = System.out;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(byteArrayOutputStream));
        try
        {
            bookService.addBook(1,book);
            bookService.borrowBook(bookName);
            bookService.returnBook(1);
            String result = byteArrayOutputStream.toString();
            assertEquals(Status.AVAILABLE,book.getStatus());
        }finally {
            System.setOut(saveOG);
        }
   }





}