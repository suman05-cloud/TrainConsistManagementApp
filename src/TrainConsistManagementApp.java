import java.util.LinkedList;

/**
 * TrainConsistManagementApp - Use Case 4: Sequential Bogie Management using LinkedList.
 * LinkedList provides powerful methods for head/tail manipulations through the 
 * Deque interface, which naturally models how rail cars are added or removed.
 */
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // Step 1: Initialize the application
        System.out.println("=== Train Consist Management App (UC4) ===");

        // Step 2: Create a LinkedList for the consist
        // It's a doubly linked list that maintains insertion order and allows 
        // quick manipulations at both ends.
        LinkedList<String> consist = new LinkedList<>();

        // Step 3: Add bogies sequentially to the train
        consist.add("Engine");    // Head
        consist.add("Sleeper");
        consist.add("AC");
        consist.add("Cargo");
        consist.add("Guard");     // Tail
        System.out.println("Initial consist: " + consist);

        // Step 4: Insert a 'Pantry Car' at index 2 (between Sleeper and AC)
        System.out.println("Inserting 'Pantry Car' at index 2...");
        consist.add(2, "Pantry Car");
        System.out.println("Consist after insertion: " + consist);

        // Step 5: Remove the first and last bogies
        // Models detachment of locomative and guard van for maintenance or shunting.
        System.out.println("Detaching First Bogie (Engine)...");
        String removedFirst = consist.removeFirst();
        
        System.out.println("Detaching Last Bogie (Guard)...");
        String removedLast = consist.removeLast();

        System.out.println("Detached bogies: '" + removedFirst + "' and '" + removedLast + "'");

        // Step 6: Display the final ordered train consist
        System.out.println("Final Sequence of the Train: " + consist);
        System.out.println("Linked Nodes structure demonstrates efficient shunting operations.");
    }
}
