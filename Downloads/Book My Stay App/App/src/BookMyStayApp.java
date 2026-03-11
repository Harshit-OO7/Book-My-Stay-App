/**
 * UseCase6RoomAllocationService
 *
 * This version demonstrates reservation confirmation and safe room allocation.
 * Rooms are allocated uniquely and inventory is updated immediately.
 *
 * Version: 6.0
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
class SingleRoom extends Room { public SingleRoom() { super("Single Room",1,15.0,50.0); } }
class DoubleRoom extends Room { public DoubleRoom() { super("Double Room",2,25.0,80.0); } }
class SuiteRoom extends Room { public SuiteRoom() { super("Suite Room",3,50.0,150.0); } }

// Centralized Room Inventory (with update)
class InventoryService {
    private Map<String,Integer> inventory;
    private Map<String, Set<String>> allocatedRooms;

    public InventoryService() {
        inventory = new HashMap<>();
        allocatedRooms = new HashMap<>();
    }

    public void registerRoom(Room room, int count) {
        inventory.put(room.getRoomType(), count);
        allocatedRooms.put(room.getRoomType(), new HashSet<>());
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType,0);
    }

    public boolean allocateRoom(String roomType) {
        int available = getAvailability(roomType);
        if (available <= 0) return false;

        // Generate unique room ID
        String roomID;
        Set<String> allocatedSet = allocatedRooms.get(roomType);
        do {
            roomID = roomType.substring(0,2).toUpperCase() + "-" + (new Random().nextInt(900)+100);
        } while (allocatedSet.contains(roomID));

        // Allocate
        allocatedSet.add(roomID);
        inventory.put(roomType, available - 1);

        System.out.println("Reservation Confirmed: " + roomType + " assigned Room ID: " + roomID);
        return true;
    }

    public void displayInventory() {
        System.out.println("\n=== Current Inventory ===");
        for (String type : inventory.keySet()) {
            System.out.println(type + ": " + inventory.get(type) + " available, Allocated IDs: " + allocatedRooms.get(type));
        }
        System.out.println();
    }
}

// Reservation request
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
        System.out.println("Guest: " + guestName + ", Requested Room: " + roomType + ", Nights: " + nights);
    }
}

// Booking Service (FIFO processing)
class BookingService {
    private InventoryService inventory;
    private Queue<Reservation> bookingQueue;

    public BookingService(InventoryService inventory, Queue<Reservation> queue) {
        this.inventory = inventory;
        this.bookingQueue = queue;
    }

    public void processBookings() {
        System.out.println("=== Processing Booking Requests ===\n");
        while (!bookingQueue.isEmpty()) {
            Reservation res = bookingQueue.poll();
            System.out.println("Processing request for guest: " + res.getGuestName());
            boolean success = inventory.allocateRoom(res.getRoomType());
            if (!success) {
                System.out.println("Sorry, " + res.getRoomType() + " is unavailable for " + res.getGuestName() + "\n");
            } else {
                System.out.println();
            }
        }
    }
}

// Main Application
public class BookMyStayApp{

    public static void main(String[] args) {
        System.out.println("=== Book My Stay App v6.0 ===\n");

        // Create rooms
        Room single = new SingleRoom();
        Room doubleR = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Initialize inventory
        InventoryService inventory = new InventoryService();
        inventory.registerRoom(single, 2);
        inventory.registerRoom(doubleR, 1);
        inventory.registerRoom(suite, 1);

        // Queue booking requests
        Queue<Reservation> bookingQueue = new LinkedList<>();
        bookingQueue.add(new Reservation("Alice","Single Room",2));
        bookingQueue.add(new Reservation("Bob","Suite Room",3));
        bookingQueue.add(new Reservation("Charlie","Single Room",1));
        bookingQueue.add(new Reservation("Diana","Double Room",2));
        bookingQueue.add(new Reservation("Eve","Double Room",1));

        // Process bookings
        BookingService bookingService = new BookingService(inventory, bookingQueue);
        bookingService.processBookings();

        // Display final inventory
        inventory.displayInventory();

        System.out.println("All bookings processed.");
    }
}