import enums.VehicleType;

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

public abstract class Vehicle implements Comparable<Vehicle> {

    // Initialize ID for vehicle's
    private static int counter = 0;

    private final int vehicleID;
    private final VehicleType type;
    private String name;
    private double price;
    private int horsepower;
    private int mileage;
    private int manufacturingYear;

    public Vehicle(VehicleType type, String name, Double price, int horsepower, int mileage, int manufacturingYear) {
        this.vehicleID = ++counter; // Pre-increment the counter for vehicleID
        this.type = type;
        this.name = name;
        this.price = price;
        this.horsepower = horsepower;
        this.mileage = mileage;
        this.manufacturingYear = manufacturingYear;
    }

    // Getters
    public int getVehicleID() { return vehicleID; }
    public VehicleType getType() { return type; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getHorsepower() { return horsepower; }
    public int getMileage() { return mileage; }
    public int getManufacturingYear() { return manufacturingYear; }

    // Setters (edit methods)
    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setHorsepower(int horsepower) { this.horsepower = horsepower; }
    public void setMileage(int mileage) { this.mileage = mileage; }
    public void setManufacturingYear(int year) { this.manufacturingYear = year; }

    /**
     * Resets the vehicle ID counter back to its initial value.
     * <p>
     * This ensures that newly created vehicles will start agaim from ID 1.
     * Intended for testing or full system resets.
     */
    public static void resetCounter() {
        counter = 0;
    }

    /**
     * Compare the vehicleID of the current to a different vehicleID
     * <p>
     * Overrides the compareTo method of the Comparable class
     * @return the difference from this vehicle's ID and the other vehicle's ID
     */
    @Override
    public int compareTo(Vehicle other) {
        return this.vehicleID - other.vehicleID;
    }

    /**
     * Check if this vehicle is equal to a different object (Check if their vehicleIDs are equal)
     * <p>
     * Overrides the equals method of the Comparable class
     * @return true if the other object is a vehicle and its vehicleID is equal to the current's, false otherwise
     */
    public boolean equals(Object obj) {
        if (this == obj) { return true; }
        if (!(obj instanceof Vehicle v)) { return false; }
        return this.vehicleID == v.vehicleID;
    }

    /**
     * Returns the vehicle's hash code
     * <p>
     * Overrides the hashCode method of the Comparable class
     * @return the vehicleID converted into hash code
     */
    public int hashCode() {
        return Integer.hashCode(vehicleID);
    }

    public String[] getAllFields() {
        return new String[]{
                type.toString(),
                name,
                Double.toString(price),
                Integer.toString(horsepower),
                Integer.toString(mileage),
                Integer.toString(manufacturingYear)
        };
    }

    private static final String VEHICLE_FORMAT = "%-10s %-12s %-12s %-12s %-10s %-14s %-20s";
    public static final String VEHICLE_HEADER = String.format(VEHICLE_FORMAT, "ID", "TYPE", "NAME", "PRICE", "MILEAGE", "HORSEPOWER", "MANUFACTURING YEAR");

    public String toString(){
        return String.format(VEHICLE_FORMAT, vehicleID, type, name, price,  horsepower, mileage, manufacturingYear);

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
    */

    /**
     * Function to remove all the vehicle info associated with an inputted vehicle ID
     *
     * @param vehicleID The vehicleID of the vehicle whose info is being removed
    public static void deleteVehicle(int vehicleID) {
        vehicleIDs.remove(vehicleID);
        vehicleTypes.remove(vehicleID);
        vehicleNames.remove(vehicleID);
        vehiclePrices.remove(vehicleID);
        vehicleHorsepowers.remove(vehicleID);
        vehicleMileages.remove(vehicleID);
        vehicleManufacturingYears.remove(vehicleID);
    }
    */

    /**
     * Getter function to retrieve all vehicle info associated with an inputted vehicle ID
     *
     * @param vehicleID The vehicleID of the vehicle whose info is being retrieved
     * @return If vehicleID is valid: an Array of Strings containing all the vehicle info associated with the vehicleID parameter,
     *         otherwise returns null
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
    */

    /**
    /**
     * Given an array list of integers, this will return the top or bottom N from the list, where N is a positive int
     *
     * @param listSize The number of highest or lowest values to retrieve
     * @param getTop True if retrieving top values, false otherwise
     * @param infoValuesList The array list of integers the functions is returning the top or bottom values of
     * @return The sorted integer array list of top or bottom values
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
    */

    /**
     * Given a vehicleID(Integer), infoValue(Integer) Map. This function will return the sorted vehicleIDs of the top or bottom values of the sorted infoValues
     *
     * @param listSize The number of highest or lowest values the function is retrieving the ID of
     * @param getTop True if retrieving ID of top values, false if retrieving ID of bottom values
     * @param infoMap The vehicleID (key) and info (value) map the functions is returning the ID of top or bottom values for
     * @return The sorted vehicleIDs the top or bottom info values are mapped to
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
    */

    /**
     * Given an array list of integers, this will return the top or bottom N from the list, where N is a positive int
     *
     * @param listSize The number of highest or lowest values to retrieve
     * @param getTop True if retrieving top values, false otherwise
     * @param infoValuesList The array list of doubles the functions is returning the top or bottom values of
     * @return The sorted double array list of top or bottom values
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
    */

    /**
     * Given a vehicleID(Integer), infoValue(Double) Map. This function will return the sorted vehicleIDs of the top or bottom values of the sorted infoValues
     *
     * @param listSize The number of highest or lowest values the function is retrieving the ID of
     * @param getTop True if retrieving ID of top values, false if retrieving ID of bottom values
     * @param infoMap The vehicleID (key) and info (value) map the functions is returning the ID of top or bottom values for
     * @return The sorted vehicleIDs the top or bottom info values are mapped to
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
    */

    /**
     * Returns the count of registered vehicles
     *
     * @return The size of the vehicleIDs HashSet
    public static int getGeneralVehicleCount() {
        return vehicleIDs.size();
    }
    */

    /**
     * Returns the count of a specified vehicle type
     *
     * @param targetType The vehicle type which we are getting the count of
     * @return The count of the specified type
    public static int getVehicleCountByType(String targetType) {
        int vehicleCount = 0;

        for (String vehicleType : vehicleTypes.values()) {
            if (vehicleType.equals(targetType)) { vehicleCount += 1; }
        }

        return vehicleCount;
    }
    */

    /**
     * Returns the average of a given ArrayList of Doubles
     *
     * @param numList An ArrayList of Doubles which we are finding the average of
     * @return The calculated average of the given ArrayList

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
    */
}