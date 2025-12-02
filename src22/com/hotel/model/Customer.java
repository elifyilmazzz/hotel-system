package com.hotel.model;

// Inheritance: Customer extends abstract Person
// Interface usage & polymorphism: Customer implements Identifiable and Describable
public class Customer extends Person implements Identifiable, Describable {
    private static int NEXT_ID = 1;
    private final int id;
    private final Room room;

    // ödeme ve durum bilgileri
    private boolean paid;        // ödeme alındı mı
    private boolean checkedOut;  // müşteri otelden ayrıldı mı

    public Customer(String name, String phone, Room room) {
        super(name, phone);
        this.id = NEXT_ID++;
        this.room = room;
        this.paid = false;
        this.checkedOut = false;
    }

    @Override
    public int getId() {
        return id;
    }

    public Room getRoom() {
        return room;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public boolean isCheckedOut() {
        return checkedOut;
    }

    public void setCheckedOut(boolean checkedOut) {
        this.checkedOut = checkedOut;
    }

    @Override
    public String getSummary() {
        String roomInfo = (room != null) ? ("Oda " + room.getNumber()) : "Oda yok";
        String status = checkedOut ? " (Check-out yapıldı)" : " (Konaklıyor)";
        String payment = paid ? ", Ödeme: Alındı" : ", Ödeme: Bekliyor";
        return "Müşteri #" + id + " - " + getName() + " (" + getPhone() + "), " + roomInfo + status + payment;
    }
}
