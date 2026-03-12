// Version 7.1
// Use Case 7: Add-On Service Selection
// Book My Stay App

import java.util.*;


/* ===============================
   Add-On Service Model
   =============================== */

class AddOnService {

    private String serviceName;
    private double price;

    public AddOnService(String serviceName, double price) {
        this.serviceName = serviceName;
        this.price = price;
    }

    public String getServiceName() {
        return serviceName;
    }

    public double getPrice() {
        return price;
    }

    public void displayService() {
        System.out.println(serviceName + " - ₹" + price);
    }
}


/* ===============================
   Add-On Service Manager
   =============================== */

class AddOnServiceManager {

    // Map<ReservationID, List<Service>>
    private Map<String, List<AddOnService>> reservationServices;

    public AddOnServiceManager() {
        reservationServices = new HashMap<>();
    }

    // Attach service to reservation
    public void addService(String reservationId, AddOnService service) {

        reservationServices
                .computeIfAbsent(reservationId, k -> new ArrayList<>())
                .add(service);

        System.out.println("Service added to Reservation " + reservationId + ": " + service.getServiceName());
    }

    // Display services for a reservation
    public void displayServices(String reservationId) {

        List<AddOnService> services = reservationServices.get(reservationId);

        if (services == null) {
            System.out.println("No services selected for reservation " + reservationId);
            return;
        }

        System.out.println("\nServices for Reservation " + reservationId);

        for (AddOnService service : services) {
            service.displayService();
        }
    }

    // Calculate total add-on cost
    public double calculateTotalCost(String reservationId) {

        List<AddOnService> services = reservationServices.get(reservationId);

        if (services == null) {
            return 0;
        }

        double total = 0;

        for (AddOnService service : services) {
            total += service.getPrice();
        }

        return total;
    }
}


/* ===============================
   Main Application
   =============================== */

public class UseCase7AddOnServiceSelection {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("        Book My Stay App v7.1       ");
        System.out.println("====================================\n");

        AddOnServiceManager manager = new AddOnServiceManager();

        String reservationId = "RES-101";

        // Guest selects services
        manager.addService(reservationId, new AddOnService("Breakfast", 500));
        manager.addService(reservationId, new AddOnService("Airport Pickup", 1200));
        manager.addService(reservationId, new AddOnService("Extra Bed", 800));

        // Display selected services
        manager.displayServices(reservationId);

        // Calculate additional cost
        double totalCost = manager.calculateTotalCost(reservationId);

        System.out.println("\nTotal Add-On Cost: ₹" + totalCost);

        System.out.println("\nCore booking and inventory remain unchanged.");
    }
}