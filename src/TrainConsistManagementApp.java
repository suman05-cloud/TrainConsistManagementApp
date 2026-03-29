import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * TrainConsistManagementApp - Use Case 7: Bogie Sorting with Custom Comparator.
 * Demonstrates advanced collection manipulation by utilizing a custom Bogie 
 * object and a sorting Comparator.
 */
class Bogie {
    private String name;
    private int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public String getName() { return name; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        return String.format("Bogie: %s (Capacity: %d)", name, capacity);
    }
}

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // Step 1: Initialize the application
        System.out.println("=== Train Consist Management App (UC7) ===");

        // Step 2: Create a List for passenger bogies
        List<Bogie> bogies = new ArrayList<>();

        // Step 3: Add bogies with varying seating capacities
        System.out.println("Adding bogies: Sleeper, AC Chair Car, First Class, General...");
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair Car", 56));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("General Compartment", 90));

        // Step 4: Display initial state
        System.out.println("\n--- Current Bogie Inventory (Unsorted) ---");
        for (Bogie b : bogies) {
            System.out.println(b);
        }

        // Step 5: Apply sorting logic using a custom Comparator
        // We sort by seating capacity in ascending order
        System.out.println("\nExecuting sort algorithm by capacity...");
        bogies.sort(Comparator.comparingInt(Bogie::getCapacity));

        // Step 6: Display the results after sorting
        System.out.println("--- Sorted Bogie Inventory (By Capacity) ---");
        for (Bogie b : bogies) {
            System.out.println(b);
        }

        // Step 7: Inform completion
        System.out.println("\nSort operation complete. Train logic ready for capacity-based distribution.");
    }
}
