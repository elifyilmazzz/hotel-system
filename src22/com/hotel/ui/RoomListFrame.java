package com.hotel.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import com.hotel.data.HotelData;
import com.hotel.model.Room;

public class RoomListFrame extends JDialog {

    private JTable table;
    private JComboBox<String> filterBox;

    public RoomListFrame(JFrame owner) {
        super(owner, "Oda Listesi", true);
        setSize(600, 400);
        setLocationRelativeTo(owner);
        init();
    }

    private void init() {
        String[] options = {"Tümü", "Boş Odalar", "Dolu Odalar"};
        filterBox = new JComboBox<>(options);
        filterBox.addActionListener(e -> refreshTable());

        String[] cols = {"Oda No", "Tip", "Fiyat", "Durum"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model) {
            @Override
            public Component prepareRenderer(javax.swing.table.TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? new Color(245, 250, 255) : Color.WHITE);
                } else {
                    c.setBackground(new Color(184, 207, 229));
                }
                return c;
            }
        };
        table.setRowHeight(24);
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createTitledBorder("Oda Bilgileri"));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setOpaque(false);
        top.add(new JLabel("Filtre: "));
        top.add(filterBox);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        main.setBackground(new Color(235, 242, 250));

        JLabel title = new JLabel("Oda Listesi", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        main.add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.add(top, BorderLayout.NORTH);
        center.add(sp, BorderLayout.CENTER);

        main.add(center, BorderLayout.CENTER);

        JButton closeBtn = new JButton("Kapat");
        closeBtn.addActionListener(e -> dispose());
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setOpaque(false);
        bottom.add(closeBtn);
        main.add(bottom, BorderLayout.SOUTH);

        setContentPane(main);

        // İlk tablo yükleme
        refreshTable();
    }

    private void refreshTable() {
        String selected = (String) filterBox.getSelectedItem();
        List<Room> rooms;
        if ("Boş Odalar".equals(selected)) {
            rooms = HotelData.getAvailableRooms();
        } else if ("Dolu Odalar".equals(selected)) {
            rooms = HotelData.getOccupiedRooms();
        } else {
            rooms = HotelData.getRooms();
        }

        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        for (Room r : rooms) {
            Object[] row = new Object[4];
            row[0] = r.getNumber();
            row[1] = r.getType();
            row[2] = r.getPrice();
            row[3] = r.isOccupied() ? "Dolu" : "Boş";
            model.addRow(row);
        }
    }
}
