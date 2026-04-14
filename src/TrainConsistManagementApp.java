import java.util.ArrayList;
import java.util.List;

/**
 * TrainConsistManagementApp - Use Case 20: Defensive State Validation.
 * This use case demonstrates the Fail-Fast principle by ensuring the train
 * has bogies before attempting any search operations.
 */

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App (UC20) ===");
        
        // Step 1: Initialize an empty collection of bogies
        List<String> consist = new ArrayList<>();
        
        System.out.println("Current status: Train is empty (Yard Mode).");
        
        try {
            // Step 2 & 5: Trigger a search operation on the empty collection
            System.out.println("Attempting to search for bogie 'B-309' in the yard...");
            performSearch(consist, "B-309");
            
        } catch (IllegalStateException e) {
            // Step 3 & 4: Catch the meaningful error message thrown during validation
            System.err.println("STOP: " + e.getMessage());
            System.out.println("System Report: Operation safely aborted due to invalid train state.");
        }
        
        System.out.println("\nProcess Complete: Defensive programming successfully prevented invalid execution.");
    }

    /**
     * Searches for a bogie in the consist list.
     * Uses state validation (Fail-Fast) to prevent operations on empty collections.
     * @throws IllegalStateException if the consist is empty
     */
    public static void performSearch(List<String> consist, String target) {
        // Step 3: Check whether the bogie collection is empty
        if (consist.isEmpty()) {
            // Throw IllegalStateException if no bogies are available
            throw new IllegalStateException("CRITICAL STATE ERROR: Cannot perform search operations on a train that has no bogies.");
        }
        
        // This part won't be reached if the list is empty
        if (consist.contains(target)) {
            System.out.println("Bogie identified successfully.");
        } else {
            System.out.println("Bogie not found in consist.");
        }
    }
}
