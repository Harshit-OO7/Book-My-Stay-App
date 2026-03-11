/**
 * BookMyStayApp
 *
 * This class demonstrates basic room types and static availability in the Hotel Booking System.
 * It introduces object-oriented concepts such as abstract classes, inheritance, polymorphism,
 * and encapsulation.
 *
 * Version: 2.1
 * Author: YourName
 */

abstract class Room {
    private String roomType;
    private int beds;
    private double size; // in square meters
    private double price; // per night

    // Constructor
    public Room(String roomType, int beds, double size, double price) {
        this.roomType = roomType;
        this.beds = beds;
        this.size = size;
        this.price = price;
    }

    // Getter methods (Encapsulation)
    public String getRoomType() { return roomType; }
    public int getBeds() { return beds; }
    public double getSize() { return size; }
    public double getPrice() { return price; }

    // Display room details
    public void displayDetails() {
        System.out.println("Room Type: " + roomType);
        System.out.println("Beds: " + beds);
        System.out.println("Size: " + size + " sqm");
        System.out.println("Price per night: $" + price);
    }
}

// Concrete room classes
class SingleRoom extends Room {
    public SingleRoom() {
        super("Single Room", 1, 15.0, 50.0);
    }
}

class DoubleRoom extends Room {
    public DoubleRoom() {
        super("Double Room", 2, 25.0, 80.0);
    }
}

class SuiteRoom extends Room {
    public SuiteRoom() {
        super("Suite Room", 3, 50.0, 150.0);
    }
}

// Main Application
public class BookMyStayApp {

    public static void main(String[] args) {

        // Initialize static availability
        int singleRoomAvailable = 5;
        int doubleRoomAvailable = 3;
        int suiteRoomAvailable = 2;

        // Create room objects
        Room single = new SingleRoom();
        Room doubleR = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Display room details and availability
        System.out.println("=== Book My Stay App v2.1 ===\n");

        single.displayDetails();
        System.out.println("Available: " + singleRoomAvailable + "\n");

        doubleR.displayDetails();
        System.out.println("Available: " + doubleRoomAvailable + "\n");

        suite.displayDetails();
        System.out.println("Available: " + suiteRoomAvailable + "\n");

        System.out.println("Application terminated.");
    }
}