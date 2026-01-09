package com.sparebnb.sparebnb;

public class Hotel extends Accommodation {
    private int starRating;

    public Hotel(String name, String location, double pricePerNight, int starRating) {
        super(name, location, pricePerNight);
        this.starRating = starRating;
    }

    public int getStarRating() { return starRating; }

    @Override
    public void print() {
        System.out.println("=== HOTEL ===");
        System.out.println("Name: " + getName());
        System.out.println("Location: " + getLocation());
        System.out.println("Price per night: $" + getPricePerNight());
        System.out.println("Star Rating: " + starRating + " stars");
        System.out.println("Facilities:");
        if (getFacilities().isEmpty()) {
            System.out.println("- No facilities listed");
        } else {
            for (Facility f : getFacilities()) {
                f.print();
            }
        }
        System.out.println("--------------------");
    }
}
