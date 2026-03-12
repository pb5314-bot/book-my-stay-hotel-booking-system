// Version 8.1
// Use Case 8: Booking History & Reporting
// Book My Stay App

import java.util.*;


/* ==============================
   Reservation Model
   ============================== */

class ReservationUC8 {

    private String reservationId;
    private String guestName;
    private String roomType;

    public ReservationUC8(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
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

    public void displayReservation() {
        System.out.println("Reservation ID : " + reservationId);
        System.out.println("Guest Name     : " + guestName);
        System.out.println("Room Type      : " + roomType);
        System.out.println();
    }
}


/* ==============================
   Booking History Storage
   ============================== */

class BookingHistory {

    private List<ReservationUC8> reservations;

    public BookingHistory() {
        reservations = new ArrayList<>();
    }

    // Store confirmed booking
    public void addReservation(ReservationUC8 reservation) {

        reservations.add(reservation);

        System.out.println("Reservation stored in history: " + reservation.getReservationId());
    }

    // Retrieve all reservations
    public List<ReservationUC8> getReservations() {
        return reservations;
    }
}


/* ==============================
   Reporting Service
   ============================== */

class BookingReportService {

    // Display all bookings
    public void displayAllBookings(List<ReservationUC8> reservations) {

        System.out.println("\n===== Booking History =====\n");

        for (ReservationUC8 reservation : reservations) {
            reservation.displayReservation();
        }
    }

    // Generate summary report
    public void generateSummary(List<ReservationUC8> reservations) {

        Map<String, Integer> roomCount = new HashMap<>();

        for (ReservationUC8 reservation : reservations) {

            String roomType = reservation.getRoomType();

            roomCount.put(roomType, roomCount.getOrDefault(roomType, 0) + 1);
        }

        System.out.println("===== Booking Summary Report =====\n");

        for (String roomType : roomCount.keySet()) {
            System.out.println(roomType + " Bookings : " + roomCount.get(roomType));
        }
    }
}


/* ==============================
   Main Application
   ============================== */

public class UseCase8BookingHistoryReport {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("        Book My Stay App v8.1       ");
        System.out.println("====================================\n");

        BookingHistory history = new BookingHistory();

        // Simulating confirmed reservations
        history.addReservation(new ReservationUC8("RES-101", "Alice", "Single Room"));
        history.addReservation(new ReservationUC8("RES-102", "Bob", "Double Room"));
        history.addReservation(new ReservationUC8("RES-103", "Charlie", "Suite Room"));
        history.addReservation(new ReservationUC8("RES-104", "David", "Single Room"));

        BookingReportService reportService = new BookingReportService();

        // Admin views booking history
        reportService.displayAllBookings(history.getReservations());

        // Admin generates report
        reportService.generateSummary(history.getReservations());

        System.out.println("\nReporting completed. Booking history remains unchanged.");
    }
}