package com.library.ui.component;

import com.library.util.UITheme;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.SwingConstants;

public class SidebarButton extends JButton {

    public SidebarButton(String text) {
        super(text);
        setHorizontalAlignment(SwingConstants.LEFT);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(true);
        setOpaque(true);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setForeground(Color.WHITE);
        setBackground(new Color(18, 52, 86));
        setMargin(new Insets(12, 18, 12, 18));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
    }

    public void setSelectedState(boolean selected) {
        setBackground(selected ? UITheme.ACCENT : new Color(18, 52, 86));
    }
}