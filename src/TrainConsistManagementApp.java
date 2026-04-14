import java.util.Arrays;

/**
 * TrainConsistManagementApp - Use Case 17: Sorting Bogie Names Using Standard Libraries.
 * This use case demonstrates the efficiency of using Java's built-in utility methods
 * like Arrays.sort() for optimized, production-ready sorting.
 */

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App (UC17) ===");
        
        // Step 1: Initialize an array of bogie type names
        String[] bogieTypes = {
            "Sleeper", 
            "General", 
            "Pantry", 
            "Executive", 
            "Luggage", 
            "AC-First-Class"
        };
        
        System.out.println("\nInitial Bogie Types (Unsorted): " + Arrays.toString(bogieTypes));
        
        // Step 2: Use Arrays.sort() for natural alphabetical ordering
        // This uses Dual-Pivot Quicksort/TimSort internally (O(n log n))
        System.out.println("Applying Java's built-in Arrays.sort()...");
        Arrays.sort(bogieTypes);
        
        // Step 3: Print the sorted result
        System.out.println("\nSorted Bogie Types (Alphabetical): " + Arrays.toString(bogieTypes));
        
        // Step 4: Verification of Natural Ordering
        System.out.println("Process Complete: System integrity maintained via standard libraries.");
    }
}
