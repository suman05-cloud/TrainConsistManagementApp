import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * TrainConsistManagementApp - Use Case 9: Bogie Grouping using Stream Collectors.
 * This use case demonstrates the transformation of a flat list of bogies into 
 * a structured dashboard-ready mapping based on categories (types).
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
        return String.format("%s [Capacity %d]", name, capacity);
    }
}

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // Step 1: Start the application
        System.out.println("=== Train Consist Management App (UC9) ===");

        // Step 2: Create an initial list of bogies
        List<Bogie> bogies = new ArrayList<>();
        System.out.println("Populating bogie data for categorization...");
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair Car", 56));
        bogies.add(new Bogie("Sleeper", 72)); // Duplicate category
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Sleeper", 80)); // Shared name, different capacity
        bogies.add(new Bogie("AC Chair Car", 48)); // Shared name, different capacity

        // Step 3: Use Stream collectors for grouping
        // groupingBy organizes bogies into a Map where keys are types and values are Lists of Bogie objects.
        System.out.println("\nRunning Stream grouping pipeline...");
        Map<String, List<Bogie>> categorizedBogies = bogies.stream()
                .collect(Collectors.groupingBy(Bogie::getName));

        // Step 4: Display the hierarchical organization results
        System.out.println("Categorization report generated successfully:");
        categorizedBogies.forEach((type, list) -> {
            System.out.println("\nCategory: " + type.toUpperCase());
            System.out.println("Count: " + list.size());
            System.out.println("Members: " + list);
        });

        // Step 5: Final output
        System.out.println("\nData aggregation complete. Business intelligence ready.");
    }
}
