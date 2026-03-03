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
        assertEquals(1, new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst(), "Can't properly add a vehicle ID to the vehicleID's hashset");
    }

    @Test
    void testAddVehicleType() {
        createExampleVehicle();
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();
        assertEquals("Car", Data.getVehicleTypeFromID(vehicleID), "Can't properly add a vehicle type to the vehicleTypes's hashmap");
    }

    @Test
    void testAddVehicleName() {
        createExampleVehicle();
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();
        assertEquals("Honda Accord", Data.getVehicleNameFromID(vehicleID), "Can't properly add a vehicle name to the vehicleName's hashmap");
    }

    @Test
    void testAddVehiclePrice() {
        createExampleVehicle();
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(11999.99, Data.getVehiclePriceFromID(vehicleID), "Can't properly add a vehicle price to the vehiclePrice's hashmap");
    }

    @Test
    void testAddVehicleHorsepower() {
        createExampleVehicle();
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(1200, Data.getVehicleHorsepowerFromID(vehicleID), "Can't properly add a vehicle horsepower to the vehicleHorsepower's hashmap");
    }

    @Test
    void testAddVehicleMileage() {
        createExampleVehicle();
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(42, Data.getVehicleMileageFromID(vehicleID), "Can't properly add a vehicle mileage to the vehicleMileages's hashmap");
    }

    @Test
    void testAddVehicleManufacturingYear() {
        createExampleVehicle();
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();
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
    void testEditVehicleSingleInfo() {
        createExampleVehicle();
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();

        Data.editVehicleName(vehicleID, "Honda Civic");

        assertEquals("Honda Civic", Data.getVehicleNameFromID(vehicleID), "Can't properly edit a vehicle name in the vehicleName's hashmap");
        assertTrue(Data.getIDsFromName("Honda Accord").isEmpty(), "There should be no vehicle registered under its old name");
    }

    @Test
    void testEditVehicleMultipleInfo() {
        createExampleVehicle();
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();

        Data.editVehicleName(vehicleID, "Honda Odyssey");
        Data.editVehicleManufacturingYear(vehicleID, 1994);

        assertEquals("Honda Odyssey", Data.getVehicleNameFromID(vehicleID), "Can't properly edit a vehicle name in the vehicleName's hashmap");
        assertTrue(Data.getIDsFromName("Honda Accord").isEmpty(), "There should be no vehicle registered under its old name");

        assertEquals(1994, Data.getVehicleManufacturingYearFromID(vehicleID), "Can't properly edit a vehicle name in the vehicleManufacturingYear's hashmap");
    }

    @Test
    void testDeleteVehicle() {
        createExampleVehicle();
        int vehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        Data.deleteVehicle(vehicleID);
        assertTrue(Data.getNamesMap().isEmpty(), "Can't properly remove a vehicle");
    }

    @Test
    void testGetVehicleInfo() {
        createExampleVehicle();
        Data.addVehicle("Plane", "Belta Air T276", 72906.5863, 5000, 50000, 2192);
        ArrayList<Integer> vehicleIDs = new ArrayList<Integer>(Data.getAllVehicleIDs());

        int hondaVehicleID = vehicleIDs.getFirst();
        int beltaVehicleID = vehicleIDs.get(1);

        String[] expectedHondaInfo = { "Honda Accord", "Car", "11999.99", "42", "1200", "2001" };
        String[] expectedBeltaInfo = { "Belta Air T276", "Plane", "72906.59", "50000", "5000", "2192" };

        assertArrayEquals(Data.getVehiclesInfo(hondaVehicleID), expectedHondaInfo, "Retrieved Honda Accord info not same as expected");
        assertArrayEquals(Data.getVehiclesInfo(beltaVehicleID), expectedBeltaInfo, "Retrieve Belta Air T267 info not same as expected");
    }

    @Test
    void testGetVehicleInfoOnInvalidID() {
        assertNull(Data.getVehiclesInfo(5), "Should not retrieve info for non-existent vehicle ID");
        assertNull(Data.getVehiclesInfo(-1), "Should not retrieve info for negative vehicle ID");
        assertNull(Data.getVehiclesInfo(0), "Should not retrieve info for zero vehicle ID");
    }

    @Test
    void testVehicleCountGeneral() {
        createExampleVehicle();
        int vehicleCount = Data.getGeneralVehicleCount();
        assertEquals(1, vehicleCount, "There should only be one general vehicle counted");
        assertEquals(1, Data.getAllVehicleIDs().size(), "Vehicle ID's set should have one item");
    }

    @Test
    void testGeneralVehicleCountForEmpty() {
        // In this case, an example vehicle is not created
        int vehicleCount = Data.getGeneralVehicleCount();
        assertNotEquals(1, vehicleCount, "There should be no vehicles counted");
        assertTrue(Data.getAllVehicleIDs().isEmpty(), "The set of vehicle ID's should be empty");
    }

    @Test
    void testVehicleCountByType() {
        createExampleVehicle();
        int carCount = Data.getVehicleCountByType("Car");
        assertEquals(1, carCount, "There should only be one car counted");
        assertEquals(1, Data.getTypesMap().size(), "Types map should have one item");
    }

    @Test
    void testVehicleCountByTypeForEmpty() {
        int carCount = Data.getVehicleCountByType("Car");
        assertNotEquals(1, carCount, "There should be no cars counted");
        assertTrue(Data.getTypesMap().isEmpty(), "Types map should be empty");
    }

    @Test
    void testGetAverageForOne() {
        // Price: 11999.99, Horsepower: 1200, Mileage: 42, Year: 2001
        createExampleVehicle();

        double calculatedAveragePrice = Data.getAverage(new ArrayList<>(Data.getPricesMap().values()));
        double expectedAveragePrice = 11999.99;
        assertEquals(expectedAveragePrice, calculatedAveragePrice, "Calculated average price not equal to expected");

        ArrayList<Double> mileagesList = new ArrayList<>();
        for (int num : new ArrayList<>(Data.getMileagesMap().values())) {
            mileagesList.add((double) num);
        }
        double calculatedAverageMileage = Data.getAverage(mileagesList);
        double expectedAverageMileage = 42;
        assertEquals(expectedAverageMileage, calculatedAverageMileage, "Calculated average mileage not equal to expected");

    }
}
