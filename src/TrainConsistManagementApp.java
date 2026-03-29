import java.util.ArrayList;
import java.util.List;

/**
 * TrainConsistManagementApp - Use Case 12: Safety Compliance with Functional Rules.
 * This use case demonstrates the declarative enforcement of complex safety 
 * rules using lambda expressions and the allMatch() terminal operation, 
 * modeling high-integrity domain validation.
 */
class GoodsBogie {
    private String type;
    private String cargo;

    public GoodsBogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }

    public String getType() { return type; }
    public String getCargo() { return cargo; }

    @Override
    public String toString() {
        return "Type: " + type + ", Cargo: " + cargo;
    }
}

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // Step 1: Initialize the application
        System.out.println("=== Train Consist Management App (UC12) ===");

        // Step 2: Assemble a list of goods bogies with various cargos
        List<GoodsBogie> goodsBogies = new ArrayList<>();
        System.out.println("Generating manifest for safety audit...");
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Boxcar", "Grain"));
        goodsBogies.add(new GoodsBogie("Flatbed", "Machinery"));
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));

        // Step 3: Use Stream.allMatch() to ensure all bogies follow safety rules
        // Critical Rule: IF Type is 'Cylindrical', THEN Cargo MUST be 'Petroleum'.
        System.out.println("\nExecuting safety rule pipeline...");
        boolean isSafetyCompliant = goodsBogies.stream()
                .allMatch(b -> !b.getType().equalsIgnoreCase("Cylindrical") || 
                                b.getCargo().equalsIgnoreCase("Petroleum"));

        // Step 4: Display the compliance results
        if (isSafetyCompliant) {
            System.out.println(">>> CHECK PASSED: All Cylindrical bogies are correctly carrying Petroleum.");
            System.out.println(">>> Train is marked SAFE for departure.");
        } else {
            System.out.println(">>> CHECK FAILED: Safety violation! Detected Cylindrical bogie with unauthorized cargo.");
            System.out.println(">>> Alert: Departure cancelled.");
        }

        // Step 5: Inform completion
        System.out.println("\nSafety verification logic successfully executed.");
    }
}
