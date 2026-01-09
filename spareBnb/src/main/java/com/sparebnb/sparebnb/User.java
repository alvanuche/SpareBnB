package com.sparebnb.sparebnb;

public class User {
    private int userId;
    private String name;
    private String email;
    private int loyaltyPoints; // ✅ TASK TWO ADDITION

    public User(int userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.loyaltyPoints = 0; //  TASK TWO ADDITION - Start with 0 points
    }

    //  TASK TWO ADDITIONS - Booking methods
    public boolean bookAccommodation(Accommodation accommodation) {
        BookingSystem bookingSystem = BookingSystem.getInstance();
        boolean success = bookingSystem.makeBooking(accommodation.getName(), this);

        if (success && accommodation.book()) {
            addLoyaltyPoints(10); // Reward loyalty points
            System.out.println(" " + name + " successfully booked " + accommodation.getName() + "!");
            System.out.println(" +10 loyalty points added! Total: " + loyaltyPoints);
            return true;
        } else {
            System.out.println(" Sorry " + name + ", " + accommodation.getName() + " is already booked.");
            return false;
        }
    }

    public boolean releaseAccommodation(Accommodation accommodation) {
        BookingSystem bookingSystem = BookingSystem.getInstance();
        boolean success = bookingSystem.releaseBooking(accommodation.getName());

        if (success && accommodation.release()) {
            System.out.println(" " + name + " released booking for " + accommodation.getName());
            return true;
        }
        return false;
    }

    public void addLoyaltyPoints(int points) {
        this.loyaltyPoints += points;
    }

    // Existing methods
    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getLoyaltyPoints() { return loyaltyPoints; } //  NEW GETTER

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }

    public void makeBooking() {
        System.out.println(name + " made a booking.");
    }

    public void cancelBooking() {
        System.out.println(name + " cancelled a booking.");
    }

    public void viewBooking() {
        System.out.println(name + " is viewing their bookings.");
    }

    public void print() {
        System.out.println("User: " + name + " | Email: " + email + " | ID: " + userId + " | Loyalty Points: " + loyaltyPoints);
    }
}