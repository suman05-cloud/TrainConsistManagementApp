import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * TrainConsistManagementApp - Use Case 13: Loop vs Stream Performance Measurement.
 * This implementation performs micro-benchmarking using System.nanoTime() 
 * to compare the execution time of imperative for-loops against 
 * declarative stream pipelines for data processing.
 */
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // Step 1: Start the application
        System.out.println("=== Train Consist Management App (UC13) ===");

        // Step 2: Prepare a large collection of bogies for testing
        List<String> bogies = new ArrayList<>();
        for (int i = 0; i < 50000; i++) {
            bogies.add("BOGIE_ID_" + i);
        }
        System.out.println("Testing collection prepared with 50,000 bogie entries.");

        // Step 3: Benchmarking Loop-Based Logic
        System.out.println("\nStarting LOOP filtering benchmark...");
        long loopStart = System.nanoTime();
        
        List<String> loopResult = new ArrayList<>();
        for (String b : bogies) {
            if (b.endsWith("7") || b.endsWith("3")) {
                loopResult.add(b);
            }
        }
        
        long loopEnd = System.nanoTime();
        long loopDuration = loopEnd - loopStart;
        System.out.println("LOOP result size: " + loopResult.size());
        System.out.println("LOOP execution time: " + loopDuration + " nanoseconds.");

        // Step 4: Benchmarking Stream-Based Logic
        System.out.println("\nStarting STREAM filtering benchmark...");
        long streamStart = System.nanoTime();

        List<String> streamResult = bogies.stream()
                                          .filter(b -> b.endsWith("7") || b.endsWith("3"))
                                          .collect(Collectors.toList());

        long streamEnd = System.nanoTime();
        long streamDuration = streamEnd - streamStart;
        System.out.println("STREAM result size: " + streamResult.size());
        System.out.println("STREAM execution time: " + streamDuration + " nanoseconds.");

        // Step 5: Final Comparison
        System.out.println("\n--- Performance Awareness Analysis ---");
        System.out.println("Loop Total: " + loopDuration + " ns");
        System.out.println("Stream Total: " + streamDuration + " ns");
        System.out.println("\nData-driven decision ready for large scale consist processing.");
    }
}
