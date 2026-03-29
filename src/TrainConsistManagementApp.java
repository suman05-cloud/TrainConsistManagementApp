import java.util.ArrayList;
import java.util.List;

/**
 * TrainConsistManagementApp - Use Case 2: Dynamic insertion and removal of passenger bogies using ArrayList.
 * This use case demonstrates CRUD (Create, Read, Update, Delete) operations such as 
 * add(), remove(), and contains() on a dynamic collection.
 */
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // Step 1: Initialize the application
        System.out.println("=== Train Consist Management App (UC2) ===");

        // Step 2: Create an ArrayList to store passenger bogies
        List<String> bogies = new ArrayList<>();

        // Step 3: Add bogies: Sleeper, AC Chair, First Class
        // The ArrayList preserves the order in which these are added.
        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");

        // Step 4: Display the list after insertions
        System.out.println("Bogies added: " + bogies);

        // Step 5: Remove one bogie (e.g., AC Chair)
        String removedBogie = "AC Chair";
        bogies.remove(removedBogie);
        System.out.println("Successfully removed: " + removedBogie);

        // Step 6: Use contains() to check if 'Sleeper' still exists in the train consist
        if (bogies.contains("Sleeper")) {
            System.out.println("Check: Sleeper is present in the consist.");
        } else {
            System.out.println("Check: Sleeper is not present.");
        }

        // Step 7: Display final state of the train consist
        System.out.println("Final Train Consist State: " + bogies);
        System.out.println("Program continues...");
    }
}
