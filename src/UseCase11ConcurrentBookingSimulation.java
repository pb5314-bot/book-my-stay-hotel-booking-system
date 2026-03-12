// Version 11.1
// Use Case 11: Concurrent Booking Simulation (Thread Safety)
// Book My Stay App

import java.util.*;


/* ============================
   Reservation Model
   ============================ */

class ReservationUC11 {

    private String guestName;
    private String roomType;

    public ReservationUC11(String guestName, String roomType) {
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
   Thread Safe Inventory
   ============================ */

class RoomInventoryUC11 {

    private Map<String, Integer> inventory;

    public RoomInventoryUC11() {

        inventory = new HashMap<>();

        inventory.put("Single Room", 2);
        inventory.put("Double Room", 2);
        inventory.put("Suite Room", 1);
    }

    // Critical Section
    public synchronized boolean allocateRoom(String roomType) {

        int available = inventory.getOrDefault(roomType, 0);

        if (available > 0) {

            inventory.put(roomType, available - 1);

            return true;
        }

        return false;
    }

    public synchronized void displayInventory() {

        System.out.println("\nFinal Inventory State");

        for (String type : inventory.keySet()) {
            System.out.println(type + " : " + inventory.get(type));
        }
    }
}


/* ============================
   Shared Booking Queue
   ============================ */

class BookingQueueUC11 {

    private Queue<ReservationUC11> queue;

    public BookingQueueUC11() {
        queue = new LinkedList<>();
    }

    public synchronized void addRequest(ReservationUC11 reservation) {

        queue.offer(reservation);

        System.out.println("Request Added: " + reservation.getGuestName());
    }

    public synchronized ReservationUC11 getNextRequest() {

        return queue.poll();
    }
}


/* ============================
   Concurrent Booking Processor
   ============================ */

class BookingProcessor extends Thread {

    private BookingQueueUC11 queue;
    private RoomInventoryUC11 inventory;

    public BookingProcessor(BookingQueueUC11 queue, RoomInventoryUC11 inventory) {
        this.queue = queue;
        this.inventory = inventory;
    }

    public void run() {

        while (true) {

            ReservationUC11 reservation = queue.getNextRequest();

            if (reservation == null)
                break;

            String guest = reservation.getGuestName();
            String roomType = reservation.getRoomType();

            boolean success = inventory.allocateRoom(roomType);

            if (success) {

                System.out.println(
                        Thread.currentThread().getName()
                                + " confirmed booking for "
                                + guest
                                + " (" + roomType + ")");

            } else {

                System.out.println(
                        Thread.currentThread().getName()
                                + " failed booking for "
                                + guest
                                + " (No " + roomType + " available)");
            }

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}


/* ============================
   Main Application
   ============================ */

public class UseCase11ConcurrentBookingSimulation {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("        Book My Stay App v11.1      ");
        System.out.println("====================================");

        RoomInventoryUC11 inventory = new RoomInventoryUC11();

        BookingQueueUC11 queue = new BookingQueueUC11();


        queue.addRequest(new ReservationUC11("Alice", "Single Room"));
        queue.addRequest(new ReservationUC11("Bob", "Single Room"));
        queue.addRequest(new ReservationUC11("Charlie", "Single Room"));
        queue.addRequest(new ReservationUC11("David", "Double Room"));
        queue.addRequest(new ReservationUC11("Eva", "Suite Room"));


        BookingProcessor t1 = new BookingProcessor(queue, inventory);
        BookingProcessor t2 = new BookingProcessor(queue, inventory);
        BookingProcessor t3 = new BookingProcessor(queue, inventory);

        t1.setName("Thread-1");
        t2.setName("Thread-2");
        t3.setName("Thread-3");


        t1.start();
        t2.start();
        t3.start();

        try {

            t1.join();
            t2.join();
            t3.join();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        inventory.displayInventory();

        System.out.println("\nConcurrent booking simulation completed safely.");
    }
}