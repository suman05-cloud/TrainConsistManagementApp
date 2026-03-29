import java.util.ArrayList;
import java.util.List;

/**
 * TrainConsistManagementApp - Use Case 14: Defensive Programming with Custom Exceptions.
 * This final use case demonstrates how to use custom checked exceptions to enforce 
 * railway business rules directly at the point of object construction.
 */

// Step 1: Define a custom exception class extending Exception
class InvalidCapacityException extends Exception {
    public InvalidCapacityException(String message) {
        super(message);
    }
}

// Step 2: Implement domain object with fail-fast validation
class PassengerBogie {
    private String name;
    private int capacity;

    // Use throws to declare that construction may fail if rules are violated
    public PassengerBogie(String name, int capacity) throws InvalidCapacityException {
        // Rule: Capacity must be greater than zero
        if (capacity <= 0) {
            throw new InvalidCapacityException("FORBIDDEN: Capacity '" + capacity + "' is invalid for bogie [" + name + "].");
        }
        this.name = name;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return String.format("%s (%d seats)", name, capacity);
    }
}

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // Step 3: Initialize application
        System.out.println("=== Train Consist Management App (UC14) ===");
        List<PassengerBogie> consist = new ArrayList<>();

        // Case A: Creating valid bogies
        try {
            System.out.println("Creating high-capacity bogies for the express...");
            consist.add(new PassengerBogie("Sleeper-Prime", 72));
            consist.add(new PassengerBogie("Executive-Lounge", 24));
            System.out.println("Successfully attached: " + consist);
        } catch (InvalidCapacityException e) {
            System.out.println("Error creating valid bogies: " + e.getMessage());
        }

        // Case B: Fail-fast audit with invalid capacity
        System.out.println("\n>>> Initiating Defensive Construction Audit <<<");
        try {
            System.out.println("Attempting to attach bogie with ZERO capacity...");
            // This line will trigger the custom exception
            consist.add(new PassengerBogie("Broken-Coach", 0));
        } catch (InvalidCapacityException e) {
            // Step 4: Gracefully handle the custom domain exception
            System.err.println("CRITICAL VALIDATION ALERT: " + e.getMessage());
            System.out.println("Security Logic: Corrupted bogie record was discarded for safety.");
        }

        // Step 5: Final system state check
        System.out.println("\nFinal Verified Consist: " + consist);
        System.out.println("Process Complete: System integrity maintained via custom exceptions.");
    }
}
