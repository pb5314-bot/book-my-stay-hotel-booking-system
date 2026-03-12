// Version 12.1
// Use Case 12: Data Persistence & System Recovery
// Book My Stay App

import java.io.*;
import java.util.*;


/* ==============================
   Reservation Model
   ============================== */

class ReservationUC12 implements Serializable {

    private String reservationId;
    private String guestName;
    private String roomType;

    public ReservationUC12(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getReservationId() { return reservationId; }
    public String getGuestName() { return guestName; }
    public String getRoomType() { return roomType; }

    public void display() {
        System.out.println(reservationId + " | " + guestName + " | " + roomType);
    }
}


/* ==============================
   System State (Inventory + History)
   ============================== */

class SystemState implements Serializable {

    Map<String, Integer> inventory;
    List<ReservationUC12> bookingHistory;

    public SystemState() {

        inventory = new HashMap<>();
        bookingHistory = new ArrayList<>();

        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 2);
    }

    public void displayState() {

        System.out.println("\nCurrent Inventory");

        for (String room : inventory.keySet()) {
            System.out.println(room + " : " + inventory.get(room));
        }

        System.out.println("\nBooking History");

        for (ReservationUC12 r : bookingHistory) {
            r.display();
        }
    }
}


/* ==============================
   Persistence Service
   ============================== */

class PersistenceService {

    private static final String FILE_NAME = "hotel_state.dat";

    // Save state
    public static void save(SystemState state) {

        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            out.writeObject(state);

            System.out.println("\nSystem state saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving system state: " + e.getMessage());
        }
    }

    // Load state
    public static SystemState load() {

        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            SystemState state = (SystemState) in.readObject();

            System.out.println("System state loaded from file.");

            return state;

        } catch (FileNotFoundException e) {

            System.out.println("No saved state found. Starting fresh system.");

            return new SystemState();

        } catch (Exception e) {

            System.out.println("Error loading saved state. Starting safe state.");

            return new SystemState();
        }
    }
}


/* ==============================
   Main Application
   ============================== */

public class UseCase12DataPersistenceRecovery {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("        Book My Stay App v12.1      ");
        System.out.println("====================================");

        // Load previous state
        SystemState state = PersistenceService.load();

        // Simulate new booking
        ReservationUC12 r1 = new ReservationUC12("RES-201","Alice","Single Room");

        state.bookingHistory.add(r1);

        state.inventory.put("Single Room",
                state.inventory.get("Single Room") - 1);

        System.out.println("\nNew booking confirmed: " + r1.getReservationId());

        // Display current state
        state.displayState();

        // Save state before shutdown
        PersistenceService.save(state);

        System.out.println("\nSystem shutdown complete.");
    }
}