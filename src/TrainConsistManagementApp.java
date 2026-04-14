import java.util.Arrays;

/**
 * TrainConsistManagementApp - Use Case 19: Efficient Search with Binary Search.
 * This use case demonstrates the binary search algorithm, which requires sorted 
 * data and halves the search range in each step for O(log n) efficiency.
 */

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App (UC19) ===");
        
        // Step 1: Initialize bogie IDs and ensure they are sorted
        String[] bogieIds = {"B-101", "B-205", "B-309", "B-412", "B-520", "B-633", "B-789"};
        Arrays.sort(bogieIds); // Precondition: Data must be sorted
        
        String searchTarget = "B-520";
        System.out.println("Sorted Manifest: " + Arrays.toString(bogieIds));
        System.out.println("Searching for: " + searchTarget + " (Binary Search Algorithm)");
        
        // Step 2 & 3: Initialize low and high indexes
        int low = 0;
        int high = bogieIds.length - 1;
        int position = -1;
        boolean found = false;

        // Step 4: Binary Search Logic loop
        while (low <= high) {
            // Step 5: Compute middle index correctly to avoid overflow
            int mid = low + (high - low) / 2;
            int comparison = searchTarget.compareTo(bogieIds[mid]);

            System.out.println("  Checking range [" + low + " to " + high + "] - Mid at index " + mid + " (" + bogieIds[mid] + ")");

            // Step 6: Compare target with middle value
            if (comparison == 0) {
                found = true;
                position = mid;
                break; // Stop when match is found
            } else if (comparison > 0) {
                // Step 7: Halve the search range (move to upper half)
                low = mid + 1;
            } else {
                // Step 7: Halve the search range (move to lower half)
                high = mid - 1;
            }
        }

        // Step 8: Display the result
        if (found) {
            System.out.println("\nSUCCESS: Bogie " + searchTarget + " found at sorted index " + position + ".");
        } else {
            System.out.println("\nFAILURE: Bogie " + searchTarget + " does not exist in the manifest.");
        }

        System.out.println("Process Complete: Binary search execution finished.");
    }
}
