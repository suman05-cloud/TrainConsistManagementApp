import java.util.LinkedHashSet;
import java.util.Set;

/**
 * TrainConsistManagementApp - Use Case 5: Maintain Insertion Order with Uniqueness.
 * LinkedHashSet is the perfect choice for modeling a train formation where we 
 * need to prevent duplicate cars while ensuring they appear in the exact 
 * physical sequence they were connected to the engine.
 */
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // Step 1: Start the application
        System.out.println("=== Train Consist Management App (UC5) ===");

        // Step 2: Initialize a LinkedHashSet to store the train's bogies
        // This ensures uniqueness (Set property) and order (Linked property).
        Set<String> formation = new LinkedHashSet<>();

        // Step 3: Attach bogies sequentially (Engine -> Sleeper -> Cargo -> Guard)
        System.out.println("Connecting bogies to the engine...");
        formation.add("Engine");
        formation.add("Sleeper");
        formation.add("Cargo");
        formation.add("Guard");

        // Step 4: Display intermediate formation state
        System.out.println("Current Formation: " + formation);

        // Step 5: Attempt to intentionally add a duplicate 'Sleeper'
        String duplicateBogie = "Sleeper";
        System.out.println("Requesting to add duplicate bogie: " + duplicateBogie);
        
        boolean wasAdded = formation.add(duplicateBogie);

        // Step 6: Verify the result of the duplicate addition attempt
        if (!wasAdded) {
            System.out.println("System Alert: Duplicate '" + duplicateBogie + "' was blocked to prevent data corruption.");
        }

        // Step 7: Display final formation state
        // Notice: 'Sleeper' appears only once, and the order is exactly as inserted.
        System.out.println("Final Verified Formation Order: " + formation);
        System.out.println("Total Bogies attached: " + formation.size());
        
        System.out.println("Process complete: Physical sequence preserved and uniqueness enforced.");
    }
}
