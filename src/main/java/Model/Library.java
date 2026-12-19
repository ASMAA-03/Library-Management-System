package Model;

import Service.BookService;
import Service.MemberService;

import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Library {

    Scanner scan = new Scanner(System.in);
    BookService bookService = new BookService();
    MemberService memberService = new MemberService();
    boolean flag=true;


    public Library(){
     while(flag){
        System.out.println
                ("\t\t\t\t\t\t\t****" +
                " Welcome In Our Library System " +
                "*****\n\n " +
                "* Are u a \n" +
                " 1- librarian \n " +
                "2- member \n"
        );
        try {
            int choice = scan.nextInt();

            if (choice == 1) {
                LibrarianMenu librarianMenu = new LibrarianMenu(bookService, memberService);

            } else if (choice == 2) {
                MemberMenu memberMenu = new MemberMenu(bookService, memberService);

            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input chose number 1 OR 2");
            scan.nextLine();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
     }}


}
