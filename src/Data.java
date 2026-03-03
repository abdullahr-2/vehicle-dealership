import java.util.*;
import java.util.ArrayList;
/**
 * CPSC 233 Project Data file.
 *
 * This file includes a helper class of static functions and storage structures named Data.
 * Collects input from Menu.java, interprets it, then sends an output back to Menu.java
 */

public class Data {
    // Initialize ID for vehicle's
    public static int newVehicleID = 0;

    // Hashset for storing vehicle ID's
    private static final HashSet<Integer> vehicleIDs = new HashSet<Integer>();

    // Hashmap to store all vehicle details (K=newVehicleID, V={detail})
    private static final HashMap<Integer, String> vehicleTypes = new HashMap<Integer, String>();
    private static final HashMap<Integer, String> vehicleNames = new HashMap<Integer, String>();
    private static final HashMap<Integer, Double> vehiclePrices = new HashMap<Integer, Double>();
    private static final HashMap<Integer, Integer> vehicleHorsepowers = new HashMap<Integer, Integer>();
    private static final HashMap<Integer, Integer> vehicleMileages = new HashMap<Integer, Integer>();
    private static final HashMap<Integer, Integer> vehicleManufacturingYears = new HashMap<Integer, Integer>();

    // Function to get a new ID for a new vehicle
    private static int makeNewVehicleID() {
        newVehicleID += 1;
        return newVehicleID;
    }

    // Allows us to manually delete all current data (useful for unit tests)
    public static void resetData() {
        newVehicleID = 0;

        vehicleIDs.clear();
        vehicleTypes.clear();
        vehicleNames.clear();
        vehiclePrices.clear();
        vehicleHorsepowers.clear();
        vehicleMileages.clear();
        vehicleManufacturingYears.clear();
    }

    /**
     * A function which allows us to retrieve a vehicle ID given a vehicle name
     *
     * @param vehicleName: a String corresponding to the name of the vehicle which we want to find the vehicle ID of
     * @return an int which is the vehicle ID of the requested vehicle
     */
    public static ArrayList<Integer> getIDsFromName(String vehicleName) {
        ArrayList<Integer> idList = new ArrayList<>();

        for (Integer id : vehicleNames.keySet()) {
            if (vehicleNames.get(id).equals(vehicleName)) {
                idList.add(id);
            }
        }
        return idList;
    }
    public static Set<Integer> getAllVehicleIDs() {
        return vehicleIDs;
    }

    public static Map<Integer, String> getNamesMap() {
        return vehicleNames;
    }
    public static Map<Integer, String> getTypesMap() {
        return vehicleTypes;
    }

    public static Map<Integer, Double> getPricesMap() {
        return vehiclePrices;
    }
    public static Map<Integer, Integer> getHorsepowersMap() {
        return vehicleHorsepowers;
    }

    public static Map<Integer, Integer> getMileagesMap() {
        return vehicleMileages;
    }

    public static Map<Integer, Integer> getManufacturingYearsMap() {
        return vehicleManufacturingYears;
    }
    public static String getVehicleTypeFromID(int vehicleID) {
        return vehicleTypes.get(vehicleID);
    }

    public static String getVehicleNameFromID(int vehicleID) {
        return vehicleNames.get(vehicleID);
    }

    public static double getVehiclePriceFromID(int vehicleID) {
        return vehiclePrices.get(vehicleID);
    }

    public static int getVehicleHorsepowerFromID(int vehicleID) {
        return vehicleHorsepowers.get(vehicleID);
    }

    public static int getVehicleMileageFromID(int vehicleID) {
        return vehicleMileages.get(vehicleID);
    }

    public static int getVehicleManufacturingYearFromID(int vehicleID) {
        return vehicleManufacturingYears.get(vehicleID);
    }

    // Function to add general vehicle information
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

    public static String[] getVehiclesInfo(int id){
        if (vehicleIDs.contains(id)) {
            String type = vehicleTypes.get(id);
            String name = vehicleNames.get(id);
            String price = String.format("%.2f", vehiclePrices.get(id)); // Rounds displayed price to two decimals
            String horsepower = String.valueOf(vehicleHorsepowers.get(id));
            String mileage = String.valueOf(vehicleMileages.get(id));
            String manufacturingYear = String.valueOf(vehicleManufacturingYears.get(id));
            return new String[]{ name, type, price, mileage, horsepower, manufacturingYear};
        }
        else {
            return null;
        }

    }

    public static ArrayList<Integer> getAllSpecificInfo(ArrayList<Integer> theList){
        ArrayList<Integer> allSpecificInfo = new ArrayList<>();
        for(Integer value: theList) {
            if(!allSpecificInfo.contains(value)){
                allSpecificInfo.add(value);
            }
        }

        return allSpecificInfo;
    }

    public static List<Integer> getTopThree(ArrayList<Integer> specificInfo){
        getAllSpecificInfo(specificInfo).sort(Collections.reverseOrder());
        return specificInfo.subList(0, 3);
    }

    public static List<Integer> getBottomThree(ArrayList<Integer> specificInfo){
        Collections.sort(getAllSpecificInfo(specificInfo));
        return specificInfo.subList(0, 3);
    }

    public static int getGeneralVehicleCount() {
        return vehicleIDs.size();
    }

    public static int getVehicleCountByType(String targetType) {
        int vehicleCount = 0;

        for (String vehicleType : vehicleTypes.values()) {
            if (vehicleType.equals(targetType)) { vehicleCount += 1; }
        }

        return vehicleCount;
    }

    public static double getAverage(ArrayList<Double> numList) {
        double totalPrice = 0;
        int count = 0;

        for (double price : numList ) {
            totalPrice += price;
            count++;
        }

        return totalPrice/count;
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