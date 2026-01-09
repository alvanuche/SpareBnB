package com.sparebnb.sparebnb;

import java.util.ArrayList;
import java.util.List;

public abstract class Accommodation {
    private String name;
    private String location;
    private double pricePerNight;
    private List<Facility> facilities;
    private boolean isAvailable; // ✅ TASK TWO ADDITION

    public Accommodation(String name, String location, double pricePerNight) {
        this.name = name;
        this.location = location;
        this.pricePerNight = pricePerNight;
        this.facilities = new ArrayList<>();
        this.isAvailable = true; // ✅ TASK TWO ADDITION - Start as available
    }

    // ✅ TASK TWO ADDITIONS - Booking methods
    public boolean book() {
        if (isAvailable) {
            isAvailable = false;
            return true;
        }
        return false;
    }

    public boolean release() {
        if (!isAvailable) {
            isAvailable = true;
            return true;
        }
        return false;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getStatus() {
        return isAvailable ? "AVAILABLE" : "BOOKED";
    }

    // Existing getters remain the same
    public String getName() { return name; }
    public String getLocation() { return location; }
    public double getPricePerNight() { return pricePerNight; }
    public List<Facility> getFacilities() { return facilities; }

    public void addFacility(Facility facility) {
        facilities.add(facility);
    }

    public abstract void print();
}