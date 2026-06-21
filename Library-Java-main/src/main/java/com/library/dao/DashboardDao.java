package com.library.dao;

import com.library.config.DatabaseConnection;
import com.library.model.DashboardStats;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardDao {

    public DashboardStats getStats() throws SQLException {
        DashboardStats stats = new DashboardStats();
        try (Connection connection = DatabaseConnection.getConnection()) {
            stats.setTotalBooks(count(connection, "SELECT COUNT(*) FROM books"));
            stats.setTotalMembers(count(connection, "SELECT COUNT(*) FROM members"));
            stats.setBorrowedBooks(count(connection, "SELECT COUNT(*) FROM loans WHERE status = 'DIPINJAM'"));
            stats.setAvailableBooks(count(connection, "SELECT COALESCE(SUM(stock), 0) FROM books"));
        }
        return stats;
    }

    private int count(Connection connection, String sql) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            return resultSet.next() ? resultSet.getInt(1) : 0;
        }
    }
}