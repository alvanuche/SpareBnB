package com.sparebnb.sparebnb;

public class LuxuryVilla extends Accommodation {
    private boolean hasPrivatePool;

    public LuxuryVilla(String name, String location, double pricePerNight, boolean hasPrivatePool) {
        super(name, location, pricePerNight);
        this.hasPrivatePool = hasPrivatePool;
    }

    public boolean hasPrivatePool() { return hasPrivatePool; }

    @Override
    public void print() {
        System.out.println("=== LUXURY VILLA ===");
        System.out.println("Name: " + getName());
        System.out.println("Location: " + getLocation());
        System.out.println("Price per night: $" + getPricePerNight());
        System.out.println("Private Pool: " + (hasPrivatePool ? "Yes" : "No"));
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
