package com.hotel.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import com.hotel.data.HotelData;
import com.hotel.model.Customer;
import com.hotel.payment.PaymentRecord;

public class CustomerListFrame extends JDialog {

    private JTable table;
    private List<Customer> customers;

    public CustomerListFrame(JFrame owner) {
        super(owner, "Müşteri Listesi", true);
        setSize(750, 420);
        setLocationRelativeTo(owner);
        init();
    }

    private void init() {
        customers = HotelData.getCustomers();
        if (customers.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Henüz kayıtlı müşteri yok.",
                    "Bilgi",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
            return;
        }

        String[] cols = {"ID", "Ad Soyad", "Telefon", "Oda No", "Durum", "Ödeme Durumu"};
        Object[][] data = buildTableData();

        DefaultTableModel model = new DefaultTableModel(data, cols) {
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
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createTitledBorder("Kayıtlı Müşteriler"));

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        main.setBackground(new Color(235, 242, 250));

        JLabel title = new JLabel("Müşteri Listesi", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        main.add(title, BorderLayout.NORTH);
        main.add(sp, BorderLayout.CENTER);

        // Alt buton paneli
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setOpaque(false);

        JButton historyBtn = new JButton("Ödeme Geçmişi");
        historyBtn.addActionListener(e -> openPaymentHistoryForSelected());

        JButton checkoutBtn = new JButton("Check-out");
        checkoutBtn.addActionListener(e -> checkoutSelectedCustomer());

        JButton closeBtn = new JButton("Kapat");
        closeBtn.addActionListener(e -> dispose());

        bottom.add(historyBtn);
        bottom.add(checkoutBtn);
        bottom.add(closeBtn);

        main.add(bottom, BorderLayout.SOUTH);

        setContentPane(main);
    }

    private Object[][] buildTableData() {
        String[] cols = {"ID", "Ad Soyad", "Telefon", "Oda No", "Durum", "Ödeme Durumu"};
        Object[][] data = new Object[customers.size()][cols.length];
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            data[i][0] = c.getId();
            data[i][1] = c.getName();
            data[i][2] = c.getPhone();
            data[i][3] = (c.getRoom() != null) ? c.getRoom().getNumber() : "-";

            // Durum ve ödeme bilgisi
            data[i][4] = c.isCheckedOut() ? "Check-out" : "Konaklıyor";
            data[i][5] = c.isPaid() ? "Alındı" : "Bekliyor";
        }
        return data;
    }

    private Customer getSelectedCustomer() {
        int row = table.getSelectedRow();
        if (row < 0 || row >= customers.size()) {
            return null;
        }
        return customers.get(row);
    }

    private void openPaymentHistoryForSelected() {
        Customer selected = getSelectedCustomer();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Lütfen bir müşteri seçin.", "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }
        new PaymentHistoryFrame((JFrame) getOwner(), selected).setVisible(true);
    }

    private void checkoutSelectedCustomer() {
        Customer selected = getSelectedCustomer();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Lütfen bir müşteri seçin.", "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<PaymentRecord> prs = HotelData.getPaymentsForCustomer(selected);
        if (prs.isEmpty()) {
            int choice = JOptionPane.showConfirmDialog(this,
                    "Bu müşteriden hiç ödeme alınmamış. Yine de check-out yapılsın mı?",
                    "Onay",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            if (choice != JOptionPane.YES_OPTION) {
                return;
            }
        }

        boolean removed = HotelData.checkoutCustomer(selected);
        if (removed) {
            JOptionPane.showMessageDialog(this,
                    "Müşteri çıkışı yapıldı ve oda boşaltıldı.",
                    "Bilgi",
                    JOptionPane.INFORMATION_MESSAGE);
            // tabloyu güncelle
            customers = HotelData.getCustomers();
            if (customers.isEmpty()) {
                dispose();
                return;
            }
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            Object[][] newData = buildTableData();
            model.setRowCount(0);
            for (Object[] row : newData) {
                model.addRow(row);
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Müşteri çıkışı yapılamadı.",
                    "Hata",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}