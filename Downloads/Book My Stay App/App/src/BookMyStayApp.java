/**
 * UseCase4RoomSearch
 *
 * This version demonstrates room search and availability check in a read-only manner.
 * Guests can view room details and only see rooms with availability > 0.
 *
 * Version: 4.1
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

    public RoomInventory() { inventory = new HashMap<>(); }

    public void registerRoom(Room room, int count) {
        inventory.put(room.getRoomType(), count);
    }

    // Read-only access
    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    // Inventory update (not used in search)
    public void updateAvailability(String roomType, int delta) {
        inventory.put(roomType, getAvailability(roomType) + delta);
    }

    public Map<String, Integer> getInventorySnapshot() {
        return new HashMap<>(inventory); // defensive copy
    }
}

// Search Service (Read-Only)
class SearchService {
    private RoomInventory inventory;
    private List<Room> rooms;

    public SearchService(RoomInventory inventory, List<Room> rooms) {
        this.inventory = inventory;
        this.rooms = rooms;
    }

    public void displayAvailableRooms() {
        System.out.println("=== Available Rooms ===");
        boolean anyAvailable = false;

        for (Room room : rooms) {
            int available = inventory.getAvailability(room.getRoomType());
            if (available > 0) {
                room.displayDetails();
                System.out.println("Available: " + available + "\n");
                anyAvailable = true;
            }
        }

        if (!anyAvailable) {
            System.out.println("No rooms available at the moment.\n");
        }
    }
}

// Main Application
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v4.1 ===\n");

        // Initialize room objects
        Room single = new SingleRoom();
        Room doubleR = new DoubleRoom();
        Room suite = new SuiteRoom();

        List<Room> rooms = Arrays.asList(single, doubleR, suite);

        // Initialize centralized inventory
        RoomInventory inventory = new RoomInventory();
        inventory.registerRoom(single, 5);
        inventory.registerRoom(doubleR, 0); // unavailable
        inventory.registerRoom(suite, 2);

        // Search Service (read-only)
        SearchService searchService = new SearchService(inventory, rooms);

        // Guest performs a search
        searchService.displayAvailableRooms();

        System.out.println("Search completed. Inventory state unchanged.");
    }
}