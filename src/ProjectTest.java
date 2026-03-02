import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Array;
import java.util.*;

class ProjectTest {
    @Test
    void testTrue() {
        assertTrue(true, "Should be true");
    }

    @Test
    void testFalse() {
        assertFalse(false, "Should be false");
    }

    // Testing Data.java
    @Test
    void testAddVehicle() {
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
        int vehicleID = new ArrayList<>(Data.vehicleIDs).getFirst();

        assertEquals(1, new ArrayList<>(Data.vehicleIDs).getFirst(), "Cant properly add a vehicle ID to the vehicleID's hashset");
        assertEquals("Car", Data.vehicleTypes.get(vehicleID), "Cant properly add a vehicle type to the vehicleTypes hashmap");
        assertEquals("Honda Accord", Data.vehicleNames.get(vehicleID), "Cant properly add a vehicle name to the vehicleNames hashmap");
        assertEquals(11999.99, Data.vehiclePrices.get(vehicleID), "Cant properly add a vehicle price to the vehiclePrices hashmap");
        assertEquals(1200, Data.vehicleHorsepowers.get(vehicleID), "Cant properly add a vehicle horsepower to the vehicleHorsepowers hashmap");
        assertEquals(42, Data.vehicleMileages.get(vehicleID), "Cant properly add a vehicle mileage to the vehicleMileages hashmap");
        assertEquals(2001, Data.vehicleManufacturingYears.get(vehicleID), "Cant properly add a vehicle manufacturing year to the vehicleManufacturingYears hashmap");
    }
    @Test
    void testEditVehicle() {
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
        int vehicleID = new ArrayList<>(Data.vehicleIDs).getFirst();

        Data.editVehicleName(vehicleID, "Honda Civic");
        Data.editVehiclePrice(vehicleID, 12999.99);
        Data.editVehicleHorsepower(vehicleID, 1300);
        Data.editVehicleMileage(vehicleID, 50);
        Data.editVehicleManufacturingYear(vehicleID, 2003);

        assertEquals("Honda Civic", Data.vehicleNames.get(vehicleID), "Cant properly edit a vehicle name in the vehicleName's hashmap");
        assertEquals(12999.99, Data.vehiclePrices.get(vehicleID), "Cant properly edit a vehicle price in the vehiclePrices hashmap");
        assertEquals(1300, Data.vehicleHorsepowers.get(vehicleID), "Cant properly edit a vehicle horsepower in the vehicleHorsepowers hashmap");
        assertEquals(50, Data.vehicleMileages.get(vehicleID), "Cant properly edit a vehicle mileage in the vehicleMileages hashmap");
        assertEquals(2003, Data.vehicleManufacturingYears.get(vehicleID), "Cant properly edit a vehicle manufacturing year in the vehicleManufacturingYears hashmap");
    }
    @Test
    void testDeleteVehicle() {
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
        int vehicleID = new ArrayList<>(Data.vehicleIDs).getFirst();

        Data.deleteVehicle(vehicleID);

        assertTrue(Data.vehicleIDs.isEmpty(), "Cant properly remove a vehicle from vehicleIDs");
        assertTrue(Data.vehicleTypes.isEmpty(), "Cant properly remove a vehicle from vehicleTypes");
        assertTrue(Data.vehicleNames.isEmpty(), "Cant properly remove a vehicle from vehicleNames");
        assertTrue(Data.vehiclePrices.isEmpty(), "Cant properly remove a vehicle from vehiclePrices");
        assertTrue(Data.vehicleHorsepowers.isEmpty(), "Cant properly remove a vehicle from vehicleHorsepowers");
        assertTrue(Data.vehicleMileages.isEmpty(), "Cant properly remove a vehicle from vehicleMileages");
        assertTrue(Data.vehicleManufacturingYears.isEmpty(), "Cant properly remove a vehicle from vehicleManufacturingYears");
    }

}
