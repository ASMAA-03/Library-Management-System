package library.Service;
import Model.Book;
import Model.Category;
import Model.Member;
import Model.Status;
import Service.BookService;
import Service.MemberService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.sql.SQLException;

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
    MemberService memberService;
    int memberID ;
    Member member;

    @BeforeEach
    void setUp() {

        bookName = "Clean Code ";
        authorName = "Robert Martin";
        category = Category.PROGRAMMING;

        book = new Book(bookName, authorName, category);
        printStream =System.out;
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        stream = System.in;
        bookService = new BookService();
        memberService = new MemberService();
        memberID =1;
        member = new Member();
    }

    @AfterEach
    void restoreOutput() {
        System.setOut(printStream);
        System.setIn(stream);
    }



    @Test
    void testAddBook() throws SQLException {
        bookService.addBook(book);
        assertEquals(Status.AVAILABLE, book.getStatus());
        assertNotNull(bookService.searchBookByID(1));
    }

    @Test
    void testSearchBookByID() throws SQLException {
        int firstBookID = 1;
        int secBookID = 2;
        bookService.addBook(book);
        assertEquals(book, bookService.searchBookByID(firstBookID));
        assertNull(bookService.searchBookByID(secBookID));
    }

    @Test
    void testRemoveBook() throws SQLException {
        bookService.addBook(book);
        bookService.removeBook(1);
        assertNull(bookService.searchBookByID(1));
        int nonExistingID =2;
        bookService.removeBook(nonExistingID);
        assertNull(bookService.searchBookByID(2));
    }


    @Test
    void testBorrowBook() throws SQLException {
        bookService.addBook(book);
        memberService.addNewMember(member);
       bookService.borrowBook(bookName ,memberID);
        assertEquals(Status.UNAVAILABLE, book.getStatus());
    }

    @Test
    void testBorrowNonExistingBook() throws SQLException {
        memberService.addNewMember(member);
          bookService.borrowBook("White nights",memberID);
            String result = outputStream.toString();
            assertTrue(result.contains("Book Not Found"));
    }

    @Test
    void testReturningBook() throws SQLException {
      bookService.addBook(book);
      memberService.addNewMember(member);
      bookService.borrowBook(bookName,memberID);
      bookService.returnBook(1,memberID);
      assertEquals(Status.AVAILABLE,book.getStatus());
    }

   @Test
    void testDisplayAllBooks() throws SQLException {
            bookService.addBook(book);
            bookService.displayAllBooks();
            String result = outputStream.toString();
            assertTrue(result.contains("Clean Code"));
   }

   @Test
    void testDisplayBooksByName() throws SQLException {
            bookService.addBook(book);
            bookService.displayBooksByName(bookName);
            String result = outputStream.toString();
            assertTrue(result.contains("Clean Code"));
   }

   @Test
    void testDisplayBookByCategory() throws SQLException {
            bookService.addBook(book);
            bookService.displayBooksByCategory(category);
            String result = outputStream.toString();
            assertTrue(result.contains("PROGRAMMING"));
   }

   @Test
    void testUpdate() throws SQLException {
       inputStream = new ByteArrayInputStream("1\nClean code updated\n".getBytes());
       System.setIn(inputStream);
       bookService = new BookService();
       bookService.addBook(book);
        bookService.updateBookInfos(1);
        assertEquals("Clean code updated",book.getBookName());
   }

   @Test
    void testUpdateCategory() throws SQLException {
       inputStream = new ByteArrayInputStream("2\nFICTION\n".getBytes());
       System.setIn(inputStream);
       bookService = new BookService();

       bookService.addBook(book);
        bookService.updateBookInfos(1);

        assertEquals(Category.FICTION , book.getCategory());
}


@Test
    void testUpdateAuthor() throws SQLException {
        inputStream = new ByteArrayInputStream("3\nKafka\n".getBytes());
        System.setIn(inputStream);
        bookService = new BookService();
        bookService.addBook(book);
        bookService.updateBookInfos(1);
        assertEquals("Kafka" , book.getAuthorName());
}

}