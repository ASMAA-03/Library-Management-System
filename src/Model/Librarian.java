package Model;
import Service.BookService;
import Service.MemberService;
import java.util.Scanner;

public class Librarian {

    // insert new book
    // remove book
    //update book infos
    //search book
    //search author
    //every member should take just one book


    Scanner scan = new Scanner(System.in);
    BookService bookService = new BookService();
    private int id =0;
    MemberService memberService =new MemberService();
    boolean flag =true;
    private String name;
    Member member = new Member(name, id);

      Librarian(){

          while(flag) {
              System.out.println("* What kind of Service u Want :\n" +
                      "1- register new member\n" +
                      "2- insert new book \n" +
                      "3- remove member\n" +
                      "4- delete book\n" +
                      "5- update member info\n" +
                      "6- update book info \n" +
                      "7- List All the Member\n" +
                      "8- List All the Book\n" +
                      "9- Exit");

              switch (scan.nextInt()) {

                  case 1:
                      scan.nextLine(); // consume leftover newline
                      id++;
                      System.out.println("* Enter Member Name :");
                      String name = scan.nextLine();
                      member.setMemberName(name);
                      memberService.addNewMember(id, member);

                      break;
                  case 3:

                      System.out.println("Enter the ID for the Member you want to DELETE :");
                      int deleteID = scan.nextInt();
                      memberService.removeMember(deleteID);

                      break;
                  case 7:
                      memberService.displayAllMember();
                      break;

                  case 9:
                      System.out.println("******GoodBye******");
                      flag = false;
                      break;
              }
          }
      }
}
