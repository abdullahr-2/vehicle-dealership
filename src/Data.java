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

    // Function to add general vehicle information
    public static void addVehicle(String type, String name, double price, int horsepower, int mileage, int manufacturingYear) {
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

    // Function to edit vehicle name
    public static void editVehicleName(int vehicleID, String replacedName) {
        vehicleNames.replace(vehicleID, replacedName);
    }
    // Function to edit vehicle price
    public static void editVehiclePrice(int vehicleID, double replacedPrice) {
        vehiclePrices.replace(vehicleID, replacedPrice);
    }
    // Function to edit vehicle horsepower
    public static void editVehicleHorsepower(int vehicleID, int replacedHorsepower) {
        vehicleHorsepowers.replace(vehicleID, replacedHorsepower);
    }
    // Function to edit vehicle mileage
    public static void editVehicleMileage(int vehicleID, int replacedMileage) {
        vehicleMileages.replace(vehicleID, replacedMileage);
    }
    // Function to edit vehicle manufacturing year
    public static void editVehicleManufacturingYear(int vehicleID, int replacedManufacturingYear) {
        vehicleManufacturingYears.replace(vehicleID, replacedManufacturingYear);
    }

    // Delete a Vehicle and all its attributes
    public static void deleteVehicle(int vehicleID) {
        vehicleIDs.remove(vehicleID);
        vehicleTypes.remove(vehicleID);
        vehicleNames.remove(vehicleID);
        vehiclePrices.remove(vehicleID);
        vehicleHorsepowers.remove(vehicleID);
        vehicleMileages.remove(vehicleID);
        vehicleManufacturingYears.remove(vehicleID);
    }

    // Get All vehicles and their attributes
    public static ArrayList<String[]> getAllVehicles(){
        ArrayList<String[]> allVehicles = new ArrayList<>();
        int[] vehicleIDsIterable = new int[vehicleIDs.size()];

        // The following 4 lines of code were assisted by Google's "AI in search" feature using Google Gemini
        int index = 0;
        for (Integer i : vehicleIDs) {
            vehicleIDsIterable[index++] = i;
        }

        for (int j : vehicleIDsIterable) {
            String type = Data.vehicleTypes.get(j);
            String name = Data.vehicleNames.get(j);
            String price = String.valueOf(Data.vehiclePrices.get(j));
            String horsepower = String.valueOf(Data.vehicleHorsepowers.get(j));
            String mileage = String.valueOf(Data.vehicleMileages.get(j));
            String manufacturingYear = String.valueOf(Data.vehicleManufacturingYears.get(j));

            allVehicles.add(new String[]{type, name, price, horsepower, mileage, manufacturingYear});
        }
        return allVehicles;
    }

    // Get all Vehicles and their attributes if they are a specific type
    public static ArrayList<String[]> getTypeOfVehicles(String typeOfVehicle){
        ArrayList<String[]> allVehicles = new ArrayList<>();
        int[] vehicleIDsIterable = new int[vehicleIDs.size()];

        // The following 4 lines of code were assisted by Google's "AI in search" feature using Google Gemini (and copied from getAllVehicles)
        int index = 0;
        for (Integer i : vehicleIDs) {
            vehicleIDsIterable[index++] = i;
        }

        for (int j : vehicleIDsIterable) {
            if (Objects.equals(typeOfVehicle, Data.vehicleTypes.get(j))) {
                String type = Data.vehicleTypes.get(j);
                String name = Data.vehicleNames.get(j);
                String price = String.valueOf(Data.vehiclePrices.get(j));
                String horsepower = String.valueOf(Data.vehicleHorsepowers.get(j));
                String mileage = String.valueOf(Data.vehicleMileages.get(j));
                String manufacturingYear = String.valueOf(Data.vehicleManufacturingYears.get(j));

                allVehicles.add(new String[]{type, name, price, horsepower, mileage, manufacturingYear});
            }
        }
        return allVehicles;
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