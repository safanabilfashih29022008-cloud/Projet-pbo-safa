package com.library.ui.component;

import com.library.util.UITheme;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class StatCard extends JPanel {

    private final JLabel titleLabel = new JLabel();
    private final JLabel valueLabel = new JLabel();

    public StatCard(String title, Color accent) {
        setLayout(new BorderLayout(0, 8));
        setBackground(UITheme.SURFACE);
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 232, 240)),
            BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));
        setPreferredSize(new Dimension(220, 120));

        titleLabel.setText(title);
        titleLabel.setFont(UITheme.FONT_BOLD);
        titleLabel.setForeground(UITheme.MUTED);

        valueLabel.setText("0");
        valueLabel.setFont(UITheme.FONT_TITLE);
        valueLabel.setForeground(accent);

        add(titleLabel, BorderLayout.NORTH);
        add(valueLabel, BorderLayout.CENTER);
    }

    public void setValue(String value) {
        valueLabel.setText(value);
    }
}