import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class ProjectTest {

    private static void createExampleVehicle() {
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
    }

    // Reset data before each unit test
    @BeforeEach
    void reset() {
        Data.resetData();
    }

    //----------Testing Data.java----------
    @Test
    void testMakeNewVehicleID() {
        // Since makeNewVehicleID is private in Data, add new Vehicle to test if function works
        createExampleVehicle();
        assertEquals(1, Data.newVehicleID, "makeNewVehicleID logic is false");
    }
    @Test
    void testAddVehicleID() {
        createExampleVehicle();
        assertEquals(1, new ArrayList<>(Data.getAllVehicleIDs()).getFirst(), "Can't properly add a vehicle ID to the vehicleID's hashset");
    }
    @Test
    void testAddVehicleType() {
        createExampleVehicle();
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        assertEquals("Car", Data.getVehicleTypeFromID(vehicleID), "Can't properly add a vehicle type to the vehicleTypes's hashmap");
    }
        @Test
    void testAddVehicleName() {
        createExampleVehicle();
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        assertEquals("Honda Accord", Data.getVehicleNameFromID(vehicleID), "Can't properly add a vehicle name to the vehicleName's hashmap");
    }
    @Test
    void testAddVehiclePrice() {
        createExampleVehicle();
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(11999.99, Data.getVehiclePriceFromID(vehicleID), "Can't properly add a vehicle price to the vehiclePrice's hashmap");
    }
    @Test
    void testAddVehicleHorsepower() {
        createExampleVehicle();
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(1200, Data.getVehicleHorsepowerFromID(vehicleID), "Can't properly add a vehicle horsepower to the vehicleHorsepower's hashmap");
    }
    @Test
    void testAddVehicleMileage() {
        createExampleVehicle();
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(42, Data.getVehicleMileageFromID(vehicleID), "Can't properly add a vehicle mileage to the vehicleMileages's hashmap");
    }
    @Test
    void testAddVehicleManufacturingYear() {
        createExampleVehicle();
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(2001, Data.getVehicleManufacturingYearFromID(vehicleID), "Can't properly add a vehicle manufacturing year to the vehicleManufacturingYear's hashmap");
    }

    @Test
    void testAddTwoVehiclesTypesSameName() {
        createExampleVehicle();
        Data.addVehicle("Plane", "Honda Accord", 42.67, 2000, 5000, 2041);
        assertEquals(2, Data.getIDsFromName("Honda Accord").size(), "There should be two vehicles registered even if they have the same name");
    }

    @Test
    void testAddTwoCarsSameName() {
        createExampleVehicle();
        Data.addVehicle("Car", "Honda Accord", 42.67, 2000, 5000, 2041);
        assertEquals(2, Data.getIDsFromName("Honda Accord").size(), "There should be two cars registered even if they have the same name");
    }

    @Test
    void testEditVehicleName() {
        createExampleVehicle();
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        Data.editVehicleName(vehicleID, "Honda Civic");
        assertEquals("Honda Civic", Data.getVehicleNameFromID(vehicleID), "Can't properly edit a vehicle name in the vehicleName's hashmap");
        assertTrue(Data.getIDsFromName("Honda Accord").isEmpty(), "There should be no vehicle registered under its old name");
    }

    @Test
    void testDeleteVehicle() {
        createExampleVehicle();
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        Data.deleteVehicle(vehicleID);
        assertTrue(Data.getNamesMap().isEmpty(), "Can't properly remove a vehicle");
    }

    @Test
    void testVehicleCountGeneral() {
        createExampleVehicle();
        int vehicleCount = Data.getVehicleCount("General");
        assertEquals(1, vehicleCount, "There should only be one vehicle counted");
        assertEquals(1, Data.getAllVehicleIDs().size(), "Vehicle ID's set should have one item");
    }

    @Test
    void testVehicleCountSpecific() {
        createExampleVehicle();
        int carCount = Data.getVehicleCount("Car");
        assertEquals(1, carCount, "There should only be one car counted");
        assertEquals(1, Data.getTypesMap().size(), "Types map should have one item");
    }

    @Test
    void testVehicleCountForEmpty() {
        // In this case, an example vehicle is not created
        int vehicleCount = Data.getVehicleCount("General");
        assertNotEquals(1, vehicleCount, "There should be no vehicles registered");
        assertTrue(Data.getAllVehicleIDs().isEmpty(), "The set of vehicle ID's should be empty");
    }
}
