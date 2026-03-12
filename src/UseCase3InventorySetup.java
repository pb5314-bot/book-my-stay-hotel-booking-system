// Version 3.1
// Use Case 3: Centralized Room Inventory Management
// Book My Stay App

import java.util.HashMap;
import java.util.Map;

class RoomInventoryUC3 {

    private HashMap<String, Integer> inventory;

    public RoomInventoryUC3() {

        inventory = new HashMap<>();

        inventory.put("Single Room", 10);
        inventory.put("Double Room", 6);
        inventory.put("Suite Room", 3);
    }

    public int getAvailability(String roomType) {

        if (inventory.containsKey(roomType)) {
            return inventory.get(roomType);
        }
        return 0;
    }

    public void updateAvailability(String roomType, int count) {

        if (inventory.containsKey(roomType)) {
            inventory.put(roomType, count);
        } else {
            System.out.println("Room type not found in inventory.");
        }
    }

    public void displayInventory() {

        System.out.println("Current Room Inventory\n");

        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue() + " rooms available");
        }
    }
}

public class UseCase3InventorySetup {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("       Book My Stay App v3.1        ");
        System.out.println("====================================\n");

        RoomInventoryUC3 inventory = new RoomInventoryUC3();

        inventory.displayInventory();

        System.out.println("\nChecking availability for Double Room:");
        System.out.println("Available : " + inventory.getAvailability("Double Room"));

        System.out.println("\nUpdating availability for Double Room...\n");
        inventory.updateAvailability("Double Room", 5);

        inventory.displayInventory();

        System.out.println("\nApplication Terminated.");
    }
}