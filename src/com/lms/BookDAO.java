package com.lms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {
	private Connection con;
	static PreparedStatement ps;
	public BookDAO() throws ClassNotFoundException, SQLException {
		con = ProvideConnection.giveConnection();
	}
	
	public void addBook(Book book) throws SQLException {
        String sql = "INSERT INTO books (title, author, publisher, quantity) VALUES (?, ?, ?, ?)";
        ps = con.prepareStatement(sql);
        ps.setString(1, book.getTitle());
        ps.setString(2, book.getAuthor());
        ps.setString(3, book.getPublisher());
        ps.setInt(4, book.getQuantity());
        ps.executeUpdate();
        System.out.println("Book added successfully!");
    }
	
	 public List<Book> getAllBooks() throws SQLException {
	        List<Book> books = new ArrayList<>();
	        String sql = "SELECT * FROM books";
	        ps = con.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            books.add(new Book(
	                rs.getInt("id"),
	                rs.getString("title"),
	                rs.getString("author"),
	                rs.getString("publisher"),
	                rs.getInt("quantity")
	            ));
	        }
	        return books;
	    }
	 
	 public Book getBookById(int id) throws SQLException {
	        String sql = "SELECT * FROM books WHERE id=?";
	        ps = con.prepareStatement(sql);
	        ps.setInt(1, id);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            return new Book(
	                rs.getInt("id"),
	                rs.getString("title"),
	                rs.getString("author"),
	                rs.getString("publisher"),
	                rs.getInt("quantity")
	            );
	        }
	        return null;
	  }
	 
	 public List<Book> getBooksByAuthor(String author) throws SQLException {
	        List<Book> books = new ArrayList<>();
	        String sql = "SELECT * FROM books WHERE author=?";
	        ps = con.prepareStatement(sql);
	        ps.setString(1, author);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            books.add(new Book(
	                rs.getInt("id"),
	                rs.getString("title"),
	                rs.getString("author"),
	                rs.getString("publisher"),
	                rs.getInt("quantity")
	            ));
	        }
	        return books;
	  }
	 
	 public void updateBook(Book book) throws SQLException {
	        String sql = "UPDATE books SET title=?, author=?, publisher=?, quantity=? WHERE id=?";
	         ps = con.prepareStatement(sql);
	        ps.setString(1, book.getTitle());
	        ps.setString(2, book.getAuthor());
	        ps.setString(3, book.getPublisher());
	        ps.setInt(4, book.getQuantity());
	        ps.setInt(5, book.getId());
	        ps.executeUpdate();
	        System.out.println("Book updated successfully!");
	    }

	    public void deleteBook(int id) throws SQLException {
	        String sql = "DELETE FROM books WHERE id=?";
	         ps = con.prepareStatement(sql);
	        ps.setInt(1, id);
	        ps.executeUpdate();
	        System.out.println("Book deleted successfully!");
	    }

	    public boolean checkAvailability(int id) throws SQLException {
	        String sql = "SELECT quantity FROM books WHERE id=?";
	         ps = con.prepareStatement(sql);
	        ps.setInt(1, id);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            return rs.getInt("quantity") > 0;
	        }
	        return false;
	    }
}
