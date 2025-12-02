package com.hotel.payment;

// Nakit ödeme implementasyonu - her zaman tek seferde ödeme kabul eder
public class CashPayment implements PaymentMethod {

    private double paidAmount;

    @Override
    public boolean pay(double amount) {
        this.paidAmount = amount;
        // Nakit ödemede ekstra kontrol yok, direkt kabul ediyoruz
        return true;
    }

    @Override
    public String getDescription() {
        return "Nakit ödeme, tutar: " + paidAmount + " ₺";
    }

    public double getPaidAmount() {
        return paidAmount;
    }
}
