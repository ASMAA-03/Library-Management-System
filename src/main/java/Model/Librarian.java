package Model;
import Service.BookService;
import Service.MemberService;

public class Librarian {

      Librarian(BookService bookService,MemberService memberService){
           new LibrarianMenu(bookService,memberService);
      }
}
