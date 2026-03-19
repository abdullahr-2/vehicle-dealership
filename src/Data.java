import java.util.*;
import java.util.ArrayList;

/**
 * CPSC 233 Project Data file.
 * <p>
 * This file includes a helper class of static functions and storage structures named Data.
 * Collects input from Menu.java, interprets it, then sends an output back to Menu.java
 * <p>
 * March 4, 2025
 * <p>
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 * <p>
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 * <p>
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

public class Data {
    // Initialize ID for vehicle's
    public static int newVehicleID = 0;

    // Hashset for storing vehicle ID's
    private static final HashSet<Integer> vehicleIDs = new HashSet<>();

    // Hashmap to store all vehicle details (K=newVehicleID, V={detail})
    private static final HashMap<Integer, String> vehicleTypes = new HashMap<>();
    private static final HashMap<Integer, String> vehicleNames = new HashMap<>();
    private static final HashMap<Integer, Double> vehiclePrices = new HashMap<>();
    private static final HashMap<Integer, Integer> vehicleHorsepowers = new HashMap<>();
    private static final HashMap<Integer, Integer> vehicleMileages = new HashMap<>();
    private static final HashMap<Integer, Integer> vehicleManufacturingYears = new HashMap<>();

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

        ArrayList<Integer> sortedSublist;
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

        ArrayList<Double> sortedSublist;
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
        if (!numList.isEmpty()) {
            double sum = 0;
            int count = 0;

            for (double quantity : numList ) {
                sum += quantity;
                count++;
            }

            return sum / count;
        }
        return 0;
    }
}

class Car extends Data {
    // Initialize car's bodystyle (hatchback, etc..)
    private static String bodyStyle = null;
    // Initialize car's number of doors
    private static int numberOfDoors = 0;
    // Initialize car's seating capacity
    private static int seatingCapacity = 0;
    // Initialize car's trunk capacity
    private static int trunkCapacity = 0;
    // Initialize car's transmission type (Automatic, Manual, Sequential)
    private static String transmissionType = null;

    /**
     * Get the car's body style
     *
     * @return The car's body style (Hatchback, etc...)
     */
    public static String getBodyStyle() {
        return bodyStyle;
    }

    /**
     * Set the car's body style
     *
     * @param bodyStyle The body style of the car you are editing
     */
    public static void setBodyStyle(String bodyStyle) {
        Car.bodyStyle = bodyStyle;
    }

    /**
     * Get the car's number of doors (How many doors are on this car?)
     *
     * @return The number of doors on the car
     */
    public static int getNumberOfDoors() {
        return numberOfDoors;
    }

    /**
     * Set the car's number of doors
     *
     * @param numberOfDoors The new number of doors of the car that you are editing
     */
    public static void setNumberOfDoors(int numberOfDoors) {
        Car.numberOfDoors = numberOfDoors;
    }

    /**
     * Get the car's seating capacity
     *
     * @return The car's seating capacity
     */
    public static int getSeatingCapacity() {
        return seatingCapacity;
    }

    /**
     * Set the car's seating capacity
     *
     * @param seatingCapacity The new seating capacity of the car you are editing
     */
    public static void setSeatingCapacity(int seatingCapacity) {
        Car.seatingCapacity = seatingCapacity;
    }

    /**
     * Get the car's trunk capacity
     *
     * @return The trunk capacity of the car
     */
    public static int getTrunkCapacity() {
        return trunkCapacity;
    }

    /**
     * Set the car's trunk capacity
     *
     * @param trunkCapacity The new trunk capacity of the car you are editing
     */
    public static void setTrunkCapacity(int trunkCapacity) {
        Car.trunkCapacity = trunkCapacity;
    }

    /**
     * Get the car's transmission type (Manual, Automatic, Sequential)
     *
     * @return The transmission type of the car
     */
    public static String getTransmissionType() {
        return transmissionType;
    }

    /**
     * Set the car's transmission type (Manual, Automatic, Sequential)
     *
     * @param transmissionType The new transmission type of the car you are editing
     */
    public static void setTransmissionType(String transmissionType) {
        Car.transmissionType = transmissionType;
    }
}