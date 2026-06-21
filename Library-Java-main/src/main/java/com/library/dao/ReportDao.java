package com.library.dao;

import com.library.config.DatabaseConnection;
import com.library.model.ReportData;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReportDao {

    public ReportData getLoanReport() throws SQLException {
        String sql = "SELECT l.loan_code, m.member_code, m.name, b.book_code, b.title, l.loan_date, l.due_date, l.quantity, l.status "
            + "FROM loans l JOIN members m ON l.member_id = m.id JOIN books b ON l.book_id = b.id ORDER BY l.id DESC";
        ReportData data = new ReportData(new String[]{"Kode Pinjam", "Kode Anggota", "Nama Anggota", "Kode Buku", "Judul", "Tgl Pinjam", "Batas Kembali", "Qty", "Status"});
        fillReport(data, sql);
        return data;
    }

    public ReportData getReturnReport() throws SQLException {
        String sql = "SELECT r.return_code, l.loan_code, m.name, b.title, r.return_date, r.late_days, r.total_fine "
            + "FROM returns r JOIN loans l ON r.loan_id = l.id JOIN members m ON l.member_id = m.id JOIN books b ON l.book_id = b.id ORDER BY r.id DESC";
        ReportData data = new ReportData(new String[]{"Kode Kembali", "Kode Pinjam", "Anggota", "Buku", "Tgl Kembali", "Hari Telat", "Total Denda"});
        fillReport(data, sql);
        return data;
    }

    public ReportData getFineReport() throws SQLException {
        String sql = "SELECT r.return_code, m.name, b.title, r.late_days, r.fine_per_day, r.total_fine "
            + "FROM returns r JOIN loans l ON r.loan_id = l.id JOIN members m ON l.member_id = m.id JOIN books b ON l.book_id = b.id WHERE r.total_fine > 0 ORDER BY r.total_fine DESC";
        ReportData data = new ReportData(new String[]{"Kode Kembali", "Anggota", "Buku", "Hari Telat", "Tarif/Hari", "Total Denda"});
        fillReport(data, sql);
        return data;
    }

    public ReportData getMostBorrowedBooks() throws SQLException {
        String sql = "SELECT b.book_code, b.title, b.category, COUNT(l.id) AS total_peminjaman "
            + "FROM books b LEFT JOIN loans l ON b.id = l.book_id GROUP BY b.id, b.book_code, b.title, b.category ORDER BY total_peminjaman DESC, b.title ASC";
        ReportData data = new ReportData(new String[]{"Kode Buku", "Judul", "Kategori", "Total Dipinjam"});
        fillReport(data, sql);
        return data;
    }

    public ReportData getHistoryReport() throws SQLException {
        String sql = "SELECT l.loan_code, m.name, b.title, l.loan_date, l.due_date, r.return_date, r.total_fine, l.status "
            + "FROM loans l JOIN members m ON l.member_id = m.id JOIN books b ON l.book_id = b.id LEFT JOIN returns r ON l.id = r.loan_id ORDER BY l.id DESC";
        ReportData data = new ReportData(new String[]{"Kode Pinjam", "Anggota", "Buku", "Tgl Pinjam", "Batas Kembali", "Tgl Kembali", "Denda", "Status"});
        fillReport(data, sql);
        return data;
    }

    private void fillReport(ReportData reportData, String sql) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            int columns = reportData.getColumns().length;
            while (resultSet.next()) {
                Object[] row = new Object[columns];
                for (int index = 0; index < columns; index++) {
                    row[index] = resultSet.getObject(index + 1);
                }
                reportData.addRow(row);
            }
        }
    }
}