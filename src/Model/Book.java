package Model;

public class Book {
    String  authorName;
    String  bookName;
    //if it is taken or not
    boolean isAvailable;
    int price;
    int numberPages;
    int id;
    String category;

    // make a method to generate the price by * it to pages or do something

    public Book(String bookName ,String authorName,String category){
        this.bookName =bookName;
        this.authorName =authorName;
        this.category =category;
    }


    public String getAuthorName() {
        return authorName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getCategory() {
        return category;
    }
}
