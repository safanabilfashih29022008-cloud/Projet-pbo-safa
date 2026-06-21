package com.library.ui;

import com.library.model.User;
import com.library.service.AuthService;
import com.library.util.AppSession;
import com.library.util.DialogUtil;
import com.library.util.UITheme;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginFrame extends JFrame {

    private final AuthService authService = new AuthService();
    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JComboBox<String> roleBox = new JComboBox<>(new String[]{"ADMIN", "PETUGAS"});

    public LoginFrame() {
        setTitle("Sistem Perpustakaan - Login");
        setSize(1100, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(buildContent());
    }

    private JPanel buildContent() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BACKGROUND);

        JPanel heroPanel = new JPanel();
        heroPanel.setBackground(UITheme.PRIMARY);
        heroPanel.setPreferredSize(new Dimension(480, 720));
        heroPanel.setLayout(new BoxLayout(heroPanel, BoxLayout.Y_AXIS));
        heroPanel.setBorder(BorderFactory.createEmptyBorder(80, 48, 80, 48));

        JLabel appLabel = new JLabel("Sistem Perpustakaan");
        appLabel.setForeground(Color.WHITE);
        appLabel.setFont(new Font("Segoe UI Semibold", Font.BOLD, 34));

        JLabel subtitleLabel = new JLabel("Java Swing, JDBC, dan MySQL untuk admin dan petugas.");
        subtitleLabel.setForeground(new Color(226, 232, 240));
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JLabel infoLabel = new JLabel("Login default: admin/admin123 atau petugas/petugas123");
        infoLabel.setForeground(new Color(187, 222, 251));
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        heroPanel.add(appLabel);
        heroPanel.add(Box.createVerticalStrut(12));
        heroPanel.add(subtitleLabel);
        heroPanel.add(Box.createVerticalStrut(24));
        heroPanel.add(infoLabel);

        JPanel formWrapper = new JPanel(new GridBagLayout());
        formWrapper.setBackground(UITheme.BACKGROUND);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setPreferredSize(new Dimension(420, 380));
        formPanel.setBackground(UITheme.SURFACE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226, 232, 240)),
            BorderFactory.createEmptyBorder(32, 32, 32, 32)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JLabel titleLabel = new JLabel("Masuk ke Sistem");
        titleLabel.setFont(UITheme.FONT_TITLE);
        formPanel.add(titleLabel, gbc);

        gbc.gridy++;
        formPanel.add(createLabel("Username"), gbc);
        gbc.gridy++;
        formPanel.add(styleField(usernameField), gbc);

        gbc.gridy++;
        formPanel.add(createLabel("Password"), gbc);
        gbc.gridy++;
        formPanel.add(styleField(passwordField), gbc);

        gbc.gridy++;
        formPanel.add(createLabel("Role"), gbc);
        gbc.gridy++;
        formPanel.add(styleField(roleBox), gbc);

        gbc.gridy++;
        gbc.insets = new Insets(20, 0, 0, 0);
        JButton loginButton = new JButton("Login");
        loginButton.setBackground(UITheme.ACCENT);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.addActionListener(event -> doLogin());
        formPanel.add(loginButton, gbc);

        formWrapper.add(formPanel);

        root.add(heroPanel, BorderLayout.WEST);
        root.add(formWrapper, BorderLayout.CENTER);
        return root;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(UITheme.FONT_BOLD);
        return label;
    }

    private <T extends java.awt.Component> T styleField(T component) {
        if (component instanceof javax.swing.JComponent jComponent) {
            jComponent.setPreferredSize(new Dimension(320, 42));
            jComponent.setBackground(Color.WHITE);
            jComponent.setFont(UITheme.FONT_REGULAR);
        }
        return component;
    }

    private void doLogin() {
        try {
            User user = authService.login(usernameField.getText(), new String(passwordField.getPassword()), roleBox.getSelectedItem().toString());
            AppSession.setCurrentUser(user);
            new MainFrame(user).setVisible(true);
            dispose();
        } catch (IllegalArgumentException exception) {
            DialogUtil.error(this, exception.getMessage());
        } catch (SQLException exception) {
            DialogUtil.error(this, "Koneksi database gagal: " + exception.getMessage());
        }
    }
}