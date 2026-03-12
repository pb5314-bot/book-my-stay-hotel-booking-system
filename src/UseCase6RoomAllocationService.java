// Version 6.1
// Use Case 6: Reservation Confirmation & Room Allocation
// Book My Stay App

import java.util.*;


/* ============================
   Reservation Model
   ============================ */

class ReservationUC6 {

    private String guestName;
    private String roomType;

    public ReservationUC6(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }
}


/* ============================
   Inventory Service
   ============================ */

class RoomInventoryUC6 {

    private HashMap<String, Integer> inventory;

    public RoomInventoryUC6() {

        inventory = new HashMap<>();

        inventory.put("Single Room", 2);
        inventory.put("Double Room", 2);
        inventory.put("Suite Room", 1);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void decrementRoom(String roomType) {

        int available = inventory.get(roomType);

        if (available > 0) {
            inventory.put(roomType, available - 1);
        }
    }

    public void displayInventory() {

        System.out.println("Current Inventory\n");

        for (String roomType : inventory.keySet()) {
            System.out.println(roomType + " : " + inventory.get(roomType));
        }

        System.out.println();
    }
}


/* ============================
   Booking Service
   ============================ */

class BookingServiceUC6 {

    private Queue<ReservationUC6> bookingQueue;

    private Set<String> allocatedRoomIds;

    private HashMap<String, Set<String>> allocatedRooms;

    private RoomInventoryUC6 inventory;

    private int roomCounter = 1;

    public BookingServiceUC6(RoomInventoryUC6 inventory) {

        this.inventory = inventory;

        bookingQueue = new LinkedList<>();

        allocatedRoomIds = new HashSet<>();

        allocatedRooms = new HashMap<>();
    }

    public void addBookingRequest(ReservationUC6 reservation) {

        bookingQueue.offer(reservation);

        System.out.println("Booking request received for " + reservation.getGuestName());
    }


    private String generateRoomId(String roomType) {

        String prefix = roomType.replace(" ", "").substring(0, 3).toUpperCase();

        return prefix + "-" + (roomCounter++);
    }


    public void processBookings() {

        System.out.println("\nProcessing Booking Queue...\n");

        while (!bookingQueue.isEmpty()) {

            ReservationUC6 reservation = bookingQueue.poll();

            String roomType = reservation.getRoomType();

            System.out.println("Guest: " + reservation.getGuestName());

            if (inventory.getAvailability(roomType) > 0) {

                String roomId = generateRoomId(roomType);

                if (!allocatedRoomIds.contains(roomId)) {

                    allocatedRoomIds.add(roomId);

                    allocatedRooms
                            .computeIfAbsent(roomType, k -> new HashSet<>())
                            .add(roomId);

                    inventory.decrementRoom(roomType);

                    System.out.println("Reservation Confirmed");
                    System.out.println("Room Type : " + roomType);
                    System.out.println("Room ID   : " + roomId);
                    System.out.println();
                }

            } else {

                System.out.println("Reservation Failed - No rooms available\n");
            }
        }
    }
}


/* ============================
   Main Application
   ============================ */

public class UseCase6RoomAllocationService {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("        Book My Stay App v6.1         ");
        System.out.println("======================================\n");

        RoomInventoryUC6 inventory = new RoomInventoryUC6();

        BookingServiceUC6 bookingService = new BookingServiceUC6(inventory);


        bookingService.addBookingRequest(new ReservationUC6("Alice", "Single Room"));
        bookingService.addBookingRequest(new ReservationUC6("Bob", "Single Room"));
        bookingService.addBookingRequest(new ReservationUC6("Charlie", "Suite Room"));
        bookingService.addBookingRequest(new ReservationUC6("David", "Suite Room"));


        System.out.println();
        inventory.displayInventory();


        bookingService.processBookings();


        System.out.println("Updated Inventory");
        inventory.displayInventory();

        System.out.println("All booking requests processed.");
    }
}