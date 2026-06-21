package com.library.dao;

import com.library.config.DatabaseConnection;
import com.library.model.Loan;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LoanDao {

    public void createLoan(Loan loan) throws SQLException {
        String loanSql = "INSERT INTO loans (loan_code, member_id, book_id, user_id, loan_date, due_date, quantity, status) VALUES (?, ?, ?, ?, ?, ?, ?, 'DIPINJAM')";
        String stockSql = "UPDATE books SET stock = stock - ?, status = CASE WHEN stock - ? > 0 THEN 'TERSEDIA' ELSE 'HABIS' END WHERE id = ? AND stock >= ?";
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement loanStatement = connection.prepareStatement(loanSql);
                 PreparedStatement stockStatement = connection.prepareStatement(stockSql)) {
                loanStatement.setString(1, loan.getLoanCode());
                loanStatement.setInt(2, loan.getMemberId());
                loanStatement.setInt(3, loan.getBookId());
                loanStatement.setInt(4, loan.getUserId());
                loanStatement.setDate(5, Date.valueOf(loan.getLoanDate()));
                loanStatement.setDate(6, Date.valueOf(loan.getDueDate()));
                loanStatement.setInt(7, loan.getQuantity());
                loanStatement.executeUpdate();

                stockStatement.setInt(1, loan.getQuantity());
                stockStatement.setInt(2, loan.getQuantity());
                stockStatement.setInt(3, loan.getBookId());
                stockStatement.setInt(4, loan.getQuantity());
                int updated = stockStatement.executeUpdate();
                if (updated == 0) {
                    connection.rollback();
                    throw new SQLException("Stok buku tidak mencukupi.");
                }
                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    public List<Loan> getActiveLoans() throws SQLException {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT l.id, l.loan_code, l.member_id, l.book_id, l.user_id, l.loan_date, l.due_date, l.quantity, l.status, m.name AS member_name, b.title AS book_title "
            + "FROM loans l JOIN members m ON l.member_id = m.id JOIN books b ON l.book_id = b.id WHERE l.status = 'DIPINJAM' ORDER BY l.id DESC";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                loans.add(map(resultSet));
            }
        }
        return loans;
    }

    public Loan findById(int id) throws SQLException {
        String sql = "SELECT l.id, l.loan_code, l.member_id, l.book_id, l.user_id, l.loan_date, l.due_date, l.quantity, l.status, m.name AS member_name, b.title AS book_title "
            + "FROM loans l JOIN members m ON l.member_id = m.id JOIN books b ON l.book_id = b.id WHERE l.id = ?";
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

    public void markReturned(Connection connection, int loanId) throws SQLException {
        String sql = "UPDATE loans SET status = 'DIKEMBALIKAN' WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, loanId);
            statement.executeUpdate();
        }
    }

    private Loan map(ResultSet resultSet) throws SQLException {
        Loan loan = new Loan();
        loan.setId(resultSet.getInt("id"));
        loan.setLoanCode(resultSet.getString("loan_code"));
        loan.setMemberId(resultSet.getInt("member_id"));
        loan.setBookId(resultSet.getInt("book_id"));
        loan.setUserId(resultSet.getInt("user_id"));
        loan.setLoanDate(resultSet.getDate("loan_date").toLocalDate());
        loan.setDueDate(resultSet.getDate("due_date").toLocalDate());
        loan.setQuantity(resultSet.getInt("quantity"));
        loan.setStatus(resultSet.getString("status"));
        loan.setMemberName(resultSet.getString("member_name"));
        loan.setBookTitle(resultSet.getString("book_title"));
        return loan;
    }
}