package com.hotel.payment;

import java.util.Date;

import com.hotel.model.Customer;
import com.hotel.model.Identifiable;
import com.hotel.model.Describable;

// Ödeme kaydı - müşteri, tutar, yöntem ve tarih bilgisini saklar
public class PaymentRecord implements Identifiable, Describable {

    private static int NEXT_ID = 1;

    private int id;
    private Customer customer;
    private double amount;
    private PaymentMethod method;
    private Date dateTime;

    public PaymentRecord(Customer customer, double amount, PaymentMethod method) {
        this.id = NEXT_ID++;
        this.customer = customer;
        this.amount = amount;
        this.method = method;
        this.dateTime = new Date();
    }

    @Override
    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public Date getDateTime() {
        return dateTime;
    }

    @Override
    public String getSummary() {
        return "[" + id + "] " +
               customer.getName() + " - " +
               amount + " ₺ - " +
               method.getDescription() + " - " +
               dateTime;
    }
}
