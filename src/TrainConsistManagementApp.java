import java.util.ArrayList;
import java.util.List;

/**
 * TrainConsistManagementApp - Use Case 10: Seating Capacity Aggregation.
 * This implementation utilizes the Stream reduce() operation to combine 
 * multiple numeric values into a single summary metric, representing 
 * the total capacity of the train.
 */
class Bogie {
    private String name;
    private int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public String getName() { return name; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        return name + " [" + capacity + "]";
    }
}

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // Step 1: Start application
        System.out.println("=== Train Consist Management App (UC10) ===");

        // Step 2: Populate bogie list
        List<Bogie> bogies = new ArrayList<>();
        System.out.println("Assembling train for capacity analysis...");
        bogies.add(new Bogie("Engine-Prime", 0));
        bogies.add(new Bogie("Sleeper-A", 72));
        bogies.add(new Bogie("Sleeper-B", 72));
        bogies.add(new Bogie("AC-Chair-X", 56));
        bogies.add(new Bogie("First-Class-Y", 24));
        bogies.add(new Bogie("General-Z", 90));

        // Step 3: Chain map() and reduce() for numeric aggregation
        // Requirement: map(b -> b.capacity).reduce(0, Integer::sum)
        System.out.println("\nCalculating total seating capacity using Stream reduction...");
        int totalSeats = bogies.stream()
                               .map(Bogie::getCapacity)
                               .reduce(0, (sum, cap) -> sum + cap);

        // Step 4: Display operational metrics
        System.out.println(">>> Total Operational Capacity: " + totalSeats + " seats.");
        
        // Step 5: Final output
        System.out.println("\nStatistical summary complete. Aggregate data is now available for planning.");
    }
}
