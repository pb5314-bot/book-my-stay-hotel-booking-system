// Version 9.1
// Use Case 9: Error Handling & Validation
// Book My Stay App

import java.util.HashMap;
import java.util.Map;


/* ===============================
   Custom Exception
   =============================== */

class InvalidBookingException extends Exception {

    public InvalidBookingException(String message) {
        super(message);
    }
}


/* ===============================
   Inventory Service
   =============================== */

class RoomInventoryUC9 {

    private Map<String, Integer> inventory;

    public RoomInventoryUC9() {

        inventory = new HashMap<>();

        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    public int getAvailability(String roomType) throws InvalidBookingException {

        if (!inventory.containsKey(roomType)) {
            throw new InvalidBookingException("Invalid room type: " + roomType);
        }

        return inventory.get(roomType);
    }

    public void allocateRoom(String roomType) throws InvalidBookingException {

        if (!inventory.containsKey(roomType)) {
            throw new InvalidBookingException("Room type does not exist: " + roomType);
        }

        int available = inventory.get(roomType);

        if (available <= 0) {
            throw new InvalidBookingException("No rooms available for: " + roomType);
        }

        inventory.put(roomType, available - 1);

        System.out.println("Room allocated successfully for type: " + roomType);
    }

    public void displayInventory() {

        System.out.println("\nCurrent Inventory");

        for (String type : inventory.keySet()) {
            System.out.println(type + " : " + inventory.get(type));
        }
    }
}


/* ===============================
   Booking Validator
   =============================== */

class BookingValidator {

    public static void validateGuestName(String guestName) throws InvalidBookingException {

        if (guestName == null || guestName.trim().isEmpty()) {
            throw new InvalidBookingException("Guest name cannot be empty.");
        }
    }
}


/* ===============================
   Booking Service
   =============================== */

class BookingServiceUC9 {

    private RoomInventoryUC9 inventory;

    public BookingServiceUC9(RoomInventoryUC9 inventory) {
        this.inventory = inventory;
    }

    public void processBooking(String guestName, String roomType) {

        try {

            // Validate input
            BookingValidator.validateGuestName(guestName);

            System.out.println("\nProcessing booking for: " + guestName);

            // Validate inventory state
            inventory.allocateRoom(roomType);

            System.out.println("Booking confirmed for " + guestName);

        } catch (InvalidBookingException e) {

            System.out.println("Booking Failed: " + e.getMessage());
        }
    }
}


/* ===============================
   Main Application
   =============================== */

public class UseCase9ErrorHandlingValidation {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("        Book My Stay App v9.1       ");
        System.out.println("====================================");

        RoomInventoryUC9 inventory = new RoomInventoryUC9();

        BookingServiceUC9 bookingService = new BookingServiceUC9(inventory);

        inventory.displayInventory();

        // Valid booking
        bookingService.processBooking("Alice", "Single Room");

        // Invalid room type
        bookingService.processBooking("Bob", "Luxury Room");

        // Empty guest name
        bookingService.processBooking("", "Double Room");

        // Booking when no rooms available
        bookingService.processBooking("Charlie", "Double Room");
        bookingService.processBooking("David", "Double Room");

        inventory.displayInventory();

        System.out.println("\nSystem continues running safely after errors.");
    }
}