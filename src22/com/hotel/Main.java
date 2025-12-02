package com.hotel;

import javax.swing.SwingUtilities;
import com.hotel.ui.LoginFrame;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
