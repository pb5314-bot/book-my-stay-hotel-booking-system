// Version 4.1
// Use Case 4: Room Search & Availability Check
// Book My Stay App

import java.util.*;


/* =========================
   Room Domain Model
   ========================= */

abstract class Room {

    private String roomType;
    private int beds;
    private int size;
    private double price;

    public Room(String roomType, int beds, int size, double price) {
        this.roomType = roomType;
        this.beds = beds;
        this.size = size;
        this.price = price;
    }

    public String getRoomType() {
        return roomType;
    }

    public void displayDetails() {
        System.out.println("Room Type : " + roomType);
        System.out.println("Beds      : " + beds);
        System.out.println("Size      : " + size + " sq ft");
        System.out.println("Price     : ₹" + price);
    }
}


/* =========================
   Concrete Room Types
   ========================= */

class SingleRoom extends Room {
    public SingleRoom() {
        super("Single Room", 1, 200, 2500);
    }
}

class DoubleRoom extends Room {
    public DoubleRoom() {
        super("Double Room", 2, 350, 4500);
    }
}

class SuiteRoom extends Room {
    public SuiteRoom() {
        super("Suite Room", 3, 600, 9000);
    }
}


/* =========================
   Inventory (different name to avoid conflict)
   ========================= */

class RoomInventoryUC4 {

    private HashMap<String, Integer> inventory;

    public RoomInventoryUC4() {

        inventory = new HashMap<>();

        inventory.put("Single Room", 10);
        inventory.put("Double Room", 6);
        inventory.put("Suite Room", 0);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }
}


/* =========================
   Search Service
   ========================= */

class RoomSearchService {

    public void searchAvailableRooms(List<Room> rooms, RoomInventoryUC4 inventory) {

        System.out.println("Available Rooms\n");

        for (Room room : rooms) {

            int available = inventory.getAvailability(room.getRoomType());

            if (available > 0) {

                room.displayDetails();
                System.out.println("Available : " + available);
                System.out.println();
            }
        }
    }
}


/* =========================
   Application Entry
   ========================= */

public class UseCase4RoomSearch {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("        Book My Stay App v4.1       ");
        System.out.println("====================================\n");

        List<Room> rooms = new ArrayList<>();

        rooms.add(new SingleRoom());
        rooms.add(new DoubleRoom());
        rooms.add(new SuiteRoom());

        RoomInventoryUC4 inventory = new RoomInventoryUC4();

        RoomSearchService searchService = new RoomSearchService();

        searchService.searchAvailableRooms(rooms, inventory);

        System.out.println("Search completed. Inventory not modified.");
    }
}