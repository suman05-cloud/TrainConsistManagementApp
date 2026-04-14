import java.util.ArrayList;
import java.util.List;

/**
 * TrainConsistManagementApp - Use Case 15: Safe Cargo Assignment Handling.
 * This use case demonstrates how to handle unsafe cargo assignments safely using 
 * custom runtime exceptions, try-catch-finally blocks, and graceful failure handling.
 */

// Step 1: Define a custom runtime exception for unsafe cargo assignments
class CargoSafetyException extends RuntimeException {
    public CargoSafetyException(String message) {
        super(message);
    }
}

// Step 2: Implement domain object with cargo validation logic
class GoodsBogie {
    private String name;
    private String shape;
    private String currentCargo;

    public GoodsBogie(String name, String shape) {
        this.name = name;
        this.shape = shape;
    }

    public void assignCargo(String cargo) {
        System.out.println("Validating assignment: Cargo [" + cargo + "] -> Bogie Shape [" + shape + "]");
        
        // Rule: Petroleum cannot be assigned to a Rectangular bogie for safety reasons
        if (cargo.equalsIgnoreCase("Petroleum") && shape.equalsIgnoreCase("Rectangular")) {
            throw new CargoSafetyException("CRITICAL SAFETY BREACH: Petroleum cannot be stored in a Rectangular bogie (Requires Tanker Bogie).");
        }
        
        this.currentCargo = cargo;
        System.out.println("SUCCESS: " + cargo + " successfully assigned to " + name + ".");
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - Cargo: %s", name, shape, (currentCargo == null ? "None" : currentCargo));
    }
}

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App (UC15) ===");
        
        GoodsBogie rectangularBogie = new GoodsBogie("GB-401", "Rectangular");
        GoodsBogie tankerBogie = new GoodsBogie("TB-902", "Cylindrical");
        
        // Scenario 1: Safe Assignment
        System.out.println("\n--- Initiating Safe Assignment ---");
        try {
            rectangularBogie.assignCargo("Grains");
        } catch (CargoSafetyException e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Audit Log: Grains assignment attempt finished.");
        }

        // Scenario 2: Unsafe Assignment (Expect Exception)
        System.out.println("\n--- Initiating Unsafe Assignment ---");
        try {
            System.out.println("Attempting to load petroleum into a rectangular bogie...");
            // This will throw CargoSafetyException
            rectangularBogie.assignCargo("Petroleum");
        } catch (CargoSafetyException e) {
            // Step 3: Caught in the catch block
            System.err.println("CAUGHT EXCEPTION: " + e.getMessage());
            System.out.println("Action: Cargo loading aborted. Safety protocol maintained.");
        } finally {
            // Step 4: finally block executes cleanup or logging
            System.out.println("Audit Log: Petroleum assignment attempt finished. System is stable.");
        }

        // Scenario 3: Valid Assignment for comparison
        System.out.println("\n--- Initiating Valid Tanker Assignment ---");
        try {
            tankerBogie.assignCargo("Petroleum");
        } catch (CargoSafetyException e) {
            System.err.println("Unexpected Error: " + e.getMessage());
        } finally {
            System.out.println("Audit Log: Tanker assignment attempt finished.");
        }

        // Step 5: Program continues safely
        System.out.println("\nFinal Fleet Status:");
        System.out.println(rectangularBogie);
        System.out.println(tankerBogie);
        System.out.println("\nProcess Complete: Application survived potential crashes due to structured exception handling.");
    }
}
