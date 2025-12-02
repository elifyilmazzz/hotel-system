package com.hotel.data;

import java.util.*;
import java.util.function.Predicate;
import com.hotel.model.*;
import com.hotel.payment.*;

public class HotelData {
    // Generic collection examples: List and Map
    private static final List<Customer> CUSTOMERS = new ArrayList<>();
    private static final List<Room> ROOMS = new ArrayList<>();
    private static final Map<Integer, Room> ROOM_MAP = new HashMap<>();
    private static final List<PaymentRecord> PAYMENTS = new ArrayList<>();

    static {
        // rooms are added through helper to keep both List and Map in sync
        addRoom(new Room(101, "Single", 120.0, false));
        addRoom(new Room(102, "Double", 180.0, false));
        addRoom(new Room(103, "Suite", 350.0, false));
        addRoom(new Room(201, "Single", 120.0, false));
        addRoom(new Room(202, "Double", 180.0, false));
        addRoom(new Room(203, "Suite", 350.0, false));
    }

    private static void addRoom(Room room) {
        ROOMS.add(room);
        ROOM_MAP.put(room.getNumber(), room);
    }

    public static void addCustomer(Customer c) {
        CUSTOMERS.add(c);
    }

    public static List<Customer> getCustomers() {
        return Collections.unmodifiableList(CUSTOMERS);
    }

    public static List<Room> getRooms() {
        return Collections.unmodifiableList(ROOMS);
    }

    public static Room getRoomByNumber(int number) {
        return ROOM_MAP.get(number);
    }

    public static List<Room> getAvailableRooms() {
        // Generic method + lambda usage
        return filter(ROOMS, r -> !r.isOccupied());
    }

    public static List<Room> getOccupiedRooms() {
    return filter(ROOMS, r -> r.isOccupied());
}


    // Generic method that can work with any type using Predicate and lambda expressions
    public static <T> List<T> filter(List<T> source, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : source) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }


// Ödeme oluşturmak için yardımcı metot
// paymentMethod: CashPayment veya CreditCardPayment gibi PaymentMethod implementasyonları
public static PaymentRecord createPayment(Customer customer,
                                          double amount,
                                          PaymentMethod paymentMethod) {
    boolean success = paymentMethod.pay(amount);
    if (!success) {
        System.out.println("Ödeme başarısız.");
        return null;
    }
    PaymentRecord record = new PaymentRecord(customer, amount, paymentMethod);
    PAYMENTS.add(record);
    return record;
}

// Belirli bir müşterinin ödemelerini döndürür
// Müşteri check-out işlemi: müşteri kayıttan çıkarılmaz, oda boşaltılır ve ödeme bilgisi güncellenir
public static boolean checkoutCustomer(Customer customer) {
    if (customer == null) {
        return false;
    }

    // Odayı boşalt
    Room room = customer.getRoom();
    if (room != null) {
        room.setOccupied(false);
        Room mapped = ROOM_MAP.get(room.getNumber());
        if (mapped != null && mapped != room) {
            mapped.setOccupied(false);
        }
    }

    // Ödeme ve durum bilgilerini güncelle (B seçeneği: otomatik ödeme alındı varsayıyoruz)
    customer.setPaid(true);
    customer.setCheckedOut(true);

    // İsteğe bağlı: ödeme kaydı oluştur (oda fiyatını kullanıyoruz, oda yoksa 0)
    double amount = (room != null) ? room.getPrice() : 0.0;
    createPayment(customer, amount, new CashPayment());

    return true;
}

public static List<PaymentRecord> getPaymentsForCustomer(Customer customer) {
    return filter(PAYMENTS, p -> p.getCustomer().equals(customer));
}

// Tüm ödemeleri döndürür (sadece okunabilir liste)
public static List<PaymentRecord> getAllPayments() {
    return Collections.unmodifiableList(PAYMENTS);
}

    // Method that demonstrates interface based polymorphism
    public static void printCustomerSummaries() {
        for (Describable d : CUSTOMERS) {
            System.out.println(d.getSummary());
        }
    }
}