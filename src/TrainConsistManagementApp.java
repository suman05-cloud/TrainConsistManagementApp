import java.util.HashMap;
import java.util.Map;

/**
 * TrainConsistManagementApp - Use Case 6: Bogie-Capacity Mapping.
 * HashMap is used to associate each bogie type with its specific seating 
 * or load capacity, allowing for fast retrieval and enterprise-grade 
 * data associative modeling.
 */
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // Step 1: Start the application
        System.out.println("=== Train Consist Management App (UC6) ===");

        // Step 2: Create a HashMap for storing bogie names (keys) and capacities (values)
        // This is a powerful key-value association structure.
        Map<String, Integer> bogieCapacities = new HashMap<>();

        // Step 3: Define capacities for various bogie types
        // Each put() call binds a unique bogie type string to an integer capacity value.
        System.out.println("Initializing bogie capacity mappings...");
        bogieCapacities.put("Sleeper", 72);      // 72 seats
        bogieCapacities.put("AC Chair Car", 56); // 56 seats
        bogieCapacities.put("First Class", 24);  // 24 seats
        bogieCapacities.put("Parcel Cargo", 15); // 15 tons capacity
        
        // Step 4: Iterating over the map entries using entrySet()
        // Iteration allows us to display all mapped relationships at once.
        System.out.println("\n--- Current Bogie Capacity Report ---");
        for (Map.Entry<String, Integer> entry : bogieCapacities.entrySet()) {
            String bogieType = entry.getKey();
            Integer capacityValue = entry.getValue();
            
            System.out.println("Bogie Type: [" + bogieType + "] -> Capacity: " + capacityValue + " (Units)");
        }

        // Step 5: Inform user about successful mapping
        System.out.println("\nDynamic capacity association successful.");
        System.out.println("Program continues with planning data ready.");
    }
}
