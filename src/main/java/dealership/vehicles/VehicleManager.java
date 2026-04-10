/*
 * March 25, 2025
 *
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 *
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 *
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

package main.java.dealership.vehicles;

import ca.ucalgary.cpsc233w26project.enums.*;
import ca.ucalgary.cpsc233w26project.vehicles.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/**
 * CPSC 233 Project Data file.
 * <p>
 * Manages a collection of Vehicle objects.
 * <p>
 * Provides methods to add, delete, edit, and retrieve vehicles,
 * as well as compute statistics like averages or top/bottom values.
 */
public class VehicleManager {

    // Use an instance of VehicleManager so that data is the same across all classes
    private static final VehicleManager INSTANCE = new VehicleManager();
    private final ArrayList<Vehicle> registeredVehicles = new ArrayList<>();

    // Private constructor
    private VehicleManager() {}

    // BASIC METHODS

    /**
     * Returns the Singleton of VehicleManager
     * @return VehicleManager singleton
     */
    public static VehicleManager getInstance() {
        return INSTANCE;
    }

    /**
     * Add a new vehicle to the registered vehicles list
     * @param vehicle The vehicle to add
     */
    public void addVehicle(Vehicle vehicle) {
        registeredVehicles.add(vehicle);
    }

    /**
     * Deletes a vehicle from the list
     * @param vehicleID vehicleID of the vehicle whose info is being removed
     * @return true if vehicle was successfully deleted, false otherwise
     */
    public boolean deleteVehicle(int vehicleID) {
        for (Vehicle vehicle : registeredVehicles) {
            if (vehicle.getVehicleID() == vehicleID) {
                registeredVehicles.remove(vehicle);
                return true;
            }
        }

        return false;
    }

    /**
     * Deletes a vehicle from the list
     * @param vehicleID vehicleID of the vehicle we are returning
     * @return the vehicle if it is in the ArrayList, null otherwise
     */
    public Vehicle getVehicle(int vehicleID) {
        for (Vehicle vehicle : registeredVehicles) {
            if (vehicle.getVehicleID() == vehicleID) { return vehicle; }
        }
        return null;
    }

    /**
     * Getter for the list of all registered vehicles
     * @return the ArrayList of registered vehicles
     */
    public ArrayList<Vehicle> getVehiclesList() {
        return registeredVehicles;
    }

    /**
     * Returns the count of vehicles registered
     *
     * @return The size of the Vehicle ArrayList
     */
    public int getVehicleCount() {
        return registeredVehicles.size();
    }

    /**
     * Returns the count of a specified vehicle type
     *
     * @param targetType The vehicle type which we are getting the count of
     * @return The count of the specified type
     */
    public int getVehicleCountByType(VehicleType targetType) {
        int count = 0;
        for (Vehicle vehicle : registeredVehicles   ) {
            if (vehicle.getType() == targetType) { count++; }
        }

        return count;
    }

    /**
     * Clears all stored vehicle and data related to them.
     * Resets the whole system.
     */
    public void resetData() {
        registeredVehicles.clear();
        Vehicle.resetCounter();
    }

    // EDIT METHODS

    /**
     * Edits an existing vehicle's name.
     *
     * @param vehicle The vehicle to edit
     * @param newName The new name being assigned
     */
    public void editVehicleName(Vehicle vehicle, String newName) {
        vehicle.setName(newName);
    }

    /**
     * Edits an existing vehicle's price.
     *
     * @param vehicle The vehicle to edit
     * @param newPrice The new price being assigned
     */
    public void editVehiclePrice(Vehicle vehicle, double newPrice) {
        vehicle.setPrice(newPrice);
    }

    /**
     * Edits an existing vehicle's horsepower.
     *
     * @param vehicle The vehicle to edit
     * @param newHorsepower The new horsepower being assigned
     */
    public void editVehicleHorsepower(Vehicle vehicle, int newHorsepower) {
        vehicle.setHorsepower(newHorsepower);
    }

    /**
     * Edits an existing vehicle's mileage.
     *
     * @param vehicle The vehicle to edit
     * @param newMileage The new mileage being assigned
     */
    public void editVehicleMileage(Vehicle vehicle, int newMileage) {
        vehicle.setMileage(newMileage);
    }

    /**
     * Edits an existing vehicle's manufacturing year.
     *
     * @param vehicle The vehicle to edit
     * @param newManufacturingYear The new manufacturing year being assigned
     */
    public void editVehicleManufacturingYear(Vehicle vehicle, int newManufacturingYear) {
        vehicle.setManufacturingYear(newManufacturingYear);
    }

    // TOP / BOTTOM METHODS

    /**
     * This function will return the sorted vehicleIDs of the top or bottom N values of the prices of all registered vehicles.
     * Where N is the number of IDs being retrieved.
     *
     * @param listSize The number of highest or lowest values the function is retrieving the ID of
     * @param getTop true if retrieving ID of top values, false if retrieving ID of bottom values
     * @return The sorted vehicleIDs of the top or bottom N prices
     */
    public ArrayList<Integer> getIDTopOrBottomPrice(int listSize, boolean getTop) {
        ArrayList<Double> pricesList = new ArrayList<>();
        for (Vehicle vehicle: registeredVehicles) {
            pricesList.add(vehicle.getPrice());
        }

        // Sort on whether top or bottom is requested
        if (getTop) { pricesList.sort(Collections.reverseOrder()); } // Sorts into descending order (highest values first)
        else { Collections.sort(pricesList); } // Sorts into ascending order (lowest values first)

        ArrayList<Double> sortedSublist = new ArrayList<>();
        int returnSize = Math.min(listSize, pricesList.size()); // In case the number of values in the copied list is less than the listSize parameter

        for (int i = 0; i < returnSize; i++ ) {
            sortedSublist.add(pricesList.get(i));
        }

        ArrayList<Integer> resultIDs = new ArrayList<>();
        HashSet<Integer> usedIDs = new HashSet<>();

        // Look through prices and find the vehicleIDs linked to them
        for (Double price : sortedSublist) {
            for (Vehicle vehicle: registeredVehicles) {
                int id = vehicle.getVehicleID();
                if (!usedIDs.contains(id) && vehicle.getPrice() == price) {
                    resultIDs.add(id);
                    usedIDs.add(id);
                    break; // Only get one vehicle per info value
                }
            }
        }

        return resultIDs;
    }

    /**
     * This function will return the sorted vehicleIDs of the top or bottom N values of the horsepowers of all registered vehicles.
     * Where N is the number of IDs being retrieved.
     *
     * @param listSize The number of highest or lowest values the function is retrieving the ID of
     * @param getTop true if retrieving ID of top values, false if retrieving ID of bottom values
     * @return The sorted vehicleIDs of the top or bottom N horsepowers
     */
    public ArrayList<Integer> getIDTopOrBottomHorsepower(int listSize, boolean getTop) {
        ArrayList<Integer> horsepowersList = new ArrayList<>();
        for (Vehicle vehicle: registeredVehicles) {
            horsepowersList.add(vehicle.getHorsepower());
        }

        // Sort on whether top or bottom is requested
        if (getTop) { horsepowersList.sort(Collections.reverseOrder()); } // Sorts into descending order (highest values first)
        else { Collections.sort(horsepowersList); } // Sorts into ascending order (lowest values first)

        ArrayList<Integer> sortedSublist = new ArrayList<>();
        int returnSize = Math.min(listSize, horsepowersList.size()); // In case the number of values in the copied list is less than the listSize parameter

        for (int i = 0; i < returnSize; i++ ) {
            sortedSublist.add(horsepowersList.get(i));
        }

        ArrayList<Integer> resultIDs = new ArrayList<>();
        HashSet<Integer> usedIDs = new HashSet<>();

        // Look through horsepowers and find the vehicleIDs linked to them
        for (Integer horsepower : sortedSublist) {
            for (Vehicle vehicle: registeredVehicles) {
                int id = vehicle.getVehicleID();
                if (!usedIDs.contains(id) && vehicle.getHorsepower() == horsepower) {
                    resultIDs.add(id);
                    usedIDs.add(id);
                    break; // Only get one vehicle per info value
                }
            }
        }

        return resultIDs;
    }

    /**
     * This function will return the sorted vehicleIDs of the top or bottom N values of the mileages of all registered vehicles.
     * Where N is the number of IDs being retrieved.
     *
     * @param listSize The number of highest or lowest values the function is retrieving the ID of
     * @param getTop true if retrieving ID of top values, false if retrieving ID of bottom values
     * @return The sorted vehicleIDs of the top or bottom N mileages
     */
    public ArrayList<Integer> getIDTopOrBottomMileage(int listSize, boolean getTop) {
        ArrayList<Integer> mileagesList = new ArrayList<>();
        for (Vehicle vehicle: registeredVehicles) {
            mileagesList.add(vehicle.getMileage());
        }

        // Sort on whether top or bottom is requested
        if (getTop) { mileagesList.sort(Collections.reverseOrder()); } // Sorts into descending order (highest values first)
        else { Collections.sort(mileagesList); } // Sorts into ascending order (lowest values first)

        ArrayList<Integer> sortedSublist = new ArrayList<>();
        int returnSize = Math.min(listSize, mileagesList.size()); // In case the number of values in the copied list is less than the listSize parameter

        for (int i = 0; i < returnSize; i++ ) {
            sortedSublist.add(mileagesList.get(i));
        }

        ArrayList<Integer> resultIDs = new ArrayList<>();
        HashSet<Integer> usedIDs = new HashSet<>();

        // Look through horsepowers and find the vehicleIDs linked to them
        for (Integer mileage : sortedSublist) {
            for (Vehicle vehicle: registeredVehicles) {
                int id = vehicle.getVehicleID();
                if (!usedIDs.contains(id) && vehicle.getMileage() == mileage) {
                    resultIDs.add(id);
                    usedIDs.add(id);
                    break; // Only get one vehicle per info value
                }
            }
        }

        return resultIDs;
    }

    /**
     * This function will return the sorted vehicleIDs of the top or bottom N values of the manufacturingYears of all registered vehicles.
     * Where N is the number of IDs being retrieved.
     *
     * @param listSize The number of highest or lowest values the function is retrieving the ID of
     * @param getTop true if retrieving ID of top values, false if retrieving ID of bottom values
     * @return The sorted vehicleIDs of the top or bottom N manufacturing years
     */
    public ArrayList<Integer> getIDTopOrBottomManufacturingYear(int listSize, boolean getTop) {
        ArrayList<Integer> yearsList = new ArrayList<>();
        for (Vehicle vehicle: registeredVehicles) {
            yearsList.add(vehicle.getManufacturingYear());
        }

        // Sort on whether top or bottom is requested
        if (getTop) { yearsList.sort(Collections.reverseOrder()); } // Sorts into descending order (highest values first)
        else { Collections.sort(yearsList); } // Sorts into ascending order (lowest values first)

        ArrayList<Integer> sortedSublist = new ArrayList<>();
        int returnSize = Math.min(listSize, yearsList.size()); // In case the number of values in the copied list is less than the listSize parameter

        for (int i = 0; i < returnSize; i++ ) {
            sortedSublist.add(yearsList.get(i));
        }

        ArrayList<Integer> resultIDs = new ArrayList<>();
        HashSet<Integer> usedIDs = new HashSet<>();

        // Look through horsepowers and find the vehicleIDs linked to them
        for (Integer year : sortedSublist) {
            for (Vehicle vehicle: registeredVehicles) {
                int id = vehicle.getVehicleID();
                if (!usedIDs.contains(id) && vehicle.getManufacturingYear() == year) {
                    resultIDs.add(id);
                    usedIDs.add(id);
                    break; // Only get one vehicle per info value
                }
            }
        }

        return resultIDs;
    }

    // AVERAGE METHODS

    /**
     * Returns the average price of all registered vehicles
     * @return the calculated average price
     */
    public double getAveragePrice() {
        if (registeredVehicles.isEmpty()) { return 0; }

        double sum = 0;
        for (Vehicle vehicle : registeredVehicles) {
            sum += vehicle.getPrice();
        }

        return sum / registeredVehicles.size();
    }

    /**
     * Returns the average mileage of all registered vehicles
     * @return the calculated average mileage
     */
    public double getAverageMileage() {
        if (registeredVehicles.isEmpty()) { return 0; }

        double sum = 0;
        for (Vehicle vehicle : registeredVehicles) {
            sum += vehicle.getMileage();
        }

        return sum / registeredVehicles.size();
    }
}
