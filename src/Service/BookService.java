package Service;

import Model.Book;

import java.util.HashMap;
import java.util.Map;
// insert new book
// remove book
//update book infos
//search book
//search author
//search by id
//every member should take just one book

public class BookService {

    HashMap<Integer,Book> bookHashMap =new HashMap<>();

    public BookService(){

    }
    public void addBook(int id ,Book book){
        bookHashMap.put(id,book);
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



}
