import java.util.*;

// Represents a confirmed booking
class Reservation {
    private String reservationId;
    private String guestName;
    private String roomType;
    private double cost;

    public Reservation(String reservationId, String guestName, String roomType, double cost) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
        this.cost = cost;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getCost() {
        return cost;
    }

    @Override
    public String toString() {
        return reservationId + " | " + guestName + " | " + roomType + " | $" + cost;
    }
}

// Stores booking history (in insertion order)
class BookingHistory {
    private List<Reservation> reservations;

    public BookingHistory() {
        reservations = new ArrayList<>();
    }

    // Add confirmed booking
    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
        System.out.println("Booking stored: " + reservation.getReservationId());
    }

    // Retrieve all bookings
    public List<Reservation> getAllReservations() {
        return reservations;
    }
}

// Generates reports from booking history
class BookingReportService {

    // Display all bookings
    public void displayAllBookings(List<Reservation> reservations) {
        System.out.println("\n--- Booking History ---");
        if (reservations.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }

    // Generate summary report
    public void generateSummaryReport(List<Reservation> reservations) {
        System.out.println("\n--- Booking Summary Report ---");

        int totalBookings = reservations.size();
        double totalRevenue = 0;

        for (Reservation r : reservations) {
            totalRevenue += r.getCost();
        }

        System.out.println("Total Bookings: " + totalBookings);
        System.out.printf("Total Revenue: $%.2f\n", totalRevenue);
    }
}

// Main class
class UseCase8BookingHistoryReport {

    public static void main(String[] args) {

        BookingHistory history = new BookingHistory();
        BookingReportService reportService = new BookingReportService();

        // Simulate confirmed bookings
        Reservation r1 = new Reservation("RES-201", "Alice", "Deluxe Room", 120.0);
        Reservation r2 = new Reservation("RES-202", "Bob", "Suite", 250.0);
        Reservation r3 = new Reservation("RES-203", "Charlie", "Standard Room", 90.0);

        System.out.println("--- Confirming Bookings ---");

        history.addReservation(r1);
        history.addReservation(r2);
        history.addReservation(r3);

        // Admin views history
        reportService.displayAllBookings(history.getAllReservations());

        // Admin generates report
        reportService.generateSummaryReport(history.getAllReservations());

        System.out.println("\nBooking history maintained separately (Separation of Concerns).");
    }
}
