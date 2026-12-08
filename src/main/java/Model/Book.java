package Model;

public class Book {
   private String  authorName;
    private String  bookName;
    private Category category;
    private Status status;
    private int borrowedByMemberID;
    private int bookID;

    public Book(String bookName ,String authorName,Category category){
        this.bookName =bookName;
        this.authorName =authorName;
        this.category =category;
    }

    public void setCategory(Category category) {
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

    public String getAuthorName() {
        return authorName;
    }

    public Category getCategory() {
        return category;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public int getBorrowedByMemberID() {
        return borrowedByMemberID;
    }

    public void setBorrowedByMemberID(int borrowedByMemberID) {
        this.borrowedByMemberID = borrowedByMemberID;
    }

    public int getBookID() {
        return bookID;
    }

    public void setBookID(int bookID) {
        this.bookID = bookID;
    }
}
