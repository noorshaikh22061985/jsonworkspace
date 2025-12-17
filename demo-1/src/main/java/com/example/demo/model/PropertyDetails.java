package com.example.demo.model;

public class PropertyDetails {
    private String location;
    private int rooms;
    private double price;

    public PropertyDetails(String location, int rooms, double price) {
        this.location = location;
        this.rooms = rooms;
        this.price = price;
    }

    public String getLocation() { return location; }
    public int getRooms() { return rooms; }
    public double getPrice() { return price; }
}
