package com.library.service;

import com.library.dao.LoanDao;
import com.library.model.Loan;
import com.library.util.ValidationUtil;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class LoanService {

    private final LoanDao loanDao = new LoanDao();

    public List<Loan> getActiveLoans() throws SQLException {
        return loanDao.getActiveLoans();
    }

    public Loan getLoanById(int id) throws SQLException {
        return loanDao.findById(id);
    }

    public void createLoan(Loan loan) throws SQLException {
        validate(loan);
        loan.setLoanCode(generateCode());
        loanDao.createLoan(loan);
    }

    public String buildReceipt(Loan loan) {
        return "BUKTI PEMINJAMAN\n"
            + "Kode Pinjam : " + loan.getLoanCode() + '\n'
            + "Anggota     : " + loan.getMemberName() + '\n'
            + "Buku        : " + loan.getBookTitle() + '\n'
            + "Tgl Pinjam  : " + loan.getLoanDate() + '\n'
            + "Batas Kembali: " + loan.getDueDate() + '\n'
            + "Jumlah      : " + loan.getQuantity() + '\n';
    }

    private void validate(Loan loan) {
        if (loan.getMemberId() <= 0 || loan.getBookId() <= 0 || loan.getUserId() <= 0 || loan.getQuantity() <= 0
            || loan.getLoanDate() == null || loan.getDueDate() == null) {
            throw new IllegalArgumentException("Data peminjaman belum lengkap.");
        }
        if (loan.getDueDate().isBefore(loan.getLoanDate())) {
            throw new IllegalArgumentException("Batas pengembalian tidak boleh sebelum tanggal pinjam.");
        }
    }

    private String generateCode() {
        return "PJ-" + LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE) + '-' + System.currentTimeMillis() % 100000;
    }
}