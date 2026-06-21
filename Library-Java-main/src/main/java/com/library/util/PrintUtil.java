package com.library.util;

import java.awt.Component;
import java.awt.Font;
import java.awt.print.PrinterException;
import javax.swing.JTable;
import javax.swing.JTextArea;

public final class PrintUtil {

    private PrintUtil() {
    }

    public static void printText(Component parent, String title, String content) {
        JTextArea textArea = new JTextArea(content);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        try {
            textArea.print();
        } catch (PrinterException exception) {
            DialogUtil.error(parent, title + " gagal dicetak: " + exception.getMessage());
        }
    }

    public static void printTable(Component parent, JTable table, String title) {
        try {
            table.print();
        } catch (PrinterException exception) {
            DialogUtil.error(parent, title + " gagal dicetak: " + exception.getMessage());
        }
    }
}