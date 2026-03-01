import java.util.*;

/**
 * CPSC 233 Project Data file.
 *
 * This file includes a helper class of static functions and storage structures named Data.
 * Collects input from Menu.java, interprets it, then sends an output back to Menu.java
 */

public class Data extends Workout{
    public static final int INDEX_NAME = 0;
    public static final int INDEX_MODEL = 1;
    public static final int INDEX_MANUFACTURING_YEAR = 2;
    public static final int INDEX_MILLAGE = 3;
    public static final int INDEX_HORSEPOWER = 4;
    public static final int INDEX_PRICE = 5;

    public static void main(String[] args) {
        // HashSet for User ID's, Workout ID's
        HashSet<Integer> userID = new HashSet<Integer>();
        HashSet<Integer> workoutID = new HashSet<Integer>();

        // Hashmaps for Workouts, Users
        HashMap<Integer, HashMap<Integer, String>> Workouts = new HashMap<Integer, HashMap<Integer, String>>();
        HashMap<Integer, String> userNames = new HashMap<Integer, String>();

        // Workout types
        final int RUNNING = 3;
        final int CYCLING = 4;
        final int WALKING = 5;
        final int SWIMMING = 6;
        final int WEIGHTLIFTING = 7;
    }

    /* Implementing:

    Add a new User (1)
    Edit a User (9)
    Delete a User (10)

     */
    public static boolean addUser(String name) {
        return true;
    }
    public static boolean editUser(String name) {
        return true;
    }
    public static boolean deleteUser(String name) {
        return true;
    }

    /* Implementing:

    Add a workout for a User with date, duration, and workout type (2)
    Add running details (distance, heart rate, etc.) (3)
    Add cycling details (distance, heart rate, etc.) (4)
    Add walking details (distance, heart rate, etc.) (5)
    Add swimming details (distance, heart rate, etc.) (6)
    Add weightlifting details (type, reps, sets, weight) (7)

    Using inheritance with Workout class
     */
    public static boolean addWorkout(String date, int duration, int workoutType) {
        return true;
    }

    public static int[] getAllVehicles() {
        int[] numbers = new int[5];
        return numbers;
    }
}

class Workout {
    public boolean addWorkoutType(int workoutType) {
        return true;
    }
    public boolean editWorkoutType(int workoutType) {
        return true;
    }
    public boolean addDistance(float distance) {
        return true;
    }
    public boolean editDistance(float distance) {
        return true;
    }
    public boolean addHeartRate(int rate) {
        return true;
    }
    public boolean editHeartRate(int rate) {
        return true;
    }
}