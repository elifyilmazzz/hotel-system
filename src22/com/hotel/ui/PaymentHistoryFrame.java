package com.hotel.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import com.hotel.data.HotelData;
import com.hotel.model.Customer;
import com.hotel.payment.PaymentRecord;

// Belirli bir müşterinin (veya tüm müşterilerin) ödeme geçmişini gösteren pencere
public class PaymentHistoryFrame extends JDialog {

    private JTable table;
    private JLabel totalLabel;
    private List<PaymentRecord> payments;

    public PaymentHistoryFrame(JFrame owner, Customer customer) {
        super(owner, "Ödeme Geçmişi", true);
        setSize(600, 400);
        setLocationRelativeTo(owner);
        init(customer);
    }

    private void init(Customer customer) {
        if (customer != null) {
            payments = HotelData.getPaymentsForCustomer(customer);
        } else {
            payments = HotelData.getAllPayments();
        }

        String titleText = (customer == null)
                ? "Tüm Müşterilerin Ödeme Geçmişi"
                : "Ödeme Geçmişi - " + customer.getName();

        String[] cols = {"ID", "Müşteri", "Tarih", "Tutar (₺)", "Yöntem"};
        Object[][] data = new Object[payments.size()][cols.length];
        double total = 0.0;

        for (int i = 0; i < payments.size(); i++) {
            PaymentRecord r = payments.get(i);
            data[i][0] = r.getId();
            data[i][1] = r.getCustomer().getName();
            data[i][2] = r.getDateTime();
            data[i][3] = r.getAmount();
            data[i][4] = r.getMethod().getDescription();
            total += r.getAmount();
        }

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
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createTitledBorder("Ödeme Kayıtları"));

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        main.setBackground(new Color(235, 242, 250));

        JLabel title = new JLabel(titleText, SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        main.add(title, BorderLayout.NORTH);
        main.add(sp, BorderLayout.CENTER);

        totalLabel = new JLabel("Toplam Ödeme: " + total + " ₺");
        totalLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(totalLabel, BorderLayout.EAST);

        JButton closeBtn = new JButton("Kapat");
        closeBtn.addActionListener(e -> dispose());
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.setOpaque(false);
        btnPanel.add(closeBtn);
        bottom.add(btnPanel, BorderLayout.WEST);

        main.add(bottom, BorderLayout.SOUTH);

        setContentPane(main);
    }
}
