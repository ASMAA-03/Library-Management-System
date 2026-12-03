package Model;
//exception handling if user did not enter his name , last name , or enter special char instead or even numbers

import Service.BookService;
import Service.MemberService;

import java.util.Scanner;

public class Member {

    private String memberName;
    private int id;
    Scanner scan = new Scanner(System.in);
   private boolean flag =true ;
   MemberService memberService = new MemberService();

    public Member(BookService bookService){
        while(flag){
            System.out.println("\n* What kind of main.Service u Want :\n" +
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
                    bookService.borrowBook(bookName);
                    break;
                }
                case 6 : {
                  scan.nextLine();
                    System.out.println("Write the book ID");
                    int bookID = scan.nextInt();
                    bookService.returnBook(bookID);
                    break;
                }
                case 7 :{
                    new Librarian(bookService);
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

    public Member(String memberName , int id){
        this.memberName =memberName;
        this.id = id;
    }

     public String getMemberName(){
         return this.memberName;
    }
    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
