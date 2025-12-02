package com.hotel.payment;

// Basit ödeme arayüzü: nakit ve kredi kartı gibi yöntemler için ortak sözleşme
public interface PaymentMethod {
    /**
     * amount: ödenecek tutar
     * return: ödeme başarılıysa true, değilse false
     */
    boolean pay(double amount);

    /**
     * Ödemenin açıklama metni (nakit mi kart mı vs.)
     */
    String getDescription();
}
