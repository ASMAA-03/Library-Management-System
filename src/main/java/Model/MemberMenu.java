package Model;

import Service.BookService;
import Service.MemberService;

import java.sql.SQLException;
import java.util.Scanner;

public class MemberMenu {

    private boolean flag =true;
    Scanner scan = new Scanner(System.in);

    public MemberMenu(BookService bookService,MemberService memberService) throws SQLException {
         while(flag){
             System.out.println("\n* What kind of Service u Want :\n" +
                            "1- search for books by ID: \n" +
                            "2- search for books by Category  : \n" +
                            "3- search for books by NAME : \n" +
                            "4- see the ALL books : \n" +
                            "5- borrow a book : \n" +
                            "6- return a book : \n" +
                            "7- Go To Librarian  : \n" +
                            "8- Exit "
                    );

             switch (scan.nextInt()){
                 case 1 :
                   {
                       scan.nextLine();
                       System.out.println("Write the ID of Book :");
                       int bookID = scan.nextInt();
                       bookService.searchBookByID(bookID);
                       break;
                   }
                   case 2 :{
                       scan.nextLine();
                       System.out.println("Write the Category of Book that u looking for :");
                       String category = scan.nextLine();
                       try{
                           Category c =Category.valueOf(category.toUpperCase());
                           bookService.displayBooksByCategory(c);
                       }catch (IllegalArgumentException e){
                           System.out.println("Does Not Exist");
                       }
                       break;
                   }
                   case 3:{
                       scan.nextLine();
                       System.out.println("Write the book name :");
                       String bookName =scan.nextLine().toLowerCase();
                       bookService.displayBooksByName(bookName);
                       break;
                   }
                   case 4 :{
                       bookService.displayAllBooks();
                       break;
                   }
                   case 5 :{
                       scan.nextLine();
                       System.out.println("Write the book name u want to borrow :");
                       String bookName = scan.nextLine();
                       System.out.println("Write the Member ID :");
                       int memberID = scan.nextInt();
                       bookService.borrowBook(bookName ,memberID);
                       break;
                   }
                   case 6 : {
                       scan.nextLine();
                       System.out.println("Write the book ID");
                       int bookID = scan.nextInt();
                       System.out.println("Write the member ID");
                       int memberID = scan.nextInt();
                       bookService.returnBook(bookID,memberID);
                       break;
                   }
                   case 7 :{
                       new LibrarianMenu(bookService,memberService);
                       break;
                   }
                   case 8: {
                       scan.nextLine();
                       System.out.println("******GoodBye******");
                       flag = false;
                       break;
                   }
             }
         }
    }
}