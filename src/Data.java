import java.util.*;

/**
 * CPSC 233 Project Data file.
 *
 * This file includes a helper class of static functions and storage structures named Data.
 * Collects input from Menu.java, interprets it, then sends an output back to Menu.java
 */

public class Data {
    public static void main(String[] args) {
        // HashSet might be a better data type
        ArrayList<Integer> userCodes = new ArrayList<Integer>();

        // Hashmaps for Workouts, Users
        HashMap<Integer, HashMap<Integer, String>> Workouts = new HashMap<Integer, HashMap<Integer, String>>();
        HashMap<Integer, String> userNames = new HashMap<Integer, String>();
    }
}
