package com.hotel.ui;

import javax.swing.*;
import java.awt.*;

public class MainMenuFrame extends JFrame {
    public MainMenuFrame() {
        setTitle("Hotel Management - Ana Menü");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650,320);
        setLocationRelativeTo(null);
        init();
    }
    private void init() {
        JPanel p = new JPanel(new BorderLayout(10,10));
        p.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        p.setBackground(new Color(230, 240, 250));

        JLabel title = new JLabel("Otel Yönetim Sistemi", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 24f));
        p.add(title, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(2,2,15,15));
        buttons.setOpaque(false);

        JButton customerBtn = createMenuButton("Müşteri Ekle");
        customerBtn.addActionListener(e -> new CustomerForm(this).setVisible(true));

        JButton listCustomersBtn = createMenuButton("Müşteri Listesi");
        listCustomersBtn.addActionListener(e -> new CustomerListFrame(this).setVisible(true));

        JButton roomsBtn = createMenuButton("Oda Listesi");
        roomsBtn.addActionListener(e -> new RoomListFrame(this).setVisible(true));

        JButton paymentBtn = createMenuButton("Ödeme Al");
        paymentBtn.addActionListener(e -> new PaymentForm(this).setVisible(true));

        buttons.add(customerBtn);
        buttons.add(listCustomersBtn);
        buttons.add(roomsBtn);
        buttons.add(paymentBtn);

        p.add(buttons, BorderLayout.CENTER);

        JButton exitBtn = new JButton("Çıkış");
        exitBtn.addActionListener(e -> System.exit(0));
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.setOpaque(false);
        south.add(exitBtn);
        p.add(south, BorderLayout.SOUTH);

        setContentPane(p);
    }

    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setFont(btn.getFont().deriveFont(Font.BOLD, 14f));
        btn.setPreferredSize(new Dimension(200, 70));
        return btn;
    }
}
