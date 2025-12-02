package com.hotel.ui;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import com.hotel.data.HotelData;
import com.hotel.model.Customer;
import com.hotel.payment.PaymentMethod;
import com.hotel.payment.CashPayment;
import com.hotel.payment.CreditCardPayment;
import com.hotel.payment.PaymentRecord;

// Müşteri seçip tutar girerek nakit veya kredi kartı ile ödeme alma ekranı
public class PaymentForm extends JDialog {

    private JComboBox<String> customerBox;
    private JTextField amountField;

    private JRadioButton cashRadio;
    private JRadioButton cardRadio;

    private JTextField cardNameField;
    private JTextField cardNumberField;
    private JTextField expiryMonthField;
    private JTextField expiryYearField;
    private JTextField cvvField;

    private List<Customer> customers;

    public PaymentForm(JFrame owner) {
        super(owner, "Ödeme Al", true);
        setSize(450, 350);
        setLocationRelativeTo(owner);
        init();
    }

    private void init() {
        customers = HotelData.getCustomers();
        if (customers.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Henüz kayıtlı müşteri yok. Önce müşteri ekleyin.",
                    "Bilgi",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
            return;
        }

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(new Color(230, 240, 250));
        JPanel form = new JPanel(new GridLayout(0, 2, 5, 5));
        form.setOpaque(false);

        // Müşteri seçimi
        form.add(new JLabel("Müşteri:"));
        String[] customerNames = new String[customers.size()];
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            customerNames[i] = "#" + c.getId() + " - " + c.getName();
        }
        customerBox = new JComboBox<>(customerNames);
        customerBox.addActionListener(e -> updateAmountFromSelectedCustomer());
        form.add(customerBox);

        // Tutar
        form.add(new JLabel("Tutar (₺):"));
        amountField = new JTextField();
        form.add(amountField);

        // Ödeme tipi
        form.add(new JLabel("Ödeme Tipi:"));
        JPanel payTypePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cashRadio = new JRadioButton("Nakit", true);
        cardRadio = new JRadioButton("Kredi Kartı");
        ButtonGroup bg = new ButtonGroup();
        bg.add(cashRadio);
        bg.add(cardRadio);
        payTypePanel.add(cashRadio);
        payTypePanel.add(cardRadio);
        form.add(payTypePanel);

        // Kart bilgileri
        form.add(new JLabel("Kart Üzerindeki İsim:"));
        cardNameField = new JTextField();
        form.add(cardNameField);

        form.add(new JLabel("Kart Numarası:"));
        cardNumberField = new JTextField();
        form.add(cardNumberField);

        form.add(new JLabel("Son Kullanma (Ay/Yıl):"));
        JPanel expiryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        expiryMonthField = new JTextField(2);
        expiryYearField = new JTextField(2);
        expiryPanel.add(expiryMonthField);
        expiryPanel.add(new JLabel("/"));
        expiryPanel.add(expiryYearField);
        form.add(expiryPanel);

        form.add(new JLabel("CVV:"));
        cvvField = new JTextField(3);
        form.add(cvvField);

        main.add(form, BorderLayout.CENTER);

        // Kart alanlarını nakit seçiliyken pasif yapalım
        updateCardFieldsEnabled();
        cashRadio.addActionListener(e -> updateCardFieldsEnabled());
        cardRadio.addActionListener(e -> updateCardFieldsEnabled());

        // Butonlar
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton payBtn = new JButton("Ödemeyi Tamamla");
        JButton cancelBtn = new JButton("İptal");

        payBtn.addActionListener(e -> onPay());
        cancelBtn.addActionListener(e -> dispose());

        buttons.add(payBtn);
        buttons.add(cancelBtn);

        main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        main.add(buttons, BorderLayout.SOUTH);

        // İlk müşteri için varsayılan tutarı doldur
        updateAmountFromSelectedCustomer();

        setContentPane(main);
    }

    private void updateCardFieldsEnabled() {
        boolean cardSelected = cardRadio.isSelected();
        cardNameField.setEnabled(cardSelected);
        cardNumberField.setEnabled(cardSelected);
        expiryMonthField.setEnabled(cardSelected);
        expiryYearField.setEnabled(cardSelected);
        cvvField.setEnabled(cardSelected);
    }

private void updateAmountFromSelectedCustomer() {
    if (customerBox == null || customers == null || customers.isEmpty()) {
        return;
    }
    int idx = customerBox.getSelectedIndex();
    if (idx < 0 || idx >= customers.size()) {
        return;
    }
    Customer c = customers.get(idx);
    if (c != null && c.getRoom() != null) {
        amountField.setText(String.valueOf(c.getRoom().getPrice()));
    }
}

    private void onPay() {
        int idx = customerBox.getSelectedIndex();
        if (idx < 0 || idx >= customers.size()) {
            JOptionPane.showMessageDialog(this, "Lütfen bir müşteri seçin.", "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Customer customer = customers.get(idx);

        double amount;
        try {
            amount = Double.parseDouble(amountField.getText().trim());
            if (amount <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Lütfen geçerli bir tutar girin.", "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }

        PaymentMethod method;
        if (cashRadio.isSelected()) {
            method = new CashPayment();
        } else {
            String holder = cardNameField.getText().trim();
            String number = cardNumberField.getText().trim();
            String month = expiryMonthField.getText().trim();
            String year = expiryYearField.getText().trim();
            String cvv = cvvField.getText().trim();

            method = new CreditCardPayment(holder, number, month, year, cvv);
        }

        PaymentRecord record = HotelData.createPayment(customer, amount, method);
        if (record == null) {
            JOptionPane.showMessageDialog(this, "Ödeme alınamadı. Kart bilgileriniz hatalı olabilir.", "Hata", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Ödeme alındı:\n" + record.getSummary(),
                    "Başarılı",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        }
    }
}
