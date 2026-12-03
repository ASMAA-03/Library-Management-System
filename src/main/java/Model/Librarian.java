package Model;
import Service.BookService;
import Service.MemberService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Librarian {
    //every member should take just one book

    Scanner scan = new Scanner(System.in);
    private int memberID =0;
    private int bookID=0;
    MemberService memberService =new MemberService();
    boolean flag =true;
    private String memberName ="";

    private String bookName ="";
    private String authorName ="";

    Category category ;


      Librarian(BookService bookService){

          while(flag) {
              System.out.println("\n* What kind of main.Service u Want :\n" +
                      "1- register new member\n" +
                      "2- insert new book \n" +
                      "3- remove member\n" +
                      "4- delete book\n" +
                      "5- Go To Member \n" +
                      "6- update book info \n" +
                      "7- List All the Member\n" +
                      "8- List All the Book\n" +
                      "10- search on Member by Enter ID\n" +
                       "11- search on book by Enter ID \n"+
                      "12- Exit\n"
                      );
              try{
              int choice = scan.nextInt();

               switch (choice) {

                   case 1: {
                       scan.nextLine();
                       memberID++;
                       System.out.println("* Enter Member Name :");
                       try {
                           String name = scan.nextLine();
                           if (name.matches("[a-zA-Z ]+")) {
                               Member member = new Member(memberName, memberID);
                               member.setMemberName(name);
                               memberService.addNewMember(memberID, member);

                           } else {
                               System.out.println("Invalid input");
                           }
                       } catch (InputMismatchException e) {
                           System.out.println("Invalid input special character Not Allowed");

                       }


                       break;
                   }
                   case 2: {
                       scan.nextLine();
                       System.out.println("Enter Book Name :");
                       String name = scan.nextLine();
                       Book book =new Book(bookName ,authorName ,category);
                       book.setBookName(name);

                       System.out.println("Enter Author Name :");
                       String bookName = scan.nextLine();
                       book.setAuthorName(bookName);

                       System.out.println("Enter Category :");
                       for (Category categoryName : Category.values()) {
                           System.out.println(categoryName);
                       }
                       try {
                           String category = scan.nextLine().toUpperCase();
                           book.setCategory(Category.valueOf(category));
                           bookID++;
                           bookService.addBook(bookID, book);
                       } catch (IllegalArgumentException e) {
                           System.out.println("OKTOB MNE7777");
                       }
                       break;
                   }
                   case 3: {
                       System.out.println("Enter the ID for the Member you want to DELETE :");
                       int deleteID = scan.nextInt();
                       memberService.removeMember(deleteID);
                       break;
                   }
                   case 4: {
                       System.out.println("Enter the ID for Book u Want To Delete :");
                       int id = scan.nextInt();
                       bookService.removeBook(id);
                       break;
                   }

                   case 6: {
                       System.out.println();
                       System.out.println("Id book to update");
                       int updateId = scan.nextInt();
                       bookService.updateBookInfos(updateId);
                       break;
                   }
                   case 7:
                       memberService.displayAllMember();
                       break;

                   case 8:
                       bookService.displayAllBooks();
                       break;
                   case 9: {
                       break;
                   }
                   case 10: {
                       System.out.println("Enter Member ID");
                       int searchMemberID = scan.nextInt();
                       memberService.searchByID(searchMemberID);
                       break;
                   }
                   case 11: {
                       System.out.println("Enter Book ID");
                       int searchBookID = scan.nextInt();
                       bookService.searchBookByID(searchBookID);
                       break;
                   }
                   case 12:
                       scan.nextLine();
                       System.out.println("******GoodBye******");
                       flag = false;
                       break;
                   case 5: {
                       new Member(bookService);
                       break;
                   }
               }
               }catch(InputMismatchException e){
                   System.out.println("Invalid Input just Numbers Allowed");
                   scan.nextLine();
               }

          }
      }
}
