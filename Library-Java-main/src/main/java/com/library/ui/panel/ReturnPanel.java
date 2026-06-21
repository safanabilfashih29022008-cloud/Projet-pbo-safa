package com.library.ui.panel;

import com.library.model.ComboItem;
import com.library.model.Loan;
import com.library.model.ReturnTransaction;
import com.library.service.LoanService;
import com.library.service.ReturnService;
import com.library.util.DateUtil;
import com.library.util.DialogUtil;
import com.library.util.PrintUtil;
import com.library.util.TableUtil;
import com.library.util.UITheme;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class ReturnPanel extends JPanel {

    private final ReturnService returnService = new ReturnService();
    private final LoanService loanService = new LoanService();
    private final JComboBox<ComboItem> loanBox = new JComboBox<>();
    private final JTextField returnDateField = new JTextField(DateUtil.format(LocalDate.now()));
    private final JTextField lateDaysField = new JTextField();
    private final JTextField fineField = new JTextField();
    private final JTextField notesField = new JTextField();
    private final DefaultTableModel tableModel = TableUtil.createModel("ID", "Kode Kembali", "Kode Pinjam", "Anggota", "Buku", "Tgl Kembali", "Hari Telat", "Denda");
    private final JTable table = new JTable(tableModel);
    private ReturnTransaction lastTransaction;

    public ReturnPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        add(buildHeader(), BorderLayout.NORTH);
        add(buildContent(), BorderLayout.CENTER);
        lateDaysField.setEditable(false);
        fineField.setEditable(false);
        loadActiveLoans();
        loadReturns();
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        JLabel title = new JLabel("Transaksi Pengembalian");
        title.setFont(UITheme.FONT_TITLE);
        JLabel subtitle = new JLabel("Hitung keterlambatan dan denda otomatis saat buku dikembalikan.");
        subtitle.setForeground(UITheme.MUTED);
        panel.add(title, BorderLayout.NORTH);
        panel.add(subtitle, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildContent() {
        JPanel content = new JPanel(new BorderLayout(20, 0));
        content.setOpaque(false);
        content.add(buildFormPanel(), BorderLayout.WEST);
        content.add(buildTablePanel(), BorderLayout.CENTER);
        return content;
    }

    private JPanel buildFormPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setPreferredSize(new Dimension(390, 620));
        panel.setBackground(UITheme.SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226, 232, 240)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JPanel form = new JPanel(new GridLayout(0, 1, 0, 10));
        form.setOpaque(false);
        form.add(labeledField("Pilih Transaksi Pinjam", loanBox));
        form.add(labeledField("Tanggal Pengembalian (yyyy-MM-dd)", returnDateField));
        form.add(labeledField("Hari Terlambat", lateDaysField));
        form.add(labeledField("Total Denda", fineField));
        form.add(labeledField("Catatan", notesField));

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actionPanel.setOpaque(false);
        JButton previewButton = new JButton("Preview Denda");
        previewButton.addActionListener(event -> previewReturn());
        JButton saveButton = new JButton("Proses Pengembalian");
        saveButton.setBackground(UITheme.ACCENT);
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(event -> saveReturn());
        JButton printButton = new JButton("Cetak Bukti");
        printButton.addActionListener(event -> printReceipt());
        JButton refreshButton = new JButton("Refresh Data");
        refreshButton.addActionListener(event -> {
            loadActiveLoans();
            loadReturns();
        });
        actionPanel.add(previewButton);
        actionPanel.add(saveButton);
        actionPanel.add(printButton);
        actionPanel.add(refreshButton);

        panel.add(form, BorderLayout.CENTER);
        panel.add(actionPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buildTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UITheme.SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226, 232, 240)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        TableUtil.style(table);
        panel.add(new JLabel("Riwayat Pengembalian"), BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel labeledField(String label, java.awt.Component field) {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setOpaque(false);
        panel.add(new JLabel(label), BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }

    private void loadActiveLoans() {
        try {
            loanBox.removeAllItems();
            for (Loan loan : loanService.getActiveLoans()) {
                loanBox.addItem(new ComboItem(loan.getId(), loan.getLoanCode() + " - " + loan.getMemberName() + " - " + loan.getBookTitle()));
            }
        } catch (SQLException exception) {
            DialogUtil.error(this, "Gagal memuat transaksi pinjam: " + exception.getMessage());
        }
    }

    private void previewReturn() {
        try {
            ComboItem selectedLoan = (ComboItem) loanBox.getSelectedItem();
            if (selectedLoan == null) {
                throw new IllegalArgumentException("Pilih transaksi pinjam terlebih dahulu.");
            }
            ReturnTransaction preview = returnService.preview(selectedLoan.getId(), DateUtil.parse(returnDateField.getText()));
            lateDaysField.setText(String.valueOf(preview.getLateDays()));
            fineField.setText(String.format("Rp %,.0f", preview.getTotalFine()));
        } catch (Exception exception) {
            DialogUtil.error(this, "Preview gagal: " + exception.getMessage());
        }
    }

    private void saveReturn() {
        try {
            ComboItem selectedLoan = (ComboItem) loanBox.getSelectedItem();
            if (selectedLoan == null) {
                throw new IllegalArgumentException("Pilih transaksi pinjam terlebih dahulu.");
            }
            ReturnTransaction transaction = returnService.preview(selectedLoan.getId(), DateUtil.parse(returnDateField.getText()));
            transaction.setNotes(notesField.getText());
            returnService.createReturn(transaction);
            lastTransaction = transaction;
            DialogUtil.info(this, "Pengembalian berhasil diproses.");
            lateDaysField.setText(String.valueOf(transaction.getLateDays()));
            fineField.setText(String.format("Rp %,.0f", transaction.getTotalFine()));
            loadActiveLoans();
            loadReturns();
        } catch (Exception exception) {
            DialogUtil.error(this, "Gagal memproses pengembalian: " + exception.getMessage());
        }
    }

    private void loadReturns() {
        try {
            List<Object[]> rows = new ArrayList<>();
            for (ReturnTransaction transaction : returnService.getReturns()) {
                rows.add(new Object[]{transaction.getId(), transaction.getReturnCode(), transaction.getLoanCode(), transaction.getMemberName(), transaction.getBookTitle(), DateUtil.format(transaction.getReturnDate()), transaction.getLateDays(), transaction.getTotalFine()});
            }
            TableUtil.setRows(tableModel, rows);
        } catch (SQLException exception) {
            DialogUtil.error(this, "Gagal memuat pengembalian: " + exception.getMessage());
        }
    }

    private void printReceipt() {
        if (lastTransaction == null) {
            DialogUtil.error(this, "Belum ada transaksi pengembalian baru untuk dicetak.");
            return;
        }
        PrintUtil.printText(this, "Bukti Pengembalian", returnService.buildReceipt(lastTransaction));
    }
}