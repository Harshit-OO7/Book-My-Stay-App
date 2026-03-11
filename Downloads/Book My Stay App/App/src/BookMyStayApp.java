/**
 * BookMyStayApp
 *
 * This version introduces centralized room inventory management using HashMap.
 * Room availability is no longer scattered across variables, ensuring consistent updates.
 *
 * Version: 3.1
 * Author: YourName
 */

import java.util.*;

// Abstract Room class
abstract class Room {
    private String roomType;
    private int beds;
    private double size;
    private double price;

    public Room(String roomType, int beds, double size, double price) {
        this.roomType = roomType;
        this.beds = beds;
        this.size = size;
        this.price = price;
    }

    public String getRoomType() { return roomType; }
    public int getBeds() { return beds; }
    public double getSize() { return size; }
    public double getPrice() { return price; }

    public void displayDetails() {
        System.out.println("Room Type: " + roomType);
        System.out.println("Beds: " + beds);
        System.out.println("Size: " + size + " sqm");
        System.out.println("Price per night: $" + price);
    }
}

// Concrete room types
class SingleRoom extends Room {
    public SingleRoom() { super("Single Room", 1, 15.0, 50.0); }
}

class DoubleRoom extends Room {
    public DoubleRoom() { super("Double Room", 2, 25.0, 80.0); }
}

class SuiteRoom extends Room {
    public SuiteRoom() { super("Suite Room", 3, 50.0, 150.0); }
}

// Centralized Room Inventory
class RoomInventory {
    private Map<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
    }

    // Register a room type with initial availability
    public void registerRoom(Room room, int count) {
        inventory.put(room.getRoomType(), count);
    }

    // Retrieve availability for a room type
    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    // Update availability (e.g., after booking)
    public void updateAvailability(String roomType, int delta) {
        inventory.put(roomType, getAvailability(roomType) + delta);
    }

    // Display current inventory
    public void displayInventory() {
        System.out.println("\n=== Current Room Inventory ===");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " available");
        }
        System.out.println();
    }
}

// Main Application
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v3.1 ===\n");

        // Create room objects
        Room single = new SingleRoom();
        Room doubleR = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Initialize centralized inventory
        RoomInventory inventory = new RoomInventory();
        inventory.registerRoom(single, 5);
        inventory.registerRoom(doubleR, 3);
        inventory.registerRoom(suite, 2);

        // Display room details and availability
        single.displayDetails();
        System.out.println("Available: " + inventory.getAvailability(single.getRoomType()) + "\n");

        doubleR.displayDetails();
        System.out.println("Available: " + inventory.getAvailability(doubleR.getRoomType()) + "\n");

        suite.displayDetails();
        System.out.println("Available: " + inventory.getAvailability(suite.getRoomType()) + "\n");

        // Simulate booking: 1 Single Room booked
        inventory.updateAvailability(single.getRoomType(), -1);

        // Display updated inventory
        inventory.displayInventory();

        System.out.println("Application terminated.");
    }
}