import java.util.HashSet;
import java.util.Set;

/**
 * TrainConsistManagementApp - Use Case 3: Unique Bogie IDs using HashSet.
 * This use case demonstrates the importance of the Set interface for maintaining 
 * collection uniqueness, specifically ensuring that no two bogies have the same ID.
 */
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // Step 1: Start the application
        System.out.println("=== Train Consist Management App (UC3) ===");

        // Step 2: Initialize a HashSet to store unique bogie IDs
        // HashSet is chosen because it does not allow duplicate elements.
        Set<String> bogieIds = new HashSet<>();

        // Step 3: Add some unique bogie IDs
        System.out.println("Adding Bogie IDs: B1001, B1002, B1003");
        bogieIds.add("B1001");
        bogieIds.add("B1002");
        bogieIds.add("B1003");

        // Step 4: Attempt to add a duplicate ID
        String duplicateId = "B1001";
        System.out.println("Attempting to add duplicate ID: " + duplicateId);
        
        // The add() method returns false if the element is already present
        boolean result = bogieIds.add(duplicateId);

        if (!result) {
            System.out.println("Duplicate alert: ID '" + duplicateId + "' already exists. Addition ignored.");
        }

        // Step 5: Display the unique bogie IDs
        // Note: HashSet does not guarantee insertion order.
        System.out.println("Registered Unique Bogie IDs: " + bogieIds);
        System.out.println("Current count of unique bogies: " + bogieIds.size());

        System.out.println("Business constraint enforced: Uniqueness ensured.");
    }
}
