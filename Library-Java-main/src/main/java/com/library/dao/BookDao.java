package com.library.dao;

import com.library.config.DatabaseConnection;
import com.library.model.Book;
import com.library.model.ComboItem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDao {

    public List<Book> getAll(String keyword) throws SQLException {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books WHERE title LIKE ? OR author LIKE ? OR book_code LIKE ? OR category LIKE ? ORDER BY id DESC";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            String search = '%' + keyword + '%';
            statement.setString(1, search);
            statement.setString(2, search);
            statement.setString(3, search);
            statement.setString(4, search);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    books.add(map(resultSet));
                }
            }
        }
        return books;
    }

    public void insert(Book book) throws SQLException {
        String sql = "INSERT INTO books (book_code, title, author, publisher, publish_year, category, rack_location, stock, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            fillStatement(book, statement);
            statement.executeUpdate();
        }
    }

    public void update(Book book) throws SQLException {
        String sql = "UPDATE books SET book_code = ?, title = ?, author = ?, publisher = ?, publish_year = ?, category = ?, rack_location = ?, stock = ?, status = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            fillStatement(book, statement);
            statement.setInt(10, book.getId());
            statement.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }

    public List<ComboItem> getBorrowableBooks() throws SQLException {
        List<ComboItem> items = new ArrayList<>();
        String sql = "SELECT id, title, stock FROM books WHERE stock > 0 ORDER BY title";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                items.add(new ComboItem(resultSet.getInt("id"), resultSet.getString("title") + " (stok: " + resultSet.getInt("stock") + ')'));
            }
        }
        return items;
    }

    public Book findById(int id) throws SQLException {
        String sql = "SELECT * FROM books WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return map(resultSet);
                }
                return null;
            }
        }
    }

    public void updateStock(Connection connection, int bookId, int newStock) throws SQLException {
        String sql = "UPDATE books SET stock = ?, status = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, newStock);
            statement.setString(2, newStock > 0 ? "TERSEDIA" : "HABIS");
            statement.setInt(3, bookId);
            statement.executeUpdate();
        }
    }

    private void fillStatement(Book book, PreparedStatement statement) throws SQLException {
        statement.setString(1, book.getBookCode());
        statement.setString(2, book.getTitle());
        statement.setString(3, book.getAuthor());
        statement.setString(4, book.getPublisher());
        statement.setInt(5, book.getPublishYear());
        statement.setString(6, book.getCategory());
        statement.setString(7, book.getRackLocation());
        statement.setInt(8, book.getStock());
        statement.setString(9, book.getStock() > 0 ? "TERSEDIA" : "HABIS");
    }

    private Book map(ResultSet resultSet) throws SQLException {
        Book book = new Book();
        book.setId(resultSet.getInt("id"));
        book.setBookCode(resultSet.getString("book_code"));
        book.setTitle(resultSet.getString("title"));
        book.setAuthor(resultSet.getString("author"));
        book.setPublisher(resultSet.getString("publisher"));
        book.setPublishYear(resultSet.getInt("publish_year"));
        book.setCategory(resultSet.getString("category"));
        book.setRackLocation(resultSet.getString("rack_location"));
        book.setStock(resultSet.getInt("stock"));
        book.setStatus(resultSet.getString("status"));
        return book;
    }
}