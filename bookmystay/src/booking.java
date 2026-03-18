import java.util.*;

// Represents an individual optional offering
class Booking {
    private String name;
    private double price;

    public Booking(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " ($" + price + ")";
    }
}

// Manages the association between reservations and selected services
class AddOnServiceManager {

    // One-to-Many Relationship
    private Map<String, List<Booking>> reservationServices;

    public AddOnServiceManager() {
        reservationServices = new HashMap<>();
    }

    // Add service to reservation
    public void addServiceToReservation(String reservationId, Booking service) {
        reservationServices
                .computeIfAbsent(reservationId, k -> new ArrayList<>())
                .add(service);

        System.out.println("Added service: " + service.getName()
                + " to Reservation: " + reservationId);
    }

    // Calculate total cost
    public double calculateTotalAddOnCost(String reservationId) {
        List<Booking> services = reservationServices.get(reservationId);

        if (services == null) return 0.0;

        double total = 0;
        for (Booking s : services) {
            total += s.getPrice();
        }
        return total;
    }

    // Display services
    public void displayServices(String reservationId) {
        List<Booking> services = reservationServices.get(reservationId);

        if (services == null || services.isEmpty()) {
            System.out.println("No add-on services for Reservation: " + reservationId);
        } else {
            System.out.println("Services for " + reservationId + ": " + services);
        }
    }
}

// Main class (must match file name)
class UseCase7AddOnServiceSelection {

    public static void main(String[] args) {

        AddOnServiceManager serviceManager = new AddOnServiceManager();

        String res1 = "RES-101";
        String res2 = "RES-102";

        // Services
        Booking wifi = new Booking("Premium WiFi", 15.0);
        Booking breakfast = new Booking("Buffet Breakfast", 25.0);
        Booking spa = new Booking("Spa Treatment", 80.0);

        System.out.println("--- Processing Add-On Services ---");

        serviceManager.addServiceToReservation(res1, breakfast);
        serviceManager.addServiceToReservation(res1, spa);
        serviceManager.addServiceToReservation(res2, wifi);

        System.out.println("\n--- Summary and Cost Calculation ---");

        serviceManager.displayServices(res1);
        System.out.printf("Total Add-On Cost for %s: $%.2f\n",
                res1, serviceManager.calculateTotalAddOnCost(res1));

        serviceManager.displayServices(res2);
        System.out.printf("Total Add-On Cost for %s: $%.2f\n",
                res2, serviceManager.calculateTotalAddOnCost(res2));

        System.out.println("\nCore booking and inventory remain unchanged (Separation of Concerns).");
    }
}