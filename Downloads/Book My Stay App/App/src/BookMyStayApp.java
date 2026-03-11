/**
 * UseCase5BookingRequestQueue
 *
 * This version demonstrates booking request intake using a FIFO queue.
 * Requests are collected but inventory is not modified at this stage.
 *
 * Version: 5.0
 * Author: YourName
 */

import java.util.*;

// Reservation represents a guest's booking request
class Reservation {
    private String guestName;
    private String roomType;
    private int nights;

    public Reservation(String guestName, String roomType, int nights) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.nights = nights;
    }

    public String getGuestName() { return guestName; }
    public String getRoomType() { return roomType; }
    public int getNights() { return nights; }

    public void displayRequest() {
        System.out.println("Guest: " + guestName);
        System.out.println("Requested Room: " + roomType);
        System.out.println("Nights: " + nights + "\n");
    }
}

// Main Application
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v5.0 ===\n");

        // Initialize a queue to hold booking requests
        Queue<Reservation> bookingQueue = new LinkedList<>();

        // Simulate incoming requests
        bookingQueue.add(new Reservation("Alice", "Single Room", 2));
        bookingQueue.add(new Reservation("Bob", "Suite Room", 3));
        bookingQueue.add(new Reservation("Charlie", "Double Room", 1));
        bookingQueue.add(new Reservation("Diana", "Single Room", 1));

        // Display queued requests in order
        System.out.println("Booking Requests Queue (FIFO):\n");
        for (Reservation res : bookingQueue) {
            res.displayRequest();
        }

        System.out.println("All requests are queued. Inventory remains unchanged.");
    }
}