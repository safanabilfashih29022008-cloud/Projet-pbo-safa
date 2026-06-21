package com.library.ui.panel;

import com.library.model.Member;
import com.library.service.MemberService;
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
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class MemberPanel extends JPanel {

    private final boolean adminMode;
    private final MemberService memberService = new MemberService();
    private final DefaultTableModel tableModel = TableUtil.createModel("ID", "Kode", "Nama", "Alamat", "HP", "Tanggal Daftar", "Status");
    private final JTable table = new JTable(tableModel);
    private final JTextField searchField = new JTextField();
    private final JTextField codeField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextField addressField = new JTextField();
    private final JTextField phoneField = new JTextField();
    private final JTextField registerDateField = new JTextField(DateUtil.format(LocalDate.now()));
    private final JComboBox<String> statusBox = new JComboBox<>(new String[]{"AKTIF", "NONAKTIF"});
    private int selectedId;

    public MemberPanel(boolean adminMode) {
        this.adminMode = adminMode;
        setLayout(new BorderLayout(20, 20));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        add(buildHeader(), BorderLayout.NORTH);
        add(buildContent(), BorderLayout.CENTER);
        loadMembers("");
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        JLabel title = new JLabel("Manajemen Anggota");
        title.setFont(UITheme.FONT_TITLE);
        JLabel info = new JLabel(adminMode ? "Kelola anggota aktif/nonaktif dan cetak kartu anggota." : "Mode petugas: lihat data anggota dan cetak kartu.");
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
        form.add(labeledField("ID Anggota", codeField));
        form.add(labeledField("Nama", nameField));
        form.add(labeledField("Alamat", addressField));
        form.add(labeledField("Nomor HP", phoneField));
        form.add(labeledField("Tanggal Daftar (yyyy-MM-dd)", registerDateField));
        form.add(labeledField("Status", statusBox));

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actionPanel.setOpaque(false);
        JButton saveButton = new JButton("Simpan");
        saveButton.setBackground(UITheme.ACCENT);
        saveButton.setForeground(Color.WHITE);
        saveButton.setEnabled(adminMode);
        saveButton.addActionListener(event -> saveMember());
        JButton resetButton = new JButton("Reset");
        resetButton.addActionListener(event -> resetForm());
        JButton deleteButton = new JButton("Hapus");
        deleteButton.setBackground(UITheme.DANGER);
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setEnabled(adminMode);
        deleteButton.addActionListener(event -> deleteMember());
        JButton printButton = new JButton("Cetak Kartu");
        printButton.addActionListener(event -> printCard());
        actionPanel.add(saveButton);
        actionPanel.add(resetButton);
        actionPanel.add(deleteButton);
        actionPanel.add(printButton);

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
        searchPanel.add(new JLabel("Cari Anggota"), BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actionPanel.setOpaque(false);
        JButton searchButton = new JButton("Cari");
        searchButton.addActionListener(event -> loadMembers(searchField.getText()));
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(event -> {
            searchField.setText("");
            loadMembers("");
        });
        actionPanel.add(searchButton);
        actionPanel.add(refreshButton);
        searchPanel.add(actionPanel, BorderLayout.EAST);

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

    private void saveMember() {
        try {
            Member member = new Member();
            member.setId(selectedId);
            member.setMemberCode(codeField.getText());
            member.setName(nameField.getText());
            member.setAddress(addressField.getText());
            member.setPhone(phoneField.getText());
            member.setRegisterDate(DateUtil.parse(registerDateField.getText()));
            member.setStatus(statusBox.getSelectedItem().toString());
            memberService.save(member);
            DialogUtil.info(this, "Data anggota berhasil disimpan.");
            loadMembers(searchField.getText());
            resetForm();
        } catch (Exception exception) {
            DialogUtil.error(this, "Gagal menyimpan anggota: " + exception.getMessage());
        }
    }

    private void deleteMember() {
        if (selectedId == 0) {
            DialogUtil.error(this, "Pilih data anggota yang ingin dihapus.");
            return;
        }
        if (!DialogUtil.confirm(this, "Hapus data anggota ini?")) {
            return;
        }
        try {
            memberService.delete(selectedId);
            DialogUtil.info(this, "Data anggota berhasil dihapus.");
            loadMembers(searchField.getText());
            resetForm();
        } catch (SQLException exception) {
            DialogUtil.error(this, "Gagal menghapus anggota: " + exception.getMessage());
        }
    }

    private void printCard() {
        if (selectedId == 0) {
            DialogUtil.error(this, "Pilih anggota terlebih dahulu.");
            return;
        }
        String content = "KARTU ANGGOTA PERPUSTAKAAN\n"
            + "Kode   : " + codeField.getText() + '\n'
            + "Nama   : " + nameField.getText() + '\n'
            + "Alamat : " + addressField.getText() + '\n'
            + "HP     : " + phoneField.getText() + '\n'
            + "Status : " + statusBox.getSelectedItem() + '\n';
        PrintUtil.printText(this, "Kartu Anggota", content);
    }

    private void loadMembers(String keyword) {
        try {
            List<Object[]> rows = new ArrayList<>();
            for (Member member : memberService.getMembers(keyword)) {
                rows.add(new Object[]{member.getId(), member.getMemberCode(), member.getName(), member.getAddress(), member.getPhone(), DateUtil.format(member.getRegisterDate()), member.getStatus()});
            }
            TableUtil.setRows(tableModel, rows);
        } catch (SQLException exception) {
            DialogUtil.error(this, "Gagal memuat anggota: " + exception.getMessage());
        }
    }

    private void populateForm(int row) {
        selectedId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        codeField.setText(tableModel.getValueAt(row, 1).toString());
        nameField.setText(tableModel.getValueAt(row, 2).toString());
        addressField.setText(tableModel.getValueAt(row, 3).toString());
        phoneField.setText(tableModel.getValueAt(row, 4).toString());
        registerDateField.setText(tableModel.getValueAt(row, 5).toString());
        statusBox.setSelectedItem(tableModel.getValueAt(row, 6).toString());
    }

    private void resetForm() {
        selectedId = 0;
        codeField.setText("");
        nameField.setText("");
        addressField.setText("");
        phoneField.setText("");
        registerDateField.setText(DateUtil.format(LocalDate.now()));
        statusBox.setSelectedIndex(0);
        table.clearSelection();
    }
}