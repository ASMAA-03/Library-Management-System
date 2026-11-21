package Model;
import Service.BookService;
import Service.MemberService;
import java.util.Scanner;

public class Librarian {
    //every member should take just one book

    Scanner scan = new Scanner(System.in);
    private int memberID =0;
    private int bookID=0;
    MemberService memberService =new MemberService();
    boolean flag =true;
    private String memberName ="";
    Member member = new Member(memberName, memberID);

    private String bookName ="";
    private String authorName ="";

    Category category ;
    Book book =new Book(bookName ,authorName ,category);


      Librarian(BookService bookService){

          while(flag) {
              System.out.println("\n* What kind of Service u Want :\n" +
                      "1- register new member\n" +
                      "2- insert new book \n" +
                      "3- remove member\n" +
                      "4- delete book\n" +
                      "5- \n" +
                      "6- update book info \n" +
                      "7- List All the Member\n" +
                      "8- List All the Book\n" +
                      "10- search on Member by Enter ID\n" +
                       "11- search on book by Enter ID \n"+
                      "12- Exit\n" +
                       "13-Go To Member \n"
                      );

              switch (scan.nextInt()) {

                  case 1: {
                      scan.nextLine();
                      memberID++;
                      System.out.println("* Enter Member Name :");
                      String name = scan.nextLine();
                      member.setMemberName(name);
                      memberService.addNewMember(memberID, member);

                      break;
                  }
                  case 2: {
                      scan.nextLine();
                      System.out.println("Enter Book Name :");
                      String name = scan.nextLine();
                      book.setBookName(name);

                      System.out.println("Enter Author Name :");
                      String bookName = scan.nextLine();
                      book.setAuthorName(bookName);

                      System.out.println("Enter Category :");
                      for(Category categoryName :Category.values()){
                          System.out.println(categoryName);
                      }
                      try {
                          String category = scan.nextLine().toUpperCase();
                          book.setCategory(Category.valueOf(category));
                          bookID++;
                          bookService.addBook(bookID, book);
                      }catch (IllegalArgumentException e){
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
                  case 4:{
                      System.out.println("Enter the ID for Book u Want To Delete :");
                      int id = scan.nextInt();
                      bookService.removeBook(id);
                      break;
                   }

                  case 6:{
                      System.out.println();
                      System.out.println("Id book to update");
                      int updateId = scan.nextInt();
                      bookService.updateBookInfos(updateId);
                      break;
                  }
                  case 7:
                      memberService.displayAllMember();
                      break;

                  case 8 :
                      bookService.displayAllBooks();
                      break;
                  case 9:{
                      break;
                  }
                  case 10 :{
                      System.out.println("Enter Member ID");
                      int searchMemberID =scan.nextInt();
                       memberService.serachByID(searchMemberID);
                       break;
                  }
                  case 11:{
                      System.out.println("Enter Book ID");
                      int searchBookID = scan.nextInt();
                     bookService.searchBookByID(searchBookID);
                      break;
                  }
                  case 12:
                      System.out.println("******GoodBye******");
                      flag = false;
                      break;
                  case 13:{
                      new Member(bookService);
                      break;
                  }
              }
          }
      }
}
