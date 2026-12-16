package Service;
import Model.Book;
import Model.Category;
import Model.Status;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class BookService {

  private   HashMap<Integer,Book> bookHashMap =new HashMap<>();
    Scanner scanner =new Scanner(System.in);
    private String bookName;
    private String authorName;
    private Category category;
    private int bookID=0;
    Book book =new Book(bookName,authorName,category);

    public BookService(){

    }

    public void addBook(Book book){
        bookID++;
        book.setBookID(bookID);
        book.setStatus(Status.AVAILABLE);
        bookHashMap.put(bookID,book);
        System.out.println("Added Successfully :" + bookHashMap.get(bookID).getBookName());
    }

    public void removeBook(int id){
        if(bookHashMap.containsKey(id)){
            bookHashMap.remove(id);
            System.out.println("Book DELETED successfully");
        }else{
            System.out.println("This ID Not Exist");
        }
    }

    public void displayAllBooks(){
        for(Map.Entry<Integer,Book> displaybook : bookHashMap.entrySet()){
            System.out.println(displaybook.getValue().getBookName() + " " + displaybook.getValue().getAuthorName() + " " +displaybook.getValue().getCategory());
        }
    }

    public Book searchBookByID(int id){
        if(bookHashMap.containsKey(id)){
            System.out.println("name of the BOOK is :"+bookHashMap.get(id).getBookName() + " " + bookHashMap.get(id).getStatus());
            return bookHashMap.get(id);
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
    public void displayBooksByName(String bookName){
        boolean found = false;
        for (Book book : bookHashMap.values()){
            if(book.getBookName().toLowerCase().equals(bookName)){
                found =true;
                System.out.println(bookName + " Exist ");
            }
        }
        if(!found){
            System.out.println("Book Does not Exist");
        }
    }

    public void updateBookInfos(int id){
        if(bookHashMap.containsKey(id)) {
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
                                  book = bookHashMap.get(id);
                                  book.setBookName(nameOfBook);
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

                             book = bookHashMap.get(id);
                             book.setCategory(Category.valueOf(newCategory));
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
                                   book = bookHashMap.get(id);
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
                System.out.println("Just Numbers Allowd");
            }
            }else{
                System.out.println("ID does NOT exist");
            }

    }


    public void borrowBook(String bookName, MemberService memberService, int memberID) {

        if (!memberService.memberHashMap.containsKey(memberID)) {
            System.out.println("Member Not Found");
            return;
        }
        for (Book book : bookHashMap.values()) {
            if (book.getBookName().equals(bookName)) {
                if (book.getStatus() == Status.AVAILABLE) {
                    book.setStatus(Status.UNAVAILABLE);
                    book.setBorrowedByMemberID(memberID);
                    System.out.println("Book Borrowed Successfully");
                } else {
                    System.out.println("Book is Already Borrowed");
                }
                return;
            }
        }
        System.out.println("Book Not Found");
    }


    public void returnBook(int bookID ,int memberID ,MemberService memberService) {
        if(!memberService.memberHashMap.containsKey(memberID)){
            System.out.println("Member Not Found");
            return;
        }
        if (bookHashMap.containsKey(bookID)) {
            Book book = bookHashMap.get(bookID);
            if (memberID != book.getBorrowedByMemberID()) {
                System.out.println("You are not authorized to return this book");
                return;
            }
            Status st = book.getStatus();

            if (st == Status.UNAVAILABLE) {
                book.setStatus(Status.AVAILABLE);
                book.setBorrowedByMemberID(0);
                System.out.println("Book Returned Successfully");
            } else {
                System.out.println("Book is Already Available!");
            }
        } else {
            System.out.println("Book Not Found");
        }
    }



}
