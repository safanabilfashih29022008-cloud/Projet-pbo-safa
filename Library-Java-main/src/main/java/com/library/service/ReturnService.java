package com.library.service;

import com.library.dao.LoanDao;
import com.library.dao.ReturnDao;
import com.library.model.Loan;
import com.library.model.ReturnTransaction;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReturnService {

    private final ReturnDao returnDao = new ReturnDao();
    private final LoanDao loanDao = new LoanDao();

    public ReturnTransaction preview(int loanId, LocalDate returnDate) throws SQLException {
        Loan loan = loanDao.findById(loanId);
        if (loan == null) {
            throw new IllegalArgumentException("Transaksi pinjam tidak ditemukan.");
        }
        return returnDao.preview(loan, returnDate);
    }

    public void createReturn(ReturnTransaction transaction) throws SQLException {
        Loan loan = loanDao.findById(transaction.getLoanId());
        if (loan == null) {
            throw new IllegalArgumentException("Data pinjaman tidak valid.");
        }
        transaction.setReturnCode(generateCode());
        transaction.setLoanCode(loan.getLoanCode());
        transaction.setMemberName(loan.getMemberName());
        transaction.setBookTitle(loan.getBookTitle());
        returnDao.createReturn(transaction, loan);
    }

    public List<ReturnTransaction> getReturns() throws SQLException {
        return returnDao.getAll();
    }

    public String buildReceipt(ReturnTransaction transaction) {
        return "BUKTI PENGEMBALIAN\n"
            + "Kode Kembali : " + transaction.getReturnCode() + '\n'
            + "Kode Pinjam  : " + transaction.getLoanCode() + '\n'
            + "Anggota      : " + transaction.getMemberName() + '\n'
            + "Buku         : " + transaction.getBookTitle() + '\n'
            + "Tgl Kembali  : " + transaction.getReturnDate() + '\n'
            + "Hari Telat   : " + transaction.getLateDays() + '\n'
            + "Total Denda  : Rp " + String.format("%,.0f", transaction.getTotalFine()) + '\n';
    }

    private String generateCode() {
        return "KB-" + LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE) + '-' + System.currentTimeMillis() % 100000;
    }
}