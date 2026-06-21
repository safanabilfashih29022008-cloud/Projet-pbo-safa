package com.library.util;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.UIManager;

public final class UITheme {

    public static final Color BACKGROUND = new Color(241, 245, 249);
    public static final Color SURFACE = new Color(255, 255, 255);
    public static final Color PRIMARY = new Color(13, 71, 161);
    public static final Color ACCENT = new Color(0, 121, 107);
    public static final Color TEXT = new Color(33, 37, 41);
    public static final Color MUTED = new Color(108, 117, 125);
    public static final Color DANGER = new Color(198, 40, 40);
    public static final Font FONT_REGULAR = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BOLD = new Font("Segoe UI Semibold", Font.BOLD, 14);
    public static final Font FONT_TITLE = new Font("Segoe UI Semibold", Font.BOLD, 24);

    private UITheme() {
    }

    public static void apply() {
        UIManager.put("Panel.background", BACKGROUND);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("Button.font", FONT_BOLD);
        UIManager.put("Label.font", FONT_REGULAR);
        UIManager.put("TextField.font", FONT_REGULAR);
        UIManager.put("PasswordField.font", FONT_REGULAR);
        UIManager.put("ComboBox.font", FONT_REGULAR);
        UIManager.put("Table.font", FONT_REGULAR);
        UIManager.put("TableHeader.font", FONT_BOLD);
        UIManager.put("ScrollPane.border", BorderFactory.createEmptyBorder());
    }
}