package Model;
import Service.BookService;
import Service.MemberService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Librarian {
   BookService bookService =new BookService();
   MemberService memberService = new MemberService();


      Librarian(){
           new LibrarianMenu(bookService,memberService);

      }
}
