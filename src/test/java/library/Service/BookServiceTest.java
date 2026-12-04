package library.Service;

import Model.Book;
import Model.Category;
import Model.Status;
import Service.BookService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BookServiceTest {

    @Test
    void testAddBook() {
     BookService bookService = new BookService();
        String bookName = "Clean Code";
        String authorName = "Robert Martin";
        Category category = Category.PROGRAMMING;
        int bookID =1;
        Book book = new Book(bookName, authorName, category);
        bookService.addBook( bookID, book);
          assertEquals(Status.AVAILABLE,book.getStatus());
          assertEquals(book,bookService.searchBookByID(bookID));
          int invalidID=0;
          assertNull(bookService.searchBookByID(invalidID));
    }

    @Test
    void testSearchBookByID() {
       BookService bookService =new BookService();
        String bookName = "Clean Code";
        String authorName = "Robert Martin";
        Category category = Category.PROGRAMMING;
        int firstBookID = 1;
        int secBookID = 2;
       Book book = new Book(bookName,authorName,category);
       bookService.addBook(firstBookID,book);
       assertNull(bookService.searchBookByID(secBookID));
    }


}