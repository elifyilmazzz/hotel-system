package com.hotel.ui;

import javax.swing.*;
import java.awt.*;
import com.hotel.data.HotelData;
import com.hotel.model.Customer;
import com.hotel.model.Room;
import java.util.List;

public class CustomerForm extends JDialog {
    private JTextField nameField;
    private JTextField phoneField;
    private JComboBox<String> roomBox;

    public CustomerForm(JFrame owner) {
        super(owner, "Müşteri Ekle", true);
        setSize(400,250);
        setLocationRelativeTo(owner);
        init();
    }

    private void init() {
        JPanel p = new JPanel(new BorderLayout(10,10));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        p.setBackground(new Color(230, 240, 250));
        JPanel form = new JPanel(new GridLayout(3,2,5,5));
        form.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        form.add(new JLabel("Ad Soyad:"));
        nameField = new JTextField();
        form.add(nameField);
        form.add(new JLabel("Telefon:"));
        phoneField = new JTextField();
        form.add(phoneField);
        form.add(new JLabel("Oda Seç:"));
        List<Room> available = HotelData.getAvailableRooms();
        roomBox = new JComboBox<>();
        for(Room r : available) {
            roomBox.addItem(r.getNumber() + " - " + r.getType() + " (" + r.getPrice() + ")");
        }
        form.add(roomBox);
        p.add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton save = new JButton("Kaydet");
        save.addActionListener(e -> {
            if(nameField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "İsim boş olamaz","Uyarı", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if(roomBox.getItemCount() == 0) {
                JOptionPane.showMessageDialog(this, "Boş oda yok","Uyarı", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int selected = roomBox.getSelectedIndex();
            Room room = available.get(selected);
            room.setOccupied(true);
            Customer c = new Customer(nameField.getText().trim(), phoneField.getText().trim(), room);
            HotelData.addCustomer(c);
            JOptionPane.showMessageDialog(this, "Müşteri kaydedildi: " + c.getName() + " - Oda " + room.getNumber());
            dispose();
        });
        JButton cancel = new JButton("İptal");
        cancel.addActionListener(e -> dispose());
        buttons.add(save);
        buttons.add(cancel);
        p.add(buttons, BorderLayout.SOUTH);
        setContentPane(p);
    }
}
