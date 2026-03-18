import java.util.*;

// Custom Exception for invalid booking scenarios
class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

// Represents a simple inventory system
class RoomInventory {
    private Map<String, Integer> rooms = new HashMap<>();

    public RoomInventory() {
        rooms.put("Standard", 2);
        rooms.put("Deluxe", 1);
        rooms.put("Suite", 1);
    }

    public boolean isValidRoomType(String roomType) {
        return rooms.containsKey(roomType);
    }

    public int getAvailableRooms(String roomType) {
        return rooms.getOrDefault(roomType, 0);
    }

    public void bookRoom(String roomType) throws InvalidBookingException {
        int available = getAvailableRooms(roomType);

        if (available <= 0) {
            throw new InvalidBookingException("No rooms available for type: " + roomType);
        }

        rooms.put(roomType, available - 1);
    }

    public void displayInventory() {
        System.out.println("Current Inventory: " + rooms);
    }
}

// Validator class (Fail-Fast Design)
class InvalidBookingValidator {

    public static void validate(String guestName, String roomType, RoomInventory inventory)
            throws InvalidBookingException {

        if (guestName == null || guestName.trim().isEmpty()) {
            throw new InvalidBookingException("Guest name cannot be empty.");
        }

        if (!inventory.isValidRoomType(roomType)) {
            throw new InvalidBookingException("Invalid room type: " + roomType);
        }

        if (inventory.getAvailableRooms(roomType) <= 0) {
            throw new InvalidBookingException("Room not available: " + roomType);
        }
    }
}

// Main class
class UseCase9ErrorHandlingValidation {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        System.out.println("--- Initial Inventory ---");
        inventory.displayInventory();

        // Test cases
        String[][] testBookings = {
                {"Alice", "Deluxe"},
                {"", "Suite"},              // Invalid guest name
                {"Bob", "Premium"},         // Invalid room type
                {"Charlie", "Suite"},
                {"David", "Suite"}          // No availability
        };

        System.out.println("\n--- Processing Bookings ---");

        for (String[] booking : testBookings) {
            String guestName = booking[0];
            String roomType = booking[1];

            try {
                // Step 1: Validate input (Fail Fast)
                InvalidBookingValidator.validate(guestName, roomType, inventory);

                // Step 2: Proceed with booking
                inventory.bookRoom(roomType);

                System.out.println("Booking successful for " + guestName +
                        " in " + roomType + " room.");

            } catch (InvalidBookingException e) {
                // Graceful failure handling
                System.out.println("Booking failed: " + e.getMessage());
            }
        }

        System.out.println("\n--- Final Inventory ---");
        inventory.displayInventory();

        System.out.println("\nSystem remains stable after handling errors (Fail-Fast & Graceful Handling).");
    }
}