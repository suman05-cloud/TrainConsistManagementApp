import java.util.ArrayList;
import java.util.List;

/**
 * TrainConsistManagementApp - Use Case 1: Initialize Train and Display Consist Summary.
 * This app initializes a train consist (a list of bogies) using a dynamic ArrayList
 * and displays the initial state.
 */
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // Application welcome message
        System.out.println("=== Train Consist Management App ===");

        // Initialize an empty List to store bogies dynamically using ArrayList
        // This is the foundation for managing the train's configuration (consist).
        List<String> bogies = new ArrayList<>();

        // Display the initial bogie count using the size() method
        System.out.println("Initial Bogie Count: " + bogies.size());

        // Indicates the program foundation is ready for subsequent use cases
        System.out.println("Train consist is successfully initialized.");
    }
}
