package com.hotel.model;

// Base class for all people in the system
public abstract class Person {
    private final String name;
    private final String phone;

    protected Person(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    // Polymorphic method that can be overridden if needed
    public String getContactInfo() {
        return name + " (" + phone + ")";
    }
}
