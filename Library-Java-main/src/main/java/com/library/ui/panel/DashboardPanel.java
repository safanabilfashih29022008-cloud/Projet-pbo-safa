package com.library.ui.panel;

import com.library.model.DashboardStats;
import com.library.service.DashboardService;
import com.library.ui.component.StatCard;
import com.library.util.AppSession;
import com.library.util.DialogUtil;
import com.library.util.UITheme;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class DashboardPanel extends JPanel {

    private final DashboardService dashboardService = new DashboardService();
    private final StatCard totalBookCard = new StatCard("Total Buku", UITheme.PRIMARY);
    private final StatCard totalMemberCard = new StatCard("Total Anggota", UITheme.ACCENT);
    private final StatCard borrowedCard = new StatCard("Buku Dipinjam", new Color(245, 124, 0));
    private final StatCard availableCard = new StatCard("Buku Tersedia", new Color(56, 142, 60));

    public DashboardPanel() {
        setLayout(new BorderLayout(0, 20));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        add(buildHeader(), BorderLayout.NORTH);
        add(buildCenter(), BorderLayout.CENTER);
        loadStats();
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        JPanel textPanel = new JPanel(new BorderLayout());
        textPanel.setOpaque(false);
        JLabel titleLabel = new JLabel("Dashboard Perpustakaan");
        titleLabel.setFont(UITheme.FONT_TITLE);
        JLabel subtitleLabel = new JLabel("Ringkasan data buku, anggota, transaksi, dan status operasional.");
        subtitleLabel.setForeground(UITheme.MUTED);
        textPanel.add(titleLabel, BorderLayout.NORTH);
        textPanel.add(subtitleLabel, BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        actionPanel.setOpaque(false);
        JButton refreshButton = new JButton("Refresh Statistik");
        refreshButton.setBackground(UITheme.ACCENT);
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        refreshButton.addActionListener(event -> loadStats());
        actionPanel.add(refreshButton);

        panel.add(textPanel, BorderLayout.WEST);
        panel.add(actionPanel, BorderLayout.EAST);
        return panel;
    }

    private JPanel buildCenter() {
        JPanel wrapper = new JPanel(new BorderLayout(0, 20));
        wrapper.setOpaque(false);

        JPanel cards = new JPanel(new GridLayout(1, 4, 18, 18));
        cards.setOpaque(false);
        cards.add(totalBookCard);
        cards.add(totalMemberCard);
        cards.add(borrowedCard);
        cards.add(availableCard);

        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(UITheme.SURFACE);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226, 232, 240)),
            BorderFactory.createEmptyBorder(24, 24, 24, 24)
        ));
        JLabel title = new JLabel("Statistik Sederhana dan Alur Kerja");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 18));
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setOpaque(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setFont(UITheme.FONT_REGULAR);
        textArea.setText("Role aktif: " + AppSession.getCurrentUser().getRole() + "\n\n"
            + "1. Kelola buku dan anggota dari master data.\n"
            + "2. Proses peminjaman hanya untuk anggota aktif dan stok tersedia.\n"
            + "3. Pengembalian otomatis menghitung hari terlambat serta total denda.\n"
            + "4. Laporan menampilkan peminjaman, pengembalian, denda, buku terlaris, dan riwayat transaksi.");
        infoPanel.add(title, BorderLayout.NORTH);
        infoPanel.add(textArea, BorderLayout.CENTER);

        wrapper.add(cards, BorderLayout.NORTH);
        wrapper.add(infoPanel, BorderLayout.CENTER);
        return wrapper;
    }

    private void loadStats() {
        try {
            DashboardStats stats = dashboardService.loadStats();
            totalBookCard.setValue(String.valueOf(stats.getTotalBooks()));
            totalMemberCard.setValue(String.valueOf(stats.getTotalMembers()));
            borrowedCard.setValue(String.valueOf(stats.getBorrowedBooks()));
            availableCard.setValue(String.valueOf(stats.getAvailableBooks()));
        } catch (SQLException exception) {
            DialogUtil.error(this, "Gagal memuat dashboard: " + exception.getMessage());
        }
    }
}