import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * TrainConsistManagementApp - Use Case 11: Format Validation.
 * This use case demonstrates the use of Java Regular Expressions (Regex) 
 * to validate Train IDs and Cargo Codes against specific naming conventions 
 * required by the business logic.
 */
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // Step 1: Initialize the application
        System.out.println("=== Train Consist Management App (UC11) ===");

        // Step 2: Define Regex patterns
        // Pattern for Train ID: TRN- followed by 4 digits (e.g. TRN-1234)
        String trainIdRegex = "TRN-\\d{4}";
        // Pattern for Cargo Code: PET- followed by 2 uppercase letters (e.g. PET-AB)
        String cargoCodeRegex = "PET-[A-Z]{2}";

        // Step 3: Pre-process Validation Patterns (Compilation)
        Pattern trainIdPattern = Pattern.compile(trainIdRegex);
        Pattern cargoCodePattern = Pattern.compile(cargoCodeRegex);

        // Step 4: Simulate user inputs for validation
        String[] trainIdInputs = {"TRN-1234", "TRAIN-1234", "TRN-99", "TRN-8888"};
        String[] cargoCodeInputs = {"PET-AB", "PET-12", "PET-XYZ", "PET-BC"};

        // Step 5: Perform Train ID Validations
        System.out.println("\n>>> Validating Train ID Formats:");
        for (String id : trainIdInputs) {
            Matcher matcher = trainIdPattern.matcher(id);
            if (matcher.matches()) {
                System.out.println("[VALID] Train ID: " + id);
            } else {
                System.out.println("[INVALID] Train ID: " + id + " (Format must be TRN-####)");
            }
        }

        // Step 6: Perform Cargo Code Validations
        System.out.println("\n>>> Validating Cargo Code Formats:");
        for (String code : cargoCodeInputs) {
            Matcher matcher = cargoCodePattern.matcher(code);
            if (matcher.matches()) {
                System.out.println("[VALID] Cargo Code: " + code);
            } else {
                System.out.println("[INVALID] Cargo Code: " + code + " (Format must be PET-XX)");
            }
        }

        // Step 7: Final output
        System.out.println("\nData integrity check complete. Validation logic operational.");
    }
}
