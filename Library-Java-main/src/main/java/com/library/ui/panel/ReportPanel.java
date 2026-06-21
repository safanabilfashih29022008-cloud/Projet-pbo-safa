package com.library.ui.panel;

import com.library.model.ReportData;
import com.library.service.ReportService;
import com.library.util.DialogUtil;
import com.library.util.PrintUtil;
import com.library.util.TableUtil;
import com.library.util.UITheme;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ReportPanel extends JPanel {

    private final ReportService reportService = new ReportService();
    private final JComboBox<String> reportTypeBox = new JComboBox<>(new String[]{
        "Laporan Peminjaman",
        "Laporan Pengembalian",
        "Laporan Denda",
        "Buku Paling Sering Dipinjam",
        "Riwayat Transaksi"
    });
    private final JTable table = new JTable();

    public ReportPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        add(buildHeader(), BorderLayout.NORTH);
        add(buildTablePanel(), BorderLayout.CENTER);
        loadReport();
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        JLabel title = new JLabel("Laporan Perpustakaan");
        title.setFont(UITheme.FONT_TITLE);
        JLabel subtitle = new JLabel("Cetak laporan peminjaman, pengembalian, denda, buku terlaris, dan riwayat transaksi.");
        subtitle.setForeground(UITheme.MUTED);
        panel.add(title, BorderLayout.NORTH);
        panel.add(subtitle, BorderLayout.CENTER);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        filterPanel.setOpaque(false);
        JButton refreshButton = new JButton("Tampilkan");
        refreshButton.setBackground(UITheme.ACCENT);
        refreshButton.setForeground(Color.WHITE);
        refreshButton.addActionListener(event -> loadReport());
        JButton printButton = new JButton("Cetak Laporan");
        printButton.addActionListener(event -> PrintUtil.printTable(this, table, reportTypeBox.getSelectedItem().toString()));
        filterPanel.add(reportTypeBox);
        filterPanel.add(refreshButton);
        filterPanel.add(printButton);
        panel.add(filterPanel, BorderLayout.EAST);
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
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private void loadReport() {
        try {
            ReportData reportData = reportService.loadReport(reportTypeBox.getSelectedItem().toString());
            DefaultTableModel model = TableUtil.createModel(reportData.getColumns());
            for (Object[] row : reportData.getRows()) {
                model.addRow(row);
            }
            table.setModel(model);
            TableUtil.style(table);
        } catch (SQLException exception) {
            DialogUtil.error(this, "Gagal memuat laporan: " + exception.getMessage());
        }
    }
}