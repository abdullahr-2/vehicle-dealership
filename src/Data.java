import java.util.*;

/**
 * CPSC 233 Project Data file.
 *
 * This file includes a helper class of static functions and storage structures named Data.
 * Collects input from Menu.java, interprets it, then sends an output back to Menu.java
 */

public class Data {
    public static void main() {

    }
}

class Vehicle extends Data {
    // Initialize ID for vehicle's
    public static int vehicleID = 1;

    // Hashset for storing vehicle ID's
    HashSet<Integer> vehicleIDs = new HashSet<Integer>();

    // Hashmap to store all vehicle details (K=vehicleID, V={detail})
    HashMap<Integer, String> vehicleTypes = new HashMap<Integer, String>();
    HashMap<Integer, String> vehicleNames = new HashMap<Integer, String>();
    HashMap<Integer, Float> vehiclePrices = new HashMap<Integer, Float>();
    HashMap<Integer, Integer> vehicleHorsepowers = new HashMap<Integer, Integer>();
    HashMap<Integer, Integer> vehicleMileages = new HashMap<Integer, Integer>();
    HashMap<Integer, Integer> vehicleManufacturingYears = new HashMap<Integer, Integer>();
}


// Different Vehicle classes that inherit Vehicle

class Car extends Vehicle {
}

class Motorcycle extends Vehicle {
}

class Truck extends Vehicle {
}

class Plane extends Vehicle {
}