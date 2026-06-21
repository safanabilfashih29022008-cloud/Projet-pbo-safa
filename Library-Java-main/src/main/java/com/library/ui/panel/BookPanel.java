package com.library.ui.panel;

import com.library.model.Book;
import com.library.service.BookService;
import com.library.util.DialogUtil;
import com.library.util.TableUtil;
import com.library.util.UITheme;
import com.library.util.ValidationUtil;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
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
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class BookPanel extends JPanel {

    private final boolean adminMode;
    private final BookService bookService = new BookService();
    private final DefaultTableModel tableModel = TableUtil.createModel("ID", "Kode", "Judul", "Penulis", "Penerbit", "Tahun", "Kategori", "Rak", "Stok", "Status");
    private final JTable table = new JTable(tableModel);
    private final JTextField searchField = new JTextField();
    private final JTextField codeField = new JTextField();
    private final JTextField titleField = new JTextField();
    private final JTextField authorField = new JTextField();
    private final JTextField publisherField = new JTextField();
    private final JTextField yearField = new JTextField();
    private final JTextField categoryField = new JTextField();
    private final JTextField rackField = new JTextField();
    private final JTextField stockField = new JTextField();
    private final JComboBox<String> statusBox = new JComboBox<>(new String[]{"TERSEDIA", "HABIS"});
    private final JButton saveButton = new JButton("Simpan");
    private final JButton deleteButton = new JButton("Hapus");
    private int selectedId;

    public BookPanel(boolean adminMode) {
        this.adminMode = adminMode;
        setLayout(new BorderLayout(20, 20));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        add(buildHeader(), BorderLayout.NORTH);
        add(buildContent(), BorderLayout.CENTER);
        loadBooks("");
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        JLabel title = new JLabel("Manajemen Data Buku");
        title.setFont(UITheme.FONT_TITLE);
        JLabel info = new JLabel(adminMode ? "CRUD data buku untuk admin." : "Mode petugas: hanya lihat dan cari data buku.");
        info.setForeground(UITheme.MUTED);
        panel.add(title, BorderLayout.NORTH);
        panel.add(info, BorderLayout.CENTER);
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
        panel.setPreferredSize(new Dimension(360, 620));
        panel.setBackground(UITheme.SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226, 232, 240)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JPanel form = new JPanel(new GridLayout(0, 1, 0, 10));
        form.setOpaque(false);
        form.add(labeledField("ID Buku", codeField));
        form.add(labeledField("Judul", titleField));
        form.add(labeledField("Penulis", authorField));
        form.add(labeledField("Penerbit", publisherField));
        form.add(labeledField("Tahun Terbit", yearField));
        form.add(labeledField("Kategori", categoryField));
        form.add(labeledField("Rak Buku", rackField));
        form.add(labeledField("Jumlah Stok", stockField));
        form.add(labeledField("Status Stok", statusBox));

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actionPanel.setOpaque(false);
        saveButton.setBackground(UITheme.ACCENT);
        saveButton.setForeground(Color.WHITE);
        saveButton.setEnabled(adminMode);
        saveButton.addActionListener(event -> saveBook());
        JButton resetButton = new JButton("Reset");
        resetButton.addActionListener(event -> resetForm());
        deleteButton.setBackground(UITheme.DANGER);
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setEnabled(adminMode);
        deleteButton.addActionListener(event -> deleteBook());
        actionPanel.add(saveButton);
        actionPanel.add(resetButton);
        actionPanel.add(deleteButton);

        panel.add(form, BorderLayout.CENTER);
        panel.add(actionPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buildTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setBackground(UITheme.SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226, 232, 240)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setOpaque(false);
        JLabel searchLabel = new JLabel("Cari Buku");
        JButton searchButton = new JButton("Cari");
        JButton refreshButton = new JButton("Refresh");
        searchButton.addActionListener(event -> loadBooks(searchField.getText()));
        refreshButton.addActionListener(event -> {
            searchField.setText("");
            loadBooks("");
        });
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.add(searchButton);
        buttonPanel.add(refreshButton);
        searchPanel.add(searchLabel, BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(buttonPanel, BorderLayout.EAST);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        TableUtil.style(table);
        table.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                populateForm(table.getSelectedRow());
            }
        });

        panel.add(searchPanel, BorderLayout.NORTH);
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

    private void saveBook() {
        try {
            if (!ValidationUtil.isNumber(yearField.getText()) || !ValidationUtil.isNumber(stockField.getText())) {
                throw new IllegalArgumentException("Tahun terbit dan stok harus berupa angka.");
            }
            Book book = new Book();
            book.setId(selectedId);
            book.setBookCode(codeField.getText());
            book.setTitle(titleField.getText());
            book.setAuthor(authorField.getText());
            book.setPublisher(publisherField.getText());
            book.setPublishYear(Integer.parseInt(yearField.getText().trim()));
            book.setCategory(categoryField.getText());
            book.setRackLocation(rackField.getText());
            book.setStock(Integer.parseInt(stockField.getText().trim()));
            book.setStatus(statusBox.getSelectedItem().toString());
            bookService.save(book);
            DialogUtil.info(this, "Data buku berhasil disimpan.");
            loadBooks(searchField.getText());
            resetForm();
        } catch (IllegalArgumentException | SQLException exception) {
            DialogUtil.error(this, exception.getMessage());
        }
    }

    private void deleteBook() {
        if (selectedId == 0) {
            DialogUtil.error(this, "Pilih data buku yang ingin dihapus.");
            return;
        }
        if (!DialogUtil.confirm(this, "Hapus data buku ini?")) {
            return;
        }
        try {
            bookService.delete(selectedId);
            DialogUtil.info(this, "Data buku berhasil dihapus.");
            loadBooks(searchField.getText());
            resetForm();
        } catch (SQLException exception) {
            DialogUtil.error(this, "Gagal menghapus buku: " + exception.getMessage());
        }
    }

    private void loadBooks(String keyword) {
        try {
            List<Object[]> rows = new ArrayList<>();
            for (Book book : bookService.getBooks(keyword)) {
                rows.add(new Object[]{book.getId(), book.getBookCode(), book.getTitle(), book.getAuthor(), book.getPublisher(), book.getPublishYear(), book.getCategory(), book.getRackLocation(), book.getStock(), book.getStatus()});
            }
            TableUtil.setRows(tableModel, rows);
        } catch (SQLException exception) {
            DialogUtil.error(this, "Gagal memuat data buku: " + exception.getMessage());
        }
    }

    private void populateForm(int row) {
        selectedId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        codeField.setText(tableModel.getValueAt(row, 1).toString());
        titleField.setText(tableModel.getValueAt(row, 2).toString());
        authorField.setText(tableModel.getValueAt(row, 3).toString());
        publisherField.setText(tableModel.getValueAt(row, 4).toString());
        yearField.setText(tableModel.getValueAt(row, 5).toString());
        categoryField.setText(tableModel.getValueAt(row, 6).toString());
        rackField.setText(tableModel.getValueAt(row, 7).toString());
        stockField.setText(tableModel.getValueAt(row, 8).toString());
        statusBox.setSelectedItem(tableModel.getValueAt(row, 9).toString());
    }

    private void resetForm() {
        selectedId = 0;
        codeField.setText("");
        titleField.setText("");
        authorField.setText("");
        publisherField.setText("");
        yearField.setText("");
        categoryField.setText("");
        rackField.setText("");
        stockField.setText("");
        statusBox.setSelectedIndex(0);
        table.clearSelection();
    }
}