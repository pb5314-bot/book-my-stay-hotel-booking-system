// Version 5.1
// Use Case 5: Booking Request (First-Come-First-Served)
// Book My Stay App

import java.util.Queue;
import java.util.LinkedList;


/* ===============================
   Reservation Model
   =============================== */

class Reservation {

    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void displayReservation() {
        System.out.println("Guest : " + guestName);
        System.out.println("Requested Room Type : " + roomType);
        System.out.println();
    }
}


/* ===============================
   Booking Request Queue
   =============================== */

class BookingRequestQueue {

    private Queue<Reservation> requestQueue;

    public BookingRequestQueue() {
        requestQueue = new LinkedList<>();
    }

    public void addRequest(Reservation reservation) {

        requestQueue.offer(reservation);

        System.out.println("Booking request added for " + reservation.getGuestName());
    }

    public void displayQueue() {

        System.out.println("\nCurrent Booking Request Queue\n");

        for (Reservation r : requestQueue) {
            r.displayReservation();
        }
    }
}


/* ===============================
   Main Application
   =============================== */

public class UseCase5BookingRequestQueue {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("        Book My Stay App v5.1       ");
        System.out.println("====================================\n");

        BookingRequestQueue queue = new BookingRequestQueue();

        // Guests submit booking requests
        queue.addRequest(new Reservation("Alice", "Single Room"));
        queue.addRequest(new Reservation("Bob", "Double Room"));
        queue.addRequest(new Reservation("Charlie", "Suite Room"));
        queue.addRequest(new Reservation("David", "Single Room"));

        // Display queue order
        queue.displayQueue();

        System.out.println("Requests stored in FIFO order. No inventory updated.");
    }
}