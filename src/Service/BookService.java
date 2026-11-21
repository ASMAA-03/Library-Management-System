package Service;
import Model.Book;
import Model.Category;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//every member should take just one book

public class BookService {

    HashMap<Integer,Book> bookHashMap =new HashMap<>();
    Scanner scanner =new Scanner(System.in);
    private String bookName;
    private String authorName;
    private Category category;

    Book book =new Book(bookName,authorName,category);

    public BookService(){

    }

    public void addBook(int id ,Book book){
        bookHashMap.put(id,book);
        System.out.println("Added Successfully :" + bookHashMap.get(id).getBookName());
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
            System.out.println(displaybook.getValue().getBookName());
        }
    }

    public void searchBookByID(int id){
        if(bookHashMap.containsKey(id)){
            System.out.println("name of the BOOK is :"+bookHashMap.get(id).getBookName());
        }else{
            System.out.println("Book does NOT exist");
        }
    }

    public void displayBooksByCategory(Category category){
        for (Book book : bookHashMap.values()){
            if(book.getCategory() == category){
                System.out.println(category+" :"+ book.getBookName());
            }else{
                System.out.println(" does NOT exist");
            }
        }

    }

    public void updateBookInfos(int id){
        if(bookHashMap.containsKey(id)){
        System.out.println("what info about book u want to update\n" +
                "1- Name \n" +
                "2- Category\n" +
                "3- Author Name");

        switch (scanner.nextInt()) {
            case 1: {
                scanner.nextLine();
                System.out.println("Write the new Name :");
                String nameOfBook = scanner.nextLine();

                book = bookHashMap.get(id);
                book.setBookName(nameOfBook);

                break;
            }
            case 2: {
                System.out.println("Write the new Category :");
                String newCategory = scanner.nextLine();
                book = bookHashMap.get(id);
                book.setCategory(Category.valueOf(newCategory));
                break;
            }
            case 3: {
                System.out.println("Write the new Author Name :");
                String newAuthorName = scanner.nextLine();
                book = bookHashMap.get(id);
                book.setAuthorName(newAuthorName);
                break;
            }
        }
        }else {
            System.out.println("ID does NOT exist");
        }
    }



}
