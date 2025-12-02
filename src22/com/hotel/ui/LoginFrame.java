package com.hotel.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;

    public LoginFrame() {
        setTitle("Hotel Management - Giriş");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420,230);
        setLocationRelativeTo(null);
        init();
    }

    private void init() {
        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        main.setBackground(new Color(230, 240, 250));

        JLabel title = new JLabel("Otel Yönetim Sistemi", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        main.add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(2, 2, 8, 8));
        center.setOpaque(false);

        JLabel userLbl = new JLabel("Kullanıcı Adı:");
        JLabel passLbl = new JLabel("Şifre:");
        userField = new JTextField();
        passField = new JPasswordField();

        center.add(userLbl);
        center.add(userField);
        center.add(passLbl);
        center.add(passField);

        main.add(center, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.setOpaque(false);
        JButton login = new JButton("Giriş");
        JButton exit = new JButton("Çıkış");

        login.addActionListener(this::onLogin);
        exit.addActionListener(e -> System.exit(0));

        buttons.add(login);
        buttons.add(exit);

        main.add(buttons, BorderLayout.SOUTH);

        setContentPane(main);
    }

    private void onLogin(ActionEvent e) {
        String user = userField.getText().trim();
        String pass = new String(passField.getPassword());
        if ("admin".equals(user) && "admin".equals(pass)) {
            dispose();
            new MainMenuFrame().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Geçersiz kullanıcı / şifre (admin/admin)",
                    "Hata",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
