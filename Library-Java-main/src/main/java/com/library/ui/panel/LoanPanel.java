package com.library.ui.panel;

import com.library.model.ComboItem;
import com.library.model.Loan;
import com.library.service.BookService;
import com.library.service.LoanService;
import com.library.service.MemberService;
import com.library.util.AppSession;
import com.library.util.DateUtil;
import com.library.util.DialogUtil;
import com.library.util.PrintUtil;
import com.library.util.TableUtil;
import com.library.util.UITheme;
import com.library.util.ValidationUtil;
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

public class LoanPanel extends JPanel {

    private final LoanService loanService = new LoanService();
    private final MemberService memberService = new MemberService();
    private final BookService bookService = new BookService();
    private final JComboBox<ComboItem> memberBox = new JComboBox<>();
    private final JComboBox<ComboItem> bookBox = new JComboBox<>();
    private final JTextField loanDateField = new JTextField(DateUtil.format(LocalDate.now()));
    private final JTextField dueDateField = new JTextField(DateUtil.format(LocalDate.now().plusDays(7)));
    private final JTextField quantityField = new JTextField("1");
    private final DefaultTableModel tableModel = TableUtil.createModel("ID", "Kode Pinjam", "Anggota", "Buku", "Tgl Pinjam", "Batas Kembali", "Qty", "Status");
    private final JTable table = new JTable(tableModel);
    private Loan lastCreatedLoan;

    public LoanPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        add(buildHeader(), BorderLayout.NORTH);
        add(buildContent(), BorderLayout.CENTER);
        loadCombos();
        loadLoans();
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        JLabel title = new JLabel("Transaksi Peminjaman");
        title.setFont(UITheme.FONT_TITLE);
        JLabel subtitle = new JLabel("Pilih anggota aktif, pilih buku tersedia, lalu simpan transaksi.");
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
        panel.setPreferredSize(new Dimension(380, 620));
        panel.setBackground(UITheme.SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226, 232, 240)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JPanel form = new JPanel(new GridLayout(0, 1, 0, 10));
        form.setOpaque(false);
        form.add(labeledField("Pilih Anggota", memberBox));
        form.add(labeledField("Pilih Buku", bookBox));
        form.add(labeledField("Tanggal Pinjam (yyyy-MM-dd)", loanDateField));
        form.add(labeledField("Batas Pengembalian (yyyy-MM-dd)", dueDateField));
        form.add(labeledField("Jumlah", quantityField));

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actionPanel.setOpaque(false);
        JButton saveButton = new JButton("Simpan Transaksi");
        saveButton.setBackground(UITheme.ACCENT);
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(event -> createLoan());
        JButton printButton = new JButton("Cetak Bukti");
        printButton.addActionListener(event -> printReceipt());
        JButton resetButton = new JButton("Reset");
        resetButton.addActionListener(event -> resetForm());
        JButton refreshButton = new JButton("Refresh Data");
        refreshButton.addActionListener(event -> {
            loadCombos();
            loadLoans();
        });
        actionPanel.add(saveButton);
        actionPanel.add(printButton);
        actionPanel.add(resetButton);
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
        panel.add(new JLabel("Daftar Buku Dipinjam"), BorderLayout.NORTH);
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

    private void loadCombos() {
        try {
            memberBox.removeAllItems();
            for (ComboItem item : memberService.getActiveMembers()) {
                memberBox.addItem(item);
            }
            bookBox.removeAllItems();
            for (ComboItem item : bookService.getBorrowableBooks()) {
                bookBox.addItem(item);
            }
        } catch (SQLException exception) {
            DialogUtil.error(this, "Gagal memuat pilihan data: " + exception.getMessage());
        }
    }

    private void createLoan() {
        try {
            ComboItem memberItem = (ComboItem) memberBox.getSelectedItem();
            ComboItem bookItem = (ComboItem) bookBox.getSelectedItem();
            if (memberItem == null || bookItem == null) {
                throw new IllegalArgumentException("Anggota aktif dan buku tersedia harus dipilih.");
            }
            if (!ValidationUtil.isNumber(quantityField.getText())) {
                throw new IllegalArgumentException("Jumlah pinjam harus angka.");
            }
            Loan loan = new Loan();
            loan.setMemberId(memberItem.getId());
            loan.setBookId(bookItem.getId());
            loan.setUserId(AppSession.getCurrentUser().getId());
            loan.setLoanDate(DateUtil.parse(loanDateField.getText()));
            loan.setDueDate(DateUtil.parse(dueDateField.getText()));
            loan.setQuantity(Integer.parseInt(quantityField.getText().trim()));
            loan.setMemberName(memberItem.getLabel());
            loan.setBookTitle(bookItem.getLabel());
            loanService.createLoan(loan);
            lastCreatedLoan = loan;
            DialogUtil.info(this, "Transaksi peminjaman berhasil disimpan.");
            loadCombos();
            loadLoans();
            resetForm();
        } catch (Exception exception) {
            DialogUtil.error(this, "Gagal menyimpan peminjaman: " + exception.getMessage());
        }
    }

    private void loadLoans() {
        try {
            List<Object[]> rows = new ArrayList<>();
            for (Loan loan : loanService.getActiveLoans()) {
                rows.add(new Object[]{loan.getId(), loan.getLoanCode(), loan.getMemberName(), loan.getBookTitle(), DateUtil.format(loan.getLoanDate()), DateUtil.format(loan.getDueDate()), loan.getQuantity(), loan.getStatus()});
            }
            TableUtil.setRows(tableModel, rows);
        } catch (SQLException exception) {
            DialogUtil.error(this, "Gagal memuat data peminjaman: " + exception.getMessage());
        }
    }

    private void printReceipt() {
        if (lastCreatedLoan == null) {
            DialogUtil.error(this, "Belum ada transaksi baru untuk dicetak.");
            return;
        }
        PrintUtil.printText(this, "Bukti Peminjaman", loanService.buildReceipt(lastCreatedLoan));
    }

    private void resetForm() {
        loanDateField.setText(DateUtil.format(LocalDate.now()));
        dueDateField.setText(DateUtil.format(LocalDate.now().plusDays(7)));
        quantityField.setText("1");
    }
}