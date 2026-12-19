package DAO;

import Model.Book;
import Model.Category;

import Model.Status;
import database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {


    public void addBook(Book book) throws SQLException {
        String sql = "Insert into book (Book_Name,Author_Name,Category,Status,Borrowed_By_Member) values (?,?,?,?,?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, book.getBookName());
            preparedStatement.setString(2, book.getAuthorName());
            preparedStatement.setString(3, book.getCategory().name());
            preparedStatement.setString(4, book.getStatus().name());
            // preparedStatement.setInt(5,book.getBorrowedByMemberID());
            preparedStatement.setNull(5, java.sql.Types.INTEGER);
            preparedStatement.executeUpdate();
        }
    }

    public void removeBook(int id) throws SQLException {
        String sql = "Delete from book where id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        }
    }

    public List<Book> displayAllBooks() throws SQLException {
        String sql = "Select * from book";
        List<Book> books = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                Book book = new Book(rs.getString("Book_Name"), rs.getString("Author_Name"), Category.valueOf(rs.getString("Category").toUpperCase()));
                book.setBookID(rs.getInt("ID"));
                books.add(book);
            }
        }
        return books;
    }

    public Book searchBookById(int id) throws SQLException {
        String sql = "select * from book where id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Book book = new Book(
                        rs.getString("Book_Name"),
                        rs.getString("Author_Name"),
                        Category.valueOf(rs.getString("Category").toUpperCase())
                );

                book.setBookID(rs.getInt("ID"));
                return book;
            }
        }
        return null;
    }


    //search book by name

    public Book displayBookByName(String name) throws SQLException {

        String sql = "select * from book where Book_Name = ?";

        try(Connection connection = DatabaseConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)){
ps.setString(1,name);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                Book book = new Book(
                        rs.getString("Book_Name"),
                        rs.getString("Author_Name"),
                        Category.valueOf(rs.getString("Category").toUpperCase())
                );
                book.setBookID(rs.getInt("ID"));
                return book;
            }
        }
        return null;
    }

    //search book by category

public List<Book> searchBookByCategory(Category category) throws SQLException{
        String sql = "select * from book where Category=?";
         List<Book> bookList = new ArrayList<>();

    try(Connection connection = DatabaseConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement(sql)){

        ps.setString(1, category.name());
        ResultSet rs = ps.executeQuery();

        while (rs.next()){
            Book book = new Book(
                    rs.getString("Book_Name"),
                    rs.getString("Author_Name"),
                    Category.valueOf(rs.getString("Category").toUpperCase()));

            bookList.add(book);
            return bookList;
        }
    }
    return null;

}


public void borrowBookByName(int bookID ,int memberID) throws SQLException {
    String sql = "UPDATE book SET Status = ?, Borrowed_By_Member = ? WHERE ID = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement ps = connection.prepareStatement(sql)) {

        ps.setString(1, Status.UNAVAILABLE.name());
        ps.setInt(2, memberID);
        ps.setInt(3, bookID);

        int rows = ps.executeUpdate();
        System.out.println("Rows affected: " + rows);
        System.out.println("Book ID: " + bookID);
        System.out.println("Member ID: " + memberID);
    }
}



    public void updateBookName(int id,String newName) throws SQLException {
        String sql = "Update book set Book_Name = ? where ID =?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1,newName);
            ps.setInt(2,id);
            ps.executeUpdate();
            }
        }



        public void updateBookAuthorName(int id,String NewAuthorName) throws SQLException {
            String sql = "Update book set Author_Name = ? where id =?";
            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement ps = connection.prepareStatement(sql)) {
                    ps.setString(1,NewAuthorName);
                    ps.setInt(2,id);
               ps.executeUpdate();
            }
            }



            public void updateBookCategory(int id,String newCategory) throws SQLException {
                String sql = "Update book set Category = ? where id =?";

                try (Connection connection = DatabaseConnection.getConnection();
                     PreparedStatement ps = connection.prepareStatement(sql)) {
                       ps.setInt(2,id);
                       ps.setString(1,newCategory);
                       ps.executeUpdate();
                }

    }

         public void returnBook(int bookId, int memberId) throws SQLException {
        String sql ="Update book set Status = ? ,Borrowed_By_Member= ? where  ID =?";
             try (Connection connection = DatabaseConnection.getConnection();
                  PreparedStatement ps = connection.prepareStatement(sql)) {
                 ps.setString(1,Status.AVAILABLE.name());
                 ps.setInt(2,memberId);
                 ps.setInt(3,bookId);
                 ps.executeUpdate();
             }
         }
}