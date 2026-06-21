package com.library.ui;

import com.library.model.User;
import com.library.ui.component.SidebarButton;
import com.library.ui.panel.BookPanel;
import com.library.ui.panel.DashboardPanel;
import com.library.ui.panel.LoanPanel;
import com.library.ui.panel.MemberPanel;
import com.library.ui.panel.ReportPanel;
import com.library.ui.panel.ReturnPanel;
import com.library.util.AppSession;
import com.library.util.UITheme;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MainFrame extends JFrame {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(cardLayout);
    private final Map<String, SidebarButton> menuButtons = new LinkedHashMap<>();

    public MainFrame(User user) {
        setTitle("Sistem Perpustakaan - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1366, 820);
        setLocationRelativeTo(null);
        setContentPane(buildContent(user));
    }

    private JPanel buildContent(User user) {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BACKGROUND);

        JPanel sidebar = buildSidebar(user);
        contentPanel.setBackground(UITheme.BACKGROUND);

        DashboardPanel dashboardPanel = new DashboardPanel();
        BookPanel bookPanel = new BookPanel(AppSession.isAdmin());
        MemberPanel memberPanel = new MemberPanel(AppSession.isAdmin());
        LoanPanel loanPanel = new LoanPanel();
        ReturnPanel returnPanel = new ReturnPanel();
        ReportPanel reportPanel = new ReportPanel();

        contentPanel.add(dashboardPanel, "Dashboard");
        contentPanel.add(bookPanel, "Data Buku");
        contentPanel.add(memberPanel, "Data Anggota");
        contentPanel.add(loanPanel, "Peminjaman");
        contentPanel.add(returnPanel, "Pengembalian");
        contentPanel.add(reportPanel, "Laporan");

        root.add(sidebar, BorderLayout.WEST);
        root.add(contentPanel, BorderLayout.CENTER);
        showView("Dashboard");
        return root;
    }

    private JPanel buildSidebar(User user) {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, 820));
        sidebar.setBackground(new Color(15, 23, 42));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(28, 20, 28, 20));

        JLabel appLabel = new JLabel("Library Admin");
        appLabel.setForeground(Color.WHITE);
        appLabel.setFont(UITheme.FONT_TITLE);
        appLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel userLabel = new JLabel(user.getFullName() + " - " + user.getRole());
        userLabel.setForeground(new Color(148, 163, 184));
        userLabel.setFont(UITheme.FONT_REGULAR);
        userLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(appLabel);
        sidebar.add(Box.createVerticalStrut(4));
        sidebar.add(userLabel);
        sidebar.add(Box.createVerticalStrut(28));

        sidebar.add(sectionLabel("Menu Utama"));
        sidebar.add(createMenuButton("Dashboard"));
        sidebar.add(Box.createVerticalStrut(14));

        sidebar.add(sectionLabel("Master Data"));
        sidebar.add(createMenuButton("Data Buku"));
        sidebar.add(createMenuButton("Data Anggota"));
        sidebar.add(Box.createVerticalStrut(14));

        sidebar.add(sectionLabel("Transaksi"));
        sidebar.add(createMenuButton("Peminjaman"));
        sidebar.add(createMenuButton("Pengembalian"));
        sidebar.add(Box.createVerticalStrut(14));

        sidebar.add(sectionLabel("Laporan"));
        sidebar.add(createMenuButton("Laporan"));
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(createMenuButton("Logout"));

        return sidebar;
    }

    private JLabel sectionLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(new Color(148, 163, 184));
        label.setFont(UITheme.FONT_BOLD);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(0, 2, 10, 0));
        return label;
    }

    private SidebarButton createMenuButton(String title) {
        SidebarButton button = new SidebarButton(title);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.addActionListener(event -> {
            if ("Logout".equals(title)) {
                AppSession.clear();
                new LoginFrame().setVisible(true);
                dispose();
                return;
            }
            showView(title);
        });
        menuButtons.put(title, button);
        return button;
    }

    private void showView(String title) {
        cardLayout.show(contentPanel, title);
        menuButtons.forEach((key, value) -> value.setSelectedState(key.equals(title)));
    }
}