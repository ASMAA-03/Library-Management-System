package Service;
import DAO.BookDAO;
import DAO.MemberDAO;
import Model.Book;
import Model.Category;
import Model.Member;
import Model.Status;

import java.sql.SQLException;
import java.util.*;

public class BookService {

  private   HashMap<Integer,Book> bookHashMap =new HashMap<>();
    Scanner scanner =new Scanner(System.in);
    private String bookName;
    private String authorName;
    private Category category;
    private int bookID=0;

    private BookDAO bookDAO = new BookDAO();

    Book book =new Book(bookName,authorName,category);
    private MemberDAO memberDAO = new MemberDAO();

    public BookService(){

    }

    public void addBook(Book book) throws SQLException {
        book.setStatus(Status.AVAILABLE);
        bookDAO.addBook(book);
        System.out.println("Added Successfully :" + book.getBookName());
    }

    public void removeBook(int id) throws SQLException {
       Book book= bookDAO.searchBookById(id);
        if(book != null){
            bookDAO.removeBook(id);
            System.out.println("Book DELETED successfully");
        }else{
            System.out.println("This ID Not Exist");
        }
    }

    public void displayAllBooks() throws SQLException {
        List<Book> bookList = bookDAO.displayAllBooks();

        for(Book book : bookList){
            System.out.println(book.getBookID() + " " +book.getBookName());
        }
    }

    public Book searchBookByID(int id) throws SQLException {
        Book bookList = bookDAO.searchBookById(id);
        if(bookList !=null){
            System.out.println("name of the BOOK is :"+book.getBookName() + " " + book.getStatus());
            return bookList;
        }else{
            System.out.println("Book does NOT exist");
            return null;
        }
    }

    public void displayBooksByCategory(Category category){
        boolean found = false;
        for (Book book : bookHashMap.values()){
            if(book.getCategory() == category){
                found = true;
                System.out.println(category+" :"+ book.getBookName() + " " + book.getCategory() + " " + book.getAuthorName() + " "+ book.getStatus());
            }
        }
        if(!found){
            System.out.println("Book Not Found");
        }

    }
    public void displayBooksByName(String bookName) throws SQLException {
        Book book = bookDAO.searchBookByName(bookName);

            if(book.getBookName().toLowerCase().equals(bookName)){
                System.out.println(bookName + " Exist ");
            }else {
            System.out.println("Book Does not Exist");
        }
    }

    public void updateBookInfos(int id) throws SQLException {
        Book bookList = bookDAO.searchBookById(id);

        if(bookList != null) {
            System.out.println("what info about book u want to update\n" +
                    "1- Name \n" +
                    "2- Category\n" +
                    "3- Author Name");
            try {
                int choice = scanner.nextInt();
                boolean condition = true;

                switch (choice) {
                    case 1: {
                        scanner.nextLine();
                         while(condition) {
                            System.out.println("Write the new Name :");
                            String nameOfBook = scanner.nextLine();
                              if(nameOfBook.matches("[a-zA-Z ]+")) {
                                  book.setBookName(nameOfBook);
                                  bookDAO.updateBookName(id,nameOfBook);
                                  System.out.println("Successfully Changed :" + book.getBookName() + " " + book.getAuthorName() + " " + book.getCategory());
                                  condition = false;
                              }else{
                                  System.out.println("Invalid input ");
                              }
                        }
                        break;
                    }
                    case 2: {
                       scanner.nextLine();
                         while (condition) {
                             System.out.println("Write the new Category :\n" +
                                     "    PROGRAMMING,\n" +
                                     "    SCIENCE,\n" +
                                     "    HISTORY,\n" +
                                     "    FICTION,\n" +
                                     "    ROMANCE,\n" +
                                     "    PSYCHOLOGY,\n" +
                                     "    PHILOSOPHY");
                             try{
                             String newCategory = scanner.nextLine().toUpperCase();

                             book.setCategory(Category.valueOf(newCategory));
                             bookDAO.updateBookCategory(id,newCategory);
                             System.out.println("Successfully Changed :" + book.getBookName() + " " + book.getAuthorName() + " " + book.getCategory());
                             condition = false ;
                         }catch (IllegalArgumentException e){
                                 System.out.println("ma katabet category name mne77");
                             }
                         }
                        break;
                    }
                    case 3: {
                        scanner.nextLine();
                       while(condition) {
                           System.out.println("Write the new Author Name :");
                           String newAuthorName = scanner.nextLine();
                           try {
                               if(newAuthorName.matches("[a-zA-Z ]+")) {
                                   bookDAO.updateBookAuthorName(id,newAuthorName);
                                   book.setAuthorName(newAuthorName);
                                   System.out.println("Successfully Changed :" + book.getBookName() + " " + book.getAuthorName() + " " + book.getCategory());
                                   condition = false;
                               }
                           } catch (InputMismatchException e) {
                               System.out.println("ma katabet esm al author menehhh");
                           }
                       }
                         break;
                    }
                }}catch (IllegalArgumentException e){
                System.out.println("Just Numbers Allowed");
            }
            }else{
                System.out.println("ID does NOT exist");
            }

    }


    public void borrowBook(String bookName, int memberID) throws SQLException {

        Member memberList = memberDAO.searchMember(memberID);

       if (memberList == null) {
            System.out.println("There is no member byeee");
            return;
        }

      Book bookByName= bookDAO.searchBookByName(bookName);
        if (bookByName == null) {
            System.out.println("Book not found");
            return;
        }
       Status s = bookByName.getStatus();
       if (s != Status.UNAVAILABLE){
           System.out.println("Book is Available take it ");

           bookDAO.borrowBookByName(bookByName.getBookID(), memberID);
           book.setStatus(Status.UNAVAILABLE);

       }else{
           System.out.println("Book is not Available ");
       }
    }


    public void returnBook(int bookID ,int memberID ) throws SQLException {

        Book book = bookDAO.searchBookById(bookID);
        Member member= memberDAO.searchMember(memberID);

        if(member == null){
            System.out.println("Member not Exist");
            return;
        }
        if(book != null){
            book.setStatus(Status.AVAILABLE);
            bookDAO.returnBook(bookID,memberID);
            System.out.println("Book Get Returned Congrats");
        }else{
            System.out.println("The Book Not Exist");
        }
    }



}
