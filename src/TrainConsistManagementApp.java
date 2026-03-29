import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * TrainConsistManagementApp - Use Case 8: Filtering Bogies using Stream API.
 * This implementation utilizes Java Streams to perform declarative filtering 
 * based on business rules (e.g., seating capacity thresholds).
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
        return String.format("%s (Capacity: %d)", name, capacity);
    }
}

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // Step 1: Initialize the application
        System.out.println("=== Train Consist Management App (UC8) ===");

        // Step 2: Create a List for passenger bogies
        List<Bogie> bogies = new ArrayList<>();
        System.out.println("Preparing bogie list for analysis...");
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair Car", 56));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("General Compartment", 90));
        bogies.add(new Bogie("Sleeper Extra", 72));

        // Step 3: Use Java Stream API to filter bogies
        // Requirement: filter(b -> b.capacity > 60)
        System.out.println("\nExecuting stream pipeline: .filter(capacity > 60).collect()");
        List<Bogie> highCapacityBogies = bogies.stream()
                                               .filter(b -> b.getCapacity() > 60)
                                               .collect(Collectors.toList());

        // Step 4: Display the filtered results
        System.out.println("--- High-Capacity Bogies detected ---\n");
        highCapacityBogies.forEach(b -> System.out.println("Found matching bogie: " + b));

        // Step 5: Inform completion
        System.out.println("\nStream processing complete. Dynamic filtering was performed successfully.");
    }
}
