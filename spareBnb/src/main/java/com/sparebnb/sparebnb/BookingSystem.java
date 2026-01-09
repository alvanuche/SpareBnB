package com.sparebnb.sparebnb;

import java.util.HashMap;
import java.util.Map;

/**
 * Singleton Pattern: Ensures only one instance of BookingSystem exists
 * Manages all bookings centrally
 */
public class BookingSystem {
    private static BookingSystem instance;
    private Map<String, User> bookings; // accommodation name -> User

    private BookingSystem() {
        this.bookings = new HashMap<>();
    }

    public static BookingSystem getInstance() {
        if (instance == null) {
            instance = new BookingSystem();
        }
        return instance;
    }

    public boolean makeBooking(String accommodationName, User user) {
        if (!bookings.containsKey(accommodationName)) {
            bookings.put(accommodationName, user);
            return true;
        }
        return false;
    }

    public boolean releaseBooking(String accommodationName) {
        if (bookings.containsKey(accommodationName)) {
            bookings.remove(accommodationName);
            return true;
        }
        return false;
    }

    public User getBookingUser(String accommodationName) {
        return bookings.get(accommodationName);
    }

    public boolean isBooked(String accommodationName) {
        return bookings.containsKey(accommodationName);
    }

    public void printAllBookings() {
        System.out.println("\n=== ALL CURRENT BOOKINGS ===");
        if (bookings.isEmpty()) {
            System.out.println("No current bookings.");
        } else {
            for (Map.Entry<String, User> entry : bookings.entrySet()) {
                System.out.println("Accommodation: " + entry.getKey() + " -> Booked by: " + entry.getValue().getName());
            }
        }
        System.out.println("============================\n");
    }
}
