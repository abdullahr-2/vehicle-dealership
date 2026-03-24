import java.util.ArrayList;

public class VehicleManager extends ArrayList<Vehicle> {

    // Since VehicleManager is a type of ArrayList, this just indicates the ArrayList of registered vehicles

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
}
