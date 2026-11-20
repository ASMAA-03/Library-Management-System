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
        //add logic for books that is not exist same with member
        bookHashMap.remove(id);
    }
    public void displayAllBooks(){
        for(Map.Entry<Integer,Book> displaybook : bookHashMap.entrySet()){
            System.out.println(displaybook.getValue().getBookName());
        }
    }




}
