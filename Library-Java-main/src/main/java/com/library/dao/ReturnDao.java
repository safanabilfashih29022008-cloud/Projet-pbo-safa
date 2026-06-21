package com.library.dao;

import com.library.config.DatabaseConfig;
import com.library.config.DatabaseConnection;
import com.library.model.Loan;
import com.library.model.ReturnTransaction;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class ReturnDao {

    private final LoanDao loanDao = new LoanDao();

    public ReturnTransaction preview(Loan loan, LocalDate returnDate) {
        long days = Math.max(0, ChronoUnit.DAYS.between(loan.getDueDate(), returnDate));
        ReturnTransaction transaction = new ReturnTransaction();
        transaction.setLoanId(loan.getId());
        transaction.setLoanCode(loan.getLoanCode());
        transaction.setMemberName(loan.getMemberName());
        transaction.setBookTitle(loan.getBookTitle());
        transaction.setReturnDate(returnDate);
        transaction.setLateDays((int) days);
        transaction.setFinePerDay(DatabaseConfig.DEFAULT_FINE_PER_DAY);
        transaction.setTotalFine(days * DatabaseConfig.DEFAULT_FINE_PER_DAY);
        return transaction;
    }

    public void createReturn(ReturnTransaction transaction, Loan loan) throws SQLException {
        String returnSql = "INSERT INTO returns (return_code, loan_id, return_date, late_days, fine_per_day, total_fine, notes) VALUES (?, ?, ?, ?, ?, ?, ?)";
        String stockSql = "UPDATE books SET stock = stock + ?, status = 'TERSEDIA' WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement returnStatement = connection.prepareStatement(returnSql);
                 PreparedStatement stockStatement = connection.prepareStatement(stockSql)) {
                returnStatement.setString(1, transaction.getReturnCode());
                returnStatement.setInt(2, transaction.getLoanId());
                returnStatement.setDate(3, Date.valueOf(transaction.getReturnDate()));
                returnStatement.setInt(4, transaction.getLateDays());
                returnStatement.setDouble(5, transaction.getFinePerDay());
                returnStatement.setDouble(6, transaction.getTotalFine());
                returnStatement.setString(7, transaction.getNotes());
                returnStatement.executeUpdate();

                loanDao.markReturned(connection, loan.getId());

                stockStatement.setInt(1, loan.getQuantity());
                stockStatement.setInt(2, loan.getBookId());
                stockStatement.executeUpdate();

                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    public List<ReturnTransaction> getAll() throws SQLException {
        List<ReturnTransaction> transactions = new ArrayList<>();
        String sql = "SELECT r.id, r.return_code, r.loan_id, r.return_date, r.late_days, r.fine_per_day, r.total_fine, r.notes, "
            + "l.loan_code, m.name AS member_name, b.title AS book_title "
            + "FROM returns r JOIN loans l ON r.loan_id = l.id JOIN members m ON l.member_id = m.id JOIN books b ON l.book_id = b.id ORDER BY r.id DESC";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                ReturnTransaction transaction = new ReturnTransaction();
                transaction.setId(resultSet.getInt("id"));
                transaction.setReturnCode(resultSet.getString("return_code"));
                transaction.setLoanId(resultSet.getInt("loan_id"));
                transaction.setLoanCode(resultSet.getString("loan_code"));
                transaction.setMemberName(resultSet.getString("member_name"));
                transaction.setBookTitle(resultSet.getString("book_title"));
                transaction.setReturnDate(resultSet.getDate("return_date").toLocalDate());
                transaction.setLateDays(resultSet.getInt("late_days"));
                transaction.setFinePerDay(resultSet.getDouble("fine_per_day"));
                transaction.setTotalFine(resultSet.getDouble("total_fine"));
                transaction.setNotes(resultSet.getString("notes"));
                transactions.add(transaction);
            }
        }
        return transactions;
    }
}