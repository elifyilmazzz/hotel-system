package com.hotel.payment;

// Kredi kartı ile TEK ÇEKİM ödeme - taksit desteği yoktur
public class CreditCardPayment implements PaymentMethod {

    private String cardHolderName;
    private String cardNumber;
    private String expiryMonth;
    private String expiryYear;
    private String cvv;

    public CreditCardPayment(String cardHolderName,
                             String cardNumber,
                             String expiryMonth,
                             String expiryYear,
                             String cvv) {
        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        this.expiryMonth = expiryMonth;
        this.expiryYear = expiryYear;
        this.cvv = cvv;
    }

    @Override
    public boolean pay(double amount) {
        String digits = cardNumber == null ? "" : cardNumber.replaceAll("\\s+", "");
        if (digits.length() < 12) {
            System.out.println("Kart numarası hatalı!");
            return false;
        }
        if (cvv == null || cvv.length() != 3) {
            System.out.println("CVV hatalı!");
            return false;
        }
        // Gerçek banka entegrasyonu yok, sadece örnek
        System.out.println("Kredi kartı ile tek çekim ödeme alındı: " + amount + " ₺");
        return true;
    }

    @Override
    public String getDescription() {
        return "Kredi kartı ile tek çekim ödeme (" + maskCardNumber() + ")";
    }

    private String maskCardNumber() {
        if (cardNumber == null) return "";
        String digits = cardNumber.replaceAll("\\s+", "");
        if (digits.length() <= 4) return digits;
        String last4 = digits.substring(digits.length() - 4);
        return "**** **** **** " + last4;
    }
}
