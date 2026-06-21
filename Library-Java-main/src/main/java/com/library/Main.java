package com.library;

import com.library.ui.LoginFrame;
import com.library.util.UITheme;
import javax.swing.SwingUtilities;

public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UITheme.apply();
            new LoginFrame().setVisible(true);
        });
    }
}