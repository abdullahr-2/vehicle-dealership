import java.util.*;

/**
 * CPSC 233 Project Data file.
 *
 * This file includes a helper class of static functions and storage structures named Data.
 * Collects input from Menu.java, interprets it, then sends an output back to Menu.java
 */

public class Data {
    // Initialize ID for vehicle's
    public static int newVehicleID = 0;

    // Function to get a new ID for a new vehicle
    private static int makeNewVehicleID() {
        newVehicleID += 1;
        return newVehicleID;
    }

    // Hashset for storing vehicle ID's
    public static HashSet<Integer> vehicleIDs = new HashSet<Integer>();

    // Hashmap to store all vehicle details (K=newVehicleID, V={detail})
    public static HashMap<Integer, String> vehicleTypes = new HashMap<Integer, String>();
    public static HashMap<Integer, String> vehicleNames = new HashMap<Integer, String>();
    public static HashMap<Integer, Double> vehiclePrices = new HashMap<Integer, Double>();
    public static HashMap<Integer, Integer> vehicleHorsepowers = new HashMap<Integer, Integer>();
    public static HashMap<Integer, Integer> vehicleMileages = new HashMap<Integer, Integer>();
    public static HashMap<Integer, Integer> vehicleManufacturingYears = new HashMap<Integer, Integer>();

    // Retrieve a vehicle ID from Menu.java when given a name
    public static int getIDFromName(String vehicleName) {
        for (Integer id : vehicleNames.keySet()) {
            if (vehicleNames.get(id).equals(vehicleName)) {
                return id;
            }
        }

        return -1; // Not found
    }

    /**
     * Function to add general vehicle information and the information to data structures
     *
     * @param type: a String indicating the vehicle type (Car/Motorcycle/Truck/Plane)
     * @param name: a String registered as the vehicle's name
     * @param price: a double corresponding to the vehicle's price
     * @param horsepower:an int corresponding to the vehicle's horsepower
     * @param mileage: an int corresponding to the vehicle's mileage
     * @param manufacturingYear: an int corresponding to the vehicle's manufacturing year
     * @return true if the vehicle was successfully registered, false otherwise
      */
    public static boolean addVehicle(String type, String name, double price, int horsepower, int mileage, int manufacturingYear) {
        // Add details of new vehicle into vehicle set/hashmaps w/ keys being new vehicle's ID
        int newVehicleID = makeNewVehicleID();
        vehicleIDs.add(newVehicleID);
        vehicleTypes.put(newVehicleID, type);
        vehicleNames.put(newVehicleID, name);
        vehiclePrices.put(newVehicleID, price);
        vehicleHorsepowers.put(newVehicleID, horsepower);
        vehicleMileages.put(newVehicleID, mileage);
        vehicleManufacturingYears.put(newVehicleID, manufacturingYear);

        return true;
    }

    /**
     * Function to edit the name of a registered vehicle
     *
     * @param vehicleID: an int representing a vehicle's registered ID
     * @param replacedName: a String which is to be the vehicle's new name
     */
    public static void editVehicleName(int vehicleID, String replacedName) {
        vehicleNames.replace(vehicleID, replacedName);
    }

    /**
     * Function to edit the price of a registered vehicle
     * @param vehicleID: an int representing a vehicle's registered ID
     * @param replacedPrice: a double which is to be the vehicle's new price
     */
    public static void editVehiclePrice(int vehicleID, double replacedPrice) {
        vehiclePrices.replace(vehicleID, replacedPrice);
    }

    /**
     * Function to edit the horsepower of a registered vehicle
     *
     * @param vehicleID: an int representing a vehicle's registered ID
     * @param replacedHorsepower: an int which is to be the vehicle's new horsepower
     */
    public static void editVehicleHorsepower(int vehicleID, int replacedHorsepower) {
        vehicleHorsepowers.replace(vehicleID, replacedHorsepower);
    }

    /**
     * Function to edit the mileage of a registered vehicle
     *
     * @param vehicleID: an int representing a vehicle's registered ID
     * @param replacedMileage: an int which is to be the vehicle's new horsepower
     */
    public static void editVehicleMileage(int vehicleID, int replacedMileage) {
        vehicleMileages.replace(vehicleID, replacedMileage);
    }

    /**
     * Function to edit the manufacturing year of a registered vehicle
     *
     * @param vehicleID: an int representing a vehicle's registered ID
     * @param replacedManufacturingYear: an int which is to be the vehicle's new horsepower
     */
    public static void editVehicleManufacturingYear(int vehicleID, int replacedManufacturingYear) {
        vehicleManufacturingYears.replace(vehicleID, replacedManufacturingYear);
    }

    /**
     * Function to delete a vehicle (clear all it's information from the data structures)
     *
     * @param vehicleID: an int representing a vehicle's registered ID
     */
    public static void deleteVehicle(int vehicleID) {
        vehicleIDs.remove(vehicleID);
        vehicleTypes.remove(vehicleID);
        vehicleNames.remove(vehicleID);
        vehiclePrices.remove(vehicleID);
        vehicleHorsepowers.remove(vehicleID);
        vehicleMileages.remove(vehicleID);
        vehicleManufacturingYears.remove(vehicleID);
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
}

// Content for later in project (Includes inheritance)
/*
class Vehicle extends Data {
    // Initialize ID for vehicle's
    public static int newVehicleID = 0;

    // Function to get a new ID for a new vehicle
    public static int makeNewVehicleID() {
        newVehicleID += 1;
        return newVehicleID;
    }

    // Hashset for storing vehicle ID's
    public static HashSet<Integer> vehicleIDs = new HashSet<Integer>();

    // Hashmap to store all vehicle details (K=newVehicleID, V={detail})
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
 */