import javax.swing.*;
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
    public static int vehicleID = 0;

    // Function to get a new ID for a new vehicle
    public static int makeNewVehicleID() {
        vehicleID += 1;
        return vehicleID;
    }

    // Hashset for storing vehicle ID's
    public static HashSet<Integer> vehicleIDs = new HashSet<Integer>();

    // Hashmap to store all vehicle details (K=vehicleID, V={detail})
    public static HashMap<Integer, String> vehicleTypes = new HashMap<Integer, String>();
    public static HashMap<Integer, String> vehicleNames = new HashMap<Integer, String>();
    public static HashMap<Integer, Float> vehiclePrices = new HashMap<Integer, Float>();
    public static HashMap<Integer, Integer> vehicleHorsepowers = new HashMap<Integer, Integer>();
    public static HashMap<Integer, Integer> vehicleMileages = new HashMap<Integer, Integer>();
    public static HashMap<Integer, Integer> vehicleManufacturingYears = new HashMap<Integer, Integer>();

    // Function to add general vehicle information
    public void addVehicle(String type, String name, float price, int horsepower, int mileage, int manufacturingYear) {
        // Add details of new vehicle into vehicle set/hashmaps w/ keys being new vehicle's ID
        int newVehicleID = makeNewVehicleID();
        vehicleIDs.add(newVehicleID);
        vehicleTypes.put(newVehicleID, type);
        vehicleNames.put(newVehicleID, name);
        vehiclePrices.put(newVehicleID, price);
        vehicleHorsepowers.put(newVehicleID, horsepower);
        vehicleMileages.put(newVehicleID, mileage);
        vehicleManufacturingYears.put(newVehicleID, manufacturingYear);
    }
}

// Different Vehicle classes that inherit Vehicle

class Car extends Vehicle {
    public void addCar(String name, float price, int horsepower, int mileage, int manufacturingYear) {
        // Add details of new Car into vehicle hashmaps
        addVehicle("Car", name, price, horsepower, mileage, manufacturingYear);

        // Add specialized Car details (coming soon)
    }
}

class Motorcycle extends Vehicle {
    public void addMotorcycle(String name, float price, int horsepower, int mileage, int manufacturingYear) {
        // Add details of new Motorcycle into vehicle hashmaps
        addVehicle("Motorcycle", name, price, horsepower, mileage, manufacturingYear);

        // Add specialized Motorcycle details (coming soon)
    }
}

class Truck extends Vehicle {
    public void addTruck(String name, float price, int horsepower, int mileage, int manufacturingYear) {
        // Add details of new Truck into vehicle hashmaps
        addVehicle("Truck", name, price, horsepower, mileage, manufacturingYear);

        // Add specialized Truck details (coming soon)

    }
}

class Plane extends Vehicle {
    public void addPlane(String name, float price, int horsepower, int mileage, int manufacturingYear) {
        // Add details of new Plane into vehicle hashmaps w/ keys being vehicle ID's
        addVehicle("Plane", name, price, horsepower, mileage, manufacturingYear);

        // Add specialized Plane details (coming soon)
    }
}