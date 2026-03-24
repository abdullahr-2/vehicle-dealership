import enums.VehicleType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class VehicleManager extends ArrayList<Vehicle> {

    // Since VehicleManager is a type of ArrayList, this just indicates the ArrayList of registered vehicles

    // BASIC METHODS
    public void addVehicle(Vehicle vehicle) {
        this.add(vehicle);
    }

    /**
     * Deletes a vehicle from the list
     * @param vehicleID vehicleID of the vehicle whose info is being removed
     * @return true if vehicle was successfully deleted, false otherwise
     */
    public boolean deleteVehicle(int vehicleID) {
        for (Vehicle vehicle : this) {
            if (vehicle.getVehicleID() == vehicleID) {
                this.remove(vehicle);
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
        for (Vehicle vehicle : this) {
            if (vehicle.getVehicleID() == vehicleID) { return vehicle; }
        }
        return null;
    }

    /**
     * Returns the count of vehicles registered
     *
     * @return The size of the Vehicle ArrayList
     */
    public int getVehicleCount() {
        return this.size();
    }

    /**
     * Returns the count of a specified vehicle type
     *
     * @param targetType The vehicle type which we are getting the count of
     * @return The count of the specified type
     */
    public int getVehicleCountByType(VehicleType targetType) {
        int count = 0;
        for (Vehicle vehicle : this) {
            if (vehicle.getType() == targetType) { count++; }
        }

        return count;
    }

    // EDIT METHODS

    public void editVehicleName(Vehicle vehicle, String newName) {
        vehicle.setName(newName);
    }

    public void editVehiclePrice(Vehicle vehicle, double newPrice) {
        vehicle.setPrice(newPrice);
    }

    public void editVehicleHorsepower(Vehicle vehicle, int newHorsepower) {
        vehicle.setHorsepower(newHorsepower);
    }

    public void editVehicleMileage(Vehicle vehicle, int newMileage) {
        vehicle.setMileage(newMileage);
    }

    public void editVehicleManufacturingYear(Vehicle vehicle, int newManufacturingYear) {
        vehicle.setManufacturingYear(newManufacturingYear);
    }

    // TOP / BOTTOM METHODS

    public ArrayList<Integer> getIDTopOrBottomPrice(int topNSize, boolean getTop) {
        ArrayList<Double> pricesList = new ArrayList<>();
        for (Vehicle vehicle: this) {
            pricesList.add(vehicle.getPrice());
        }

        // Sort on whether top or bottom is requested
        if (getTop) { pricesList.sort(Collections.reverseOrder()); } // Sorts into descending order (highest values first)
        else { Collections.sort(pricesList); } // Sorts into ascending order (lowest values first)

        ArrayList<Double> sortedSublist = new ArrayList<>();
        int returnSize = Math.min(topNSize, pricesList.size()); // In case the number of values in the copied list is less than the listSize parameter

        for (int i = 0; i < returnSize; i++ ) {
            sortedSublist.add(pricesList.get(i));
        }

        ArrayList<Integer> resultIDs = new ArrayList<>();
        HashSet<Integer> usedIDs = new HashSet<>();

        // Look through prices and find the vehicleIDs linked to them
        for (Double price : sortedSublist) {
            for (Vehicle vehicle: this) {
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

    public ArrayList<Integer> getIDTopOrBottomHorsepower(int topNSize, boolean getTop) {
        ArrayList<Integer> horsepowersList = new ArrayList<>();
        for (Vehicle vehicle: this) {
            horsepowersList.add(vehicle.getHorsepower());
        }

        // Sort on whether top or bottom is requested
        if (getTop) { horsepowersList.sort(Collections.reverseOrder()); } // Sorts into descending order (highest values first)
        else { Collections.sort(horsepowersList); } // Sorts into ascending order (lowest values first)

        ArrayList<Integer> sortedSublist = new ArrayList<>();
        int returnSize = Math.min(topNSize, horsepowersList.size()); // In case the number of values in the copied list is less than the listSize parameter

        for (int i = 0; i < returnSize; i++ ) {
            sortedSublist.add(horsepowersList.get(i));
        }

        ArrayList<Integer> resultIDs = new ArrayList<>();
        HashSet<Integer> usedIDs = new HashSet<>();

        // Look through horsepowers and find the vehicleIDs linked to them
        for (Integer horsepower : sortedSublist) {
            for (Vehicle vehicle: this) {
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

    // AVERAGE METHODS

    /**
     * Returns the average price of all registered vehicles
     * @return the calculated average price
     */
    public double getAveragePrice() {
        if (this.isEmpty()) { return 0; }

        double sum = 0;
        for (Vehicle vehicle : this) {
            sum += vehicle.getPrice();
        }

        return sum / this.size();
    }

    /**
     * Returns the average mileage of all registered vehicles
     * @return the calculated average mileage
     */
    public double getAverageMileage() {
        if (this.isEmpty()) { return 0; }

        double sum = 0;
        for (Vehicle vehicle : this) {
            sum += vehicle.getMileage();
        }

        return sum / this.size();
    }
}
