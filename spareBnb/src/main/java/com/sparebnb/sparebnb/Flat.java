package com.sparebnb.sparebnb;

public class Flat extends Accommodation {
    private int numberOfRooms;

    public Flat(String name, String location, double pricePerNight, int numberOfRooms) {
        super(name, location, pricePerNight);
        this.numberOfRooms = numberOfRooms;
    }

    public int getNumberOfRooms() { return numberOfRooms; }

    @Override
    public void print() {
        System.out.println("=== FLAT ===");
        System.out.println("Name: " + getName());
        System.out.println("Location: " + getLocation());
        System.out.println("Price per night: $" + getPricePerNight());
        System.out.println("Rooms: " + numberOfRooms);
        System.out.println("Facilities:");
        for (Facility f : getFacilities()) {
            f.print();
        }
        System.out.println("--------------------");
    }
}