package library.Service;
import Model.Book;
import Model.Category;
import Model.Status;
import Service.BookService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class BookServiceTest {

    BookService bookService;
    Book book;
    String bookName;
    String authorName;
    Category category;
    PrintStream printStream ;
    ByteArrayOutputStream outputStream ;
    ByteArrayInputStream inputStream;
    InputStream stream;

    @BeforeEach
    void setUp() {

        bookName = "Clean Code";
        authorName = "Robert Martin";
        category = Category.PROGRAMMING;

        book = new Book(bookName, authorName, category);
        printStream =System.out;
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        stream = System.in;
        bookService = new BookService();
    }

    @AfterEach
    void restoreOutput() {
        System.setOut(printStream);
        System.setIn(stream);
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
    void testBorrowBook(){
        bookService.addBook(1,book);
        bookService.borrowBook(bookName);
        assertEquals(Status.UNAVAILABLE, book.getStatus());
    }

    @Test
    void testBorrowNonExistingBook() {
            bookService.borrowBook("Unknown Book");
            String result = outputStream.toString();
            assertTrue(result.contains("Book is Not Found"));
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
            bookService.addBook(1,book);
            bookService.displayAllBooks();
            String result = outputStream.toString();
            assertTrue(result.contains("Clean Code"));
   }

   @Test
    void testDisplayBooksByName(){
            bookService.addBook(1,book);
            bookService.displayBooksByName(bookName);
            String result = outputStream.toString();
            assertTrue(result.contains("Clean Code"));
   }

   @Test
    void testDisplayBookByCategory(){
            bookService.addBook(1,book);
            bookService.displayBooksByCategory(category);
            String result = outputStream.toString();
            assertTrue(result.contains("PROGRAMMING"));
   }

   @Test
    void testUpdate(){
       inputStream = new ByteArrayInputStream("1\nClean code updated\n".getBytes());
       System.setIn(inputStream);
       bookService = new BookService();
       bookService.addBook(1,book);
        bookService.updateBookInfos(1);
        assertEquals("Clean code updated",book.getBookName());
   }

   @Test
    void testUpdateCategory(){
       inputStream = new ByteArrayInputStream("2\nFICTION\n".getBytes());
       System.setIn(inputStream);
       bookService = new BookService();

       bookService.addBook(1,book);
        bookService.updateBookInfos(1);

        assertEquals(Category.FICTION , book.getCategory());
}


@Test
    void testUpdateAuthor(){
        inputStream = new ByteArrayInputStream("3\nKafka\n".getBytes());
        System.setIn(inputStream);
        bookService = new BookService();
        bookService.addBook(1,book);
        bookService.updateBookInfos(1);
        assertEquals("Kafka" , book.getAuthorName());
}

}