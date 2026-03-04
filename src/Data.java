import java.util.*;
import java.util.ArrayList;

/**
 * March 4, 2025
 *
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 *
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 *
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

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

    /**
     * Increments the newVehicleID int (starts at 0) for each function call
     * @return the newly incremented newVehicleID int
     */
    private static int makeNewVehicleID() {
        newVehicleID += 1;
        return newVehicleID;
    }

    /**
     * Allows us to manually delete all current data (useful for unit tests)
     */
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
     * @param vehicleName A String corresponding to the name of the vehicle which we want to find the vehicle ID of
     * @return An int which is the vehicle ID of the requested vehicle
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

    /**
     * Getter for the set of vehicleIDs
     * @return The Integer Set of vehicleIDs
     */
    public static Set<Integer> getAllVehicleIDs() {
        return vehicleIDs;
    }

    /**
     * Getter for the map of vehicleIDs (keys) and vehicle names (values)
     * @return The Integer, String HashMap of vehicleIDs and vehicle names
     */
    public static Map<Integer, String> getNamesMap() {
        return vehicleNames;
    }

    /**
     * Getter for the map of vehicleIDs (keys) and vehicle types (values)
     * @return The Integer, String HashMap of vehicleIDs and vehicle types
     */
    public static Map<Integer, String> getTypesMap() {
        return vehicleTypes;
    }

    /**
     * Getter for the map of vehicleIDs (keys) and vehicle prices (values)
     * @return The Integer, Double HashMap of vehicleIDs and vehicle prices
     */
    public static Map<Integer, Double> getPricesMap() {
        return vehiclePrices;
    }

    /**
     * Getter for the map of vehicleIDs (keys) and vehicle horsepowers (values)
     * @return The Integer, Integer HashMap of vehicleIDs and vehicle horsepowers
     */
    public static Map<Integer, Integer> getHorsepowersMap() {
        return vehicleHorsepowers;
    }

    /**
     * Getter for the map of vehicleIDs (keys) and vehicle mileages (values)
     * @return The Integer, Integer HashMap of vehicleIDs and vehicle mileages
     */
    public static Map<Integer, Integer> getMileagesMap() {
        return vehicleMileages;
    }

    /**
     * Getter for the map of vehicleIDs (keys) and vehicle manufacturing years (values)
     * @return The Integer, Integer HashMap of vehicleIDs and vehicle manufacturing years
     */
    public static Map<Integer, Integer> getManufacturingYearsMap() {
        return vehicleManufacturingYears;
    }

    /**
     * Getter for the vehicle type mapped to a requested vehicle ID
     * @param vehicleID The int of the vehicleID of which we want the vehicle type for
     * @return The vehicle type String mapped to the vehicleID parameter
     */
    public static String getVehicleTypeFromID(int vehicleID) {
        return vehicleTypes.get(vehicleID);
    }

    /**
     * Getter for the vehicle name mapped to a requested vehicle ID
     * @param vehicleID The int of the vehicleID of which we want the vehicle name for
     * @return The vehicle name mapped String to the vehicleID parameter
     */
    public static String getVehicleNameFromID(int vehicleID) {
        return vehicleNames.get(vehicleID);
    }

    /**
     * Getter for the vehicle price mapped to a requested vehicle ID
     * @param vehicleID The int of the vehicleID of which we want the vehicle price for
     * @return The vehicle price Double mapped to the vehicleID parameter
     */
    public static double getVehiclePriceFromID(int vehicleID) {
        return vehiclePrices.get(vehicleID);
    }

    /**
     * Getter for the vehicle horsepower mapped to a requested vehicle ID
     * @param vehicleID The int of the vehicleID of which we want the vehicle horsepower for
     * @return The vehicle horsepower Integer mapped to the vehicleID parameter
     */
    public static int getVehicleHorsepowerFromID(int vehicleID) {
        return vehicleHorsepowers.get(vehicleID);
    }

    /**
     * Getter for the vehicle mileage mapped to a requested vehicle ID
     * @param vehicleID The int of the vehicleID of which we want the vehicle mileage for
     * @return The vehicle mileage Integer mapped to the vehicleID parameter
     */
    public static int getVehicleMileageFromID(int vehicleID) {
        return vehicleMileages.get(vehicleID);
    }

    /**
     * Getter for the vehicle manufacturing year mapped to a requested vehicle ID
     * @param vehicleID The int of the vehicleID of which we want the vehicle manufacturing year for
     * @return The vehicle manufacturing year Integer mapped to the vehicleID parameter
     */
    public static int getVehicleManufacturingYearFromID(int vehicleID) {
        return vehicleManufacturingYears.get(vehicleID);
    }

    /**
     * Function to add info of a newly created vehicle to their respective data structures
     *
     * @param type A String representing the vehicle's type
     * @param name A String representing the vehicle's name
     * @param price A double representing the vehicle's double
     * @param horsepower An int representing the vehicle's horsepower
     * @param mileage An int representing the vehicle's mileage
     * @param manufacturingYear An int representing the vehicle's manufacturing year
     */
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

    /**
     * Function to edit the vehicle name mapped to a vehicle ID
     *
     * @param vehicleID The vehicleID int of the vehicle being edited
     * @param replacedName The name String replacing the old name
     */
    public static void editVehicleName(int vehicleID, String replacedName) {
        vehicleNames.replace(vehicleID, replacedName);
    }

    /**
     * Function to edit the vehicle price mapped to a vehicle ID
     *
     * @param vehicleID The vehicleID int of the vehicle being edited
     * @param replacedPrice The price double replacing the old price
     */
    public static void editVehiclePrice(int vehicleID, double replacedPrice) {
        vehiclePrices.replace(vehicleID, replacedPrice);
    }

    /**
     * Function to edit the vehicle horsepower mapped to a vehicle ID
     *
     * @param vehicleID The vehicleID int of the vehicle being edited
     * @param replacedHorsepower The horsepower int replacing the old horsepower
     */
    public static void editVehicleHorsepower(int vehicleID, int replacedHorsepower) {
        vehicleHorsepowers.replace(vehicleID, replacedHorsepower);
    }

    /**
     * Function to edit the vehicle mileage mapped to a vehicle ID
     *
     * @param vehicleID The vehicleID int of the vehicle being edited
     * @param replacedMileage The mileage int replacing the old mileage
     */
    public static void editVehicleMileage(int vehicleID, int replacedMileage) {
        vehicleMileages.replace(vehicleID, replacedMileage);
    }

    /**
     * Function to edit the vehicle manufacturing year mapped to a vehicle ID
     *
     * @param vehicleID The vehicleID int of the vehicle being edited
     * @param replacedManufacturingYear The manufacturing year int replacing the old manufacturing year
     */
    public static void editVehicleManufacturingYear(int vehicleID, int replacedManufacturingYear) {
        vehicleManufacturingYears.replace(vehicleID, replacedManufacturingYear);
    }

    /**
     * Function to remove all the vehicle info associated with an inputted vehicle ID
     *
     * @param vehicleID The vehicleID of the vehicle whose info is being removed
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

    /**
     * Getter function to retrieve all vehicle info associated with an inputted vehicle ID
     *
     * @param vehicleID The vehicleID of the vehicle whose info is being retrieved
     * @return If vehicleID is valid: an Array of Strings containing all the vehicle info associated with the vehicleID parameter,
     *         otherwise returns null
     */
    public static String[] getVehiclesInfo(int vehicleID){
        if (vehicleIDs.contains(vehicleID)) {
            String type = vehicleTypes.get(vehicleID);
            String name = vehicleNames.get(vehicleID);
            String price = String.format("%.2f", vehiclePrices.get(vehicleID)); // Rounds displayed price to two decimals
            String horsepower = String.valueOf(vehicleHorsepowers.get(vehicleID));
            String mileage = String.valueOf(vehicleMileages.get(vehicleID));
            String manufacturingYear = String.valueOf(vehicleManufacturingYears.get(vehicleID));
            return new String[]{ type, name, price, mileage, horsepower, manufacturingYear};
        }
        else {
            return null;
        }
    }

    /**
     * Given an array list of integers, this will return the top or bottom N from the list, where N is a positive int
     *
     * @param listSize The number of highest or lowest values to retrieve
     * @param getTop True if retrieving top values, false otherwise
     * @param infoValuesList The array list of integers the functions is returning the top or bottom values of
     * @return The sorted integer array list of top or bottom values
     */
    public static ArrayList<Integer> getTopOrBottomFromIntList(int listSize, boolean getTop, ArrayList<Integer> infoValuesList){
        ArrayList<Integer> copiedList = new ArrayList<>(infoValuesList);

        // Sort on whether top or bottom is requested
        if (getTop) { copiedList.sort(Collections.reverseOrder()); } // Sorts into descending order (highest values first)
        else { Collections.sort(copiedList); } // Sorts into ascending order (lowest values first)

        ArrayList<Integer> sortedSublist = new ArrayList<>();
        int returnSize = Math.min(listSize, copiedList.size()); // In case the number of values in the copied list is less than the listSize parameter

        for (int i = 0; i < returnSize; i++ ) {
            sortedSublist.add(copiedList.get(i));
        }

        return sortedSublist;
    }

    /**
     * Given a vehicleID(Integer), infoValue(Integer) Map. This function will return the sorted vehicleIDs of the top or bottom values of the sorted infoValues
     *
     * @param listSize The number of highest or lowest values the function is retrieving the ID of
     * @param getTop True if retrieving ID of top values, false if retrieving ID of bottom values
     * @param infoMap The vehicleID (key) and info (value) map the functions is returning the ID of top or bottom values for
     * @return The sorted vehicleIDs the top or bottom info values are mapped to
     */
    public static ArrayList<Integer> getTopOrBottomIDsFromIntMap(int listSize, boolean getTop, Map<Integer, Integer> infoMap) {
        ArrayList<Integer> valuesList = new ArrayList<>(infoMap.values());

        ArrayList<Integer> sortedSublist = new ArrayList<>();
        sortedSublist = getTopOrBottomFromIntList(listSize, getTop, valuesList);

        ArrayList<Integer> resultIDs = new ArrayList<>();
        HashSet<Integer> usedIDs = new HashSet<>();

        for (Integer value : sortedSublist) {
            for (Integer id : infoMap.keySet()) {

                if (!usedIDs.contains(id) && infoMap.get(id).equals(value)) {
                    resultIDs.add(id);
                    usedIDs.add(id);
                    break; // Only get one vehicle per info value
                }
            }
        }

        return resultIDs;
    }

    /**
     * Given an array list of integers, this will return the top or bottom N from the list, where N is a positive int
     *
     * @param listSize The number of highest or lowest values to retrieve
     * @param getTop True if retrieving top values, false otherwise
     * @param infoValuesList The array list of doubles the functions is returning the top or bottom values of
     * @return The sorted double array list of top or bottom values
     */
    public static ArrayList<Double> getTopOrBottomFromDoubleList(int listSize, boolean getTop, ArrayList<Double> infoValuesList){
        ArrayList<Double> copiedList = new ArrayList<>(infoValuesList);

        // Sort on whether top or bottom is requested
        if (getTop) { copiedList.sort(Collections.reverseOrder()); } // Sorts into descending order (highest values first)
        else { Collections.sort(copiedList); } // Sorts into ascending order (lowest values first)

        ArrayList<Double> sortedSublist = new ArrayList<>();
        int returnSize = Math.min(listSize, copiedList.size()); // In case the number of values in the copied list is less than the listSize parameter

        for (int i = 0; i < returnSize; i++ ) {
            sortedSublist.add(copiedList.get(i));
        }

        return sortedSublist;
    }

    /**
     * Given a vehicleID(Integer), infoValue(Double) Map. This function will return the sorted vehicleIDs of the top or bottom values of the sorted infoValues
     *
     * @param listSize The number of highest or lowest values the function is retrieving the ID of
     * @param getTop True if retrieving ID of top values, false if retrieving ID of bottom values
     * @param infoMap The vehicleID (key) and info (value) map the functions is returning the ID of top or bottom values for
     * @return The sorted vehicleIDs the top or bottom info values are mapped to
     */
    public static ArrayList<Integer> getTopOrBottomIDsFromDoubleMap(int listSize, boolean getTop, Map<Integer, Double> infoMap) {
        ArrayList<Double> valuesList = new ArrayList<>(infoMap.values());

        ArrayList<Double> sortedSublist = new ArrayList<>();
        sortedSublist = getTopOrBottomFromDoubleList(listSize, getTop, valuesList);

        ArrayList<Integer> resultIDs = new ArrayList<>();
        HashSet<Integer> usedIDs = new HashSet<>();

        for (Double value : sortedSublist) {
            for (Integer id : infoMap.keySet()) {

                if (!usedIDs.contains(id) && infoMap.get(id).equals(value)) {
                    resultIDs.add(id);
                    usedIDs.add(id);
                    break; // Only get one vehicle per info value
                }
            }
        }

        return resultIDs;
    }

    /**
     * Returns the count of registered vehicles
     *
     * @return The size of the vehicleIDs HashSet
     */
    public static int getGeneralVehicleCount() {
        return vehicleIDs.size();
    }

    /**
     * Returns the count of a specified vehicle type
     *
     * @param targetType The vehicle type which we are getting the count of
     * @return The count of the specified type
     */
    public static int getVehicleCountByType(String targetType) {
        int vehicleCount = 0;

        for (String vehicleType : vehicleTypes.values()) {
            if (vehicleType.equals(targetType)) { vehicleCount += 1; }
        }

        return vehicleCount;
    }

    /**
     * Returns the average of a given ArrayList of Doubles
     *
     * @param numList An ArrayList of Doubles which we are finding the average of
     * @return The calculated average of the given ArrayList
     */
    public static double getAverage(ArrayList<Double> numList) {
        double sum = 0;
        int count = 0;

        for (double quantity : numList ) {
            sum += quantity;
            count++;
        }

        return sum / count;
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