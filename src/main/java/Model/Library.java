package Model;

import Service.BookService;
import Service.MemberService;

import java.util.Scanner;

public class Library {

    Scanner scan = new Scanner(System.in);
    BookService bookService = new BookService();
    MemberService memberService = new MemberService();

    public Library(){

        System.out.println
                ("\t\t\t\t\t\t\t****" +
                " Welcome In Our Library System " +
                "*****\n\n " +
                "* Are u a \n" +
                " 1- librarian \n " +
                "2- member \n"
        );

        int choice = scan.nextInt();

         if(choice == 1){
             Librarian librarian = new Librarian(bookService,memberService);

         }else if(choice == 2){
             Member member =new Member(bookService,memberService);

         }else{
             System.out.println("chose number 1 OR 2");
             // exception handling if the user enter a char
             new Library();
         }
    }


}
