import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class ProjectTest {

    // Testing Data.java
    @Test
    void testMakeNewVehicleID() {
        // Since makeNewVehicleID is private in Data, add new Vehicle to test if function works
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
        assertEquals(1, Data.newVehicleID, "makeNewVehicleID logic is false");
    }
    @Test
    void testAddVehicleID() {
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
        assertEquals(1, new ArrayList<>(Data.getAllVehicleIDs()).getFirst(), "Cant properly add a vehicle ID to the vehicleID's hashset");
    }
    @Test
    void testAddVehicleType() {
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        assertEquals("Car", Data.getTypesMap().get(vehicleID), "Cant properly add a vehicle type to the vehicleTypes's hashmap");
    }
        @Test
    void testAddVehicleName() {
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        assertEquals("Honda Accord", Data.getNamesMap().get(vehicleID), "Cant properly add a vehicle name to the vehicleName's hashmap");
    }
    @Test
    void testAddVehiclePrice() {
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(11999.99, Data.getPricesMap().get(vehicleID), "Cant properly add a vehicle price to the vehiclePrice's hashmap");
    }
    @Test
    void testAddVehicleHorsepower() {
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(1200, Data.getHorsepowersMap().get(vehicleID), "Cant properly add a vehicle horsepower to the vehicleHorsepower's hashmap");
    }
    @Test
    void testAddVehicleMileage() {
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(42, Data.getMileagesMap().get(vehicleID), "Cant properly add a vehicle mileage to the vehicleMileages's hashmap");
    }
    @Test
    void testAddVehicleManufacturingYear() {
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(2001, Data.getManufacturingYearsMap().get(vehicleID), "Cant properly add a vehicle manufacturing year to the vehicleManufacturingYear's hashmap");
    }
    @Test
    void testEditVehicleName() {
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        Data.editVehicleName(vehicleID, "Honda Civic");
        assertEquals("Honda Civic", Data.getNamesMap().get(vehicleID), "Cant properly edit a vehicle name in the vehicleName's hashmap");
    }
    @Test
    void testDeleteVehicle() {
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        Data.deleteVehicle(vehicleID);
        assertTrue(Data.getNamesMap().isEmpty(), "Cant properly remove a vehicle");
    }

}
