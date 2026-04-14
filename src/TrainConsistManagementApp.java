import java.util.Arrays;

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App (UC18) ===");
        
        String[] bogieIds = {"B-101", "B-205", "B-309", "B-412", "B-520"};
        String searchTarget = "B-309";
        
        System.out.println("Bogie IDs: " + Arrays.toString(bogieIds));
        System.out.println("Searching for: " + searchTarget);
        
        boolean found = false;
        int position = -1;
        
        for (int i = 0; i < bogieIds.length; i++) {
            if (bogieIds[i].equals(searchTarget)) {
                found = true;
                position = i;
                break;
            }
        }
        
        if (found) {
            System.out.println("MATCH FOUND: Bogie " + searchTarget + " identified at index " + position + ".");
        } else {
            System.out.println("NO MATCH: Bogie " + searchTarget + " was not found in the manifest.");
        }
        
        System.out.println("Process Complete: Sequential traversal finished.");
    }
}
