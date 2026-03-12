// Version 10.1
// Use Case 10: Booking Cancellation & Inventory Rollback
// Book My Stay App

import java.util.*;


/* ===============================
   Reservation Model
   =============================== */

class ReservationUC10 {

    private String reservationId;
    private String guestName;
    private String roomType;
    private String roomId;

    public ReservationUC10(String reservationId, String guestName, String roomType, String roomId) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
    }

    public String getReservationId() { return reservationId; }
    public String getGuestName() { return guestName; }
    public String getRoomType() { return roomType; }
    public String getRoomId() { return roomId; }
}


/* ===============================
   Inventory Service
   =============================== */

class RoomInventoryUC10 {

    private Map<String, Integer> inventory;

    public RoomInventoryUC10() {

        inventory = new HashMap<>();

        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    public void allocateRoom(String roomType) {

        int available = inventory.get(roomType);

        if (available > 0) {
            inventory.put(roomType, available - 1);
        }
    }

    public void restoreRoom(String roomType) {

        int available = inventory.get(roomType);

        inventory.put(roomType, available + 1);
    }

    public void displayInventory() {

        System.out.println("\nCurrent Inventory");

        for (String type : inventory.keySet()) {
            System.out.println(type + " : " + inventory.get(type));
        }
    }
}


/* ===============================
   Cancellation Service
   =============================== */

class CancellationService {

    private Map<String, ReservationUC10> reservations;

    private Stack<String> rollbackStack;

    private RoomInventoryUC10 inventory;

    public CancellationService(RoomInventoryUC10 inventory) {

        this.inventory = inventory;

        reservations = new HashMap<>();

        rollbackStack = new Stack<>();
    }

    // Store confirmed reservation
    public void addReservation(ReservationUC10 reservation) {

        reservations.put(reservation.getReservationId(), reservation);

        inventory.allocateRoom(reservation.getRoomType());

        System.out.println("Reservation Confirmed: " + reservation.getReservationId());
    }

    // Cancel reservation
    public void cancelReservation(String reservationId) {

        System.out.println("\nCancellation Request: " + reservationId);

        if (!reservations.containsKey(reservationId)) {

            System.out.println("Cancellation Failed: Reservation does not exist.");
            return;
        }

        ReservationUC10 reservation = reservations.remove(reservationId);

        rollbackStack.push(reservation.getRoomId());

        inventory.restoreRoom(reservation.getRoomType());

        System.out.println("Reservation Cancelled Successfully");
        System.out.println("Released Room ID: " + reservation.getRoomId());
    }

    public void displayRollbackStack() {

        System.out.println("\nRollback Stack (Recently Released Rooms)");

        for (String id : rollbackStack) {
            System.out.println(id);
        }
    }
}


/* ===============================
   Main Application
   =============================== */

public class UseCase10BookingCancellation {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("       Book My Stay App v10.1       ");
        System.out.println("====================================");

        RoomInventoryUC10 inventory = new RoomInventoryUC10();

        CancellationService service = new CancellationService(inventory);

        // Confirm bookings
        service.addReservation(new ReservationUC10("RES-101","Alice","Single Room","S-1"));
        service.addReservation(new ReservationUC10("RES-102","Bob","Double Room","D-1"));

        inventory.displayInventory();

        // Cancel booking
        service.cancelReservation("RES-101");

        // Invalid cancellation
        service.cancelReservation("RES-999");

        inventory.displayInventory();

        service.displayRollbackStack();

        System.out.println("\nSystem state restored safely after cancellation.");
    }
}