package library.Service;

import Model.Book;
import Model.Category;
import Model.Status;
import Service.BookService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
    }
}