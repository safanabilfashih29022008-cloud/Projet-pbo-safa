package com.library.service;

import com.library.dao.ReportDao;
import com.library.model.ReportData;
import java.sql.SQLException;

public class ReportService {

    private final ReportDao reportDao = new ReportDao();

    public ReportData loadReport(String type) throws SQLException {
        return switch (type) {
            case "Laporan Peminjaman" -> reportDao.getLoanReport();
            case "Laporan Pengembalian" -> reportDao.getReturnReport();
            case "Laporan Denda" -> reportDao.getFineReport();
            case "Buku Paling Sering Dipinjam" -> reportDao.getMostBorrowedBooks();
            case "Riwayat Transaksi" -> reportDao.getHistoryReport();
            default -> throw new IllegalArgumentException("Jenis laporan tidak dikenali.");
        };
    }
}