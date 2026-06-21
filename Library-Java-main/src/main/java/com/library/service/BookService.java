package com.library.service;

import com.library.dao.BookDao;
import com.library.model.Book;
import com.library.model.ComboItem;
import com.library.util.ValidationUtil;
import java.sql.SQLException;
import java.util.List;

public class BookService {

    private final BookDao bookDao = new BookDao();

    public List<Book> getBooks(String keyword) throws SQLException {
        return bookDao.getAll(keyword == null ? "" : keyword.trim());
    }

    public List<ComboItem> getBorrowableBooks() throws SQLException {
        return bookDao.getBorrowableBooks();
    }

    public Book getBookById(int id) throws SQLException {
        return bookDao.findById(id);
    }

    public void save(Book book) throws SQLException {
        validate(book);
        if (book.getId() == 0) {
            bookDao.insert(book);
        } else {
            bookDao.update(book);
        }
    }

    public void delete(int id) throws SQLException {
        bookDao.delete(id);
    }

    private void validate(Book book) {
        if (ValidationUtil.isBlank(book.getBookCode()) || ValidationUtil.isBlank(book.getTitle())
            || ValidationUtil.isBlank(book.getAuthor()) || ValidationUtil.isBlank(book.getPublisher())
            || ValidationUtil.isBlank(book.getCategory()) || ValidationUtil.isBlank(book.getRackLocation())) {
            throw new IllegalArgumentException("Semua data buku wajib diisi.");
        }
        if (book.getPublishYear() <= 0 || book.getStock() < 0) {
            throw new IllegalArgumentException("Tahun terbit dan stok harus valid.");
        }
    }
}