import java.util.Arrays;

/**
 * TrainConsistManagementApp - Use Case 16: Sorting Passenger Bogie Capacities.
 * This use case demonstrates the implementation of the Bubble Sort algorithm 
 * to organize passenger bogie capacities in ascending order without using library methods.
 */

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App (UC16) ===");
        
        // Step 1: Initialize an array of passenger bogie capacities
        int[] capacities = {72, 24, 64, 48, 12, 56};
        
        System.out.println("\nInitial Capacities (Unsorted): " + Arrays.toString(capacities));
        
        // Step 2: Implement Bubble Sort Algorithm
        System.out.println("Initiating Bubble Sort process...");
        bubbleSort(capacities);
        
        // Step 5: Display sorted result
        System.out.println("\nSorted Capacities (Ascending): " + Arrays.toString(capacities));
        System.out.println("Process Complete: Bogie capacities sorted successfully using manual algorithm.");
    }

    /**
     * Manually sorts an array of integers using the Bubble Sort algorithm.
     * @param arr The array to be sorted
     */
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;
        
        // Step 3: Nested Loop Processing
        // Outer loop for multiple passes
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            System.out.println("  Pass " + (i + 1) + ": Comparing elements...");
            
            // Inner loop for adjacent comparisons
            for (int j = 0; j < n - i - 1; j++) {
                // Step 4: Adjacent values comparison and Swapping Logic
                if (arr[j] > arr[j + 1]) {
                    // Perform swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            
            // Optimization: If no two elements were swapped by inner loop, then break
            if (!swapped) {
                System.out.println("  Array is already sorted. Optimization triggered.");
                break;
            }
        }
    }
}
