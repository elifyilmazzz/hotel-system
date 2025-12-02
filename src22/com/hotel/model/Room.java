package com.hotel.model;

public class Room {
    private int number;
    private String type;
    private double price;
    private boolean occupied;
    public Room(int number, String type, double price, boolean occupied) {
        this.number = number;
        this.type = type;
        this.price = price;
        this.occupied = occupied;
    }
    public int getNumber(){ return number; }
    public String getType(){ return type; }
    public double getPrice(){ return price; }
    public boolean isOccupied(){ return occupied; }
    public void setOccupied(boolean b){ occupied = b; }
}
