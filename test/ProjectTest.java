import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

/**
 * March 4, 2025
 *
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 *
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 *
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

class ProjectTest {

    private static void createExampleVehicle() {
        Data.addVehicle("Car", "Honda Accord", 11999.99, 1200, 42, 2001);
    }

    private static void createSecondExampleVehicle() {
        Data.addVehicle("Motorcycle", "Honda", 1999.99, 1500, 100, 2005);
    }

    private static void createThirdExampleVehicle() {
        Data.addVehicle("Plane", "Cessna", 199999.99, 30000, 1000, 2010);
    }
    private static void createFourthExampleVehicle() {
        Data.addVehicle("Car", "Jeep", 999.99, 5000, 2000, 1999);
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

        int expectedNum = 1;
        assertEquals(expectedNum, Data.newVehicleID, "makeNewVehicleID logic is false");
    }

    @Test
    void testAddVehicleID() {
        createExampleVehicle();

        int expectedID = 1;
        assertEquals(expectedID, new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst(), "Can't properly add a vehicle ID to the vehicleID's hashset");
    }

    @Test
    void testAddVehicleType() {
        createExampleVehicle();

        String expectedType = "Car";
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(expectedType, Data.getVehicleTypeFromID(vehicleID), "Can't properly add a vehicle type to the vehicleTypes's hashmap");
    }

    @Test
    void testAddVehicleName() {
        createExampleVehicle();

        String expectedName = "Honda Accord";
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(expectedName, Data.getVehicleNameFromID(vehicleID), "Can't properly add a vehicle name to the vehicleName's hashmap");
    }

    @Test
    void testAddVehiclePrice() {
        createExampleVehicle();

        double expectedPrice = 11999.99;
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(expectedPrice, Data.getVehiclePriceFromID(vehicleID), "Can't properly add a vehicle price to the vehiclePrice's hashmap");
    }

    @Test
    void testAddVehicleHorsepower() {
        createExampleVehicle();

        int expectedHorsepower = 1200;
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(expectedHorsepower, Data.getVehicleHorsepowerFromID(vehicleID), "Can't properly add a vehicle horsepower to the vehicleHorsepower's hashmap");
    }

    @Test
    void testAddVehicleMileage() {
        createExampleVehicle();

        int expectedMileage = 42;
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(expectedMileage, Data.getVehicleMileageFromID(vehicleID), "Can't properly add a vehicle mileage to the vehicleMileages's hashmap");
    }

    @Test
    void testAddVehicleManufacturingYear() {
        createExampleVehicle();

        int expectedManufacturingYear = 2001;
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();
        assertEquals(expectedManufacturingYear, Data.getVehicleManufacturingYearFromID(vehicleID), "Can't properly add a vehicle manufacturing year to the vehicleManufacturingYear's hashmap");
    }

    @Test
    void testGetIDsFromNameSingleVehicle() {
        createExampleVehicle();
        Data.addVehicle("Plane", "Yamaha", 42.67, 2000, 5000, 2041);

        int expectedID = 1;
        assertEquals(expectedID, Data.getIDsFromName("Honda Accord").getFirst(), "There should be two vehicles registered even if they have the same name");
    }

    @Test
    void testGetIDsFromMultipleSameNamed() {
        createExampleVehicle();
        Data.addVehicle("Car", "Honda Accord", 42.67, 2000, 5000, 2041);

        ArrayList<Integer> expectedIDs = new ArrayList<>(2);
        expectedIDs.add(1); expectedIDs.add(2);

        assertEquals(expectedIDs, Data.getIDsFromName("Honda Accord"), "There should be two cars registered even if they have the same name");
    }

    @Test
    void testEditVehicleSingleInfo() {
        createExampleVehicle();
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();

        Data.editVehicleName(vehicleID, "Honda Civic");

        String expectedName = "Honda Civic";
        assertEquals(expectedName, Data.getVehicleNameFromID(vehicleID), "Can't properly edit a vehicle name in the vehicleName's hashmap");
        assertTrue(Data.getIDsFromName("Honda Accord").isEmpty(), "There should be no vehicle registered under its old name");
    }

    @Test
    void testEditVehicleMultipleInfo() {
        createExampleVehicle();
        int vehicleID = new ArrayList<Integer>(Data.getAllVehicleIDs()).getFirst();

        Data.editVehicleName(vehicleID, "Honda Odyssey");
        Data.editVehicleManufacturingYear(vehicleID, 1994);

        String expectedName = "Honda Odyssey";
        assertEquals(expectedName, Data.getVehicleNameFromID(vehicleID), "Can't properly edit a vehicle name in the vehicleName's hashmap");
        assertTrue(Data.getIDsFromName("Honda Accord").isEmpty(), "There should be no vehicle registered under its old name");

        int expectedManufacturingYear = 1994;
        assertEquals(expectedManufacturingYear, Data.getVehicleManufacturingYearFromID(vehicleID), "Can't properly edit a vehicle name in the vehicleManufacturingYear's hashmap");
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

        String[] expectedHondaInfo = { "Car", "Honda Accord", "11999.99", "42", "1200", "2001" };
        String[] expectedBeltaInfo = { "Plane", "Belta Air T276", "72906.59", "50000", "5000", "2192" };

        assertArrayEquals(expectedHondaInfo, Data.getVehiclesInfo(hondaVehicleID), "Retrieved Honda Accord info not same as expected");
        assertArrayEquals(expectedBeltaInfo, Data.getVehiclesInfo(beltaVehicleID), "Retrieve Belta Air T267 info not same as expected");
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

        int expectedCount = 1;
        int vehicleCount = Data.getGeneralVehicleCount();

        assertEquals(expectedCount, vehicleCount, "There should only be one general vehicle counted");
        assertEquals(expectedCount, Data.getAllVehicleIDs().size(), "Vehicle ID's set should have one item");
    }

    @Test
    void testGeneralVehicleCountForEmpty() {
        // In this case, an example vehicle is not created
        int expectedCount = 0;
        int vehicleCount = Data.getGeneralVehicleCount();

        assertEquals(expectedCount, vehicleCount, "There should be no vehicles counted");
        assertTrue(Data.getAllVehicleIDs().isEmpty(), "The set of vehicle ID's should be empty");
    }

    @Test
    void testVehicleCountByType() {
        createExampleVehicle();

        int expectedCount = 1;
        int carCount = Data.getVehicleCountByType("Car");

        assertEquals(expectedCount, carCount, "There should only be one car counted");
        assertEquals(expectedCount, Data.getTypesMap().size(), "Types map should have one item");
    }

    @Test
    void testVehicleCountByTypeForEmpty() {
        int expectedCount = 0;
        int carCount = Data.getVehicleCountByType("Car");

        assertEquals(expectedCount, carCount, "There should be no cars counted");
        assertTrue(Data.getTypesMap().isEmpty(), "Types map should be empty");
    }

    @Test
    void testGetAverageWithOneVehicle() {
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

    @Test
    void testGetAverageWithMultipleVehicles() {
        // Price: 11999.99, Horsepower: 1200, Mileage: 42, Year: 2001
        createExampleVehicle();
        Data.addVehicle("Motorcycle", "Dullahan", 1.99, 500, 2000, 1266);

        double calculatedAveragePrice = Data.getAverage(new ArrayList<>(Data.getPricesMap().values()));
        double expectedAveragePrice = (11999.99 + 1.99) / 2;

        assertEquals(expectedAveragePrice, calculatedAveragePrice, "Calculated average price not equal to expected");

        ArrayList<Double> mileagesList = new ArrayList<>();
        for (int num : new ArrayList<>(Data.getMileagesMap().values())) {
            mileagesList.add((double) num);
        }
        double calculatedAverageMileage = Data.getAverage(mileagesList);
        double expectedAverageMileage = (double) (42 + 2000) / 2;

        assertEquals(expectedAverageMileage, calculatedAverageMileage, "Calculated average mileage not equal to expected");
    }

    @Test
    void testAverageAfterEditingVehicle() {
        // Price: 11999.99, Horsepower: 1200, Mileage: 42, Year: 2001
        createExampleVehicle();
        Data.addVehicle("Motorcycle", "Dullahan", 1.99, 500, 2000, 1266);

        // Example vehicle's vehicleID is the first added
        int exampleVehicleID = new ArrayList<>(Data.getAllVehicleIDs()).getFirst();
        Data.editVehiclePrice(exampleVehicleID, 1899.99);

        double calculatedAveragePrice = Data.getAverage(new ArrayList<>(Data.getPricesMap().values()));
        double expectedAveragePrice = (1899.99 + 1.99) / 2;

        assertEquals(expectedAveragePrice, calculatedAveragePrice, "Calculated average price did not update after editing price");
    }

    @Test
    void testTop3Expensive(){
        // Create vehicles
        createExampleVehicle();
        createSecondExampleVehicle();
        createThirdExampleVehicle();
        createFourthExampleVehicle();

        // Add all vehicle IDs & Prices to pricesMap
        Map<Integer, Double> pricesMap = new HashMap<>();
        for (int ID : Data.getAllVehicleIDs()) {
            pricesMap.put(ID, Data.getPricesMap().get(ID));
        }

        // Get the top 3 most expensive
        ArrayList<Integer> actualTop3ExpensiveIDs = Data.getTopOrBottomIDsFromDoubleMap(3, true, pricesMap);
        ArrayList<Double> actualTop3Expensive = new ArrayList<>();
        for (int ID : actualTop3ExpensiveIDs) {
            actualTop3Expensive.add(Data.getVehiclePriceFromID(ID));
        }

        // Get the expected top 3 most expensive
        ArrayList<Double> expectedTop3Expensive = new ArrayList<>();
        expectedTop3Expensive.add(199999.99); expectedTop3Expensive.add(11999.99); expectedTop3Expensive.add(1999.99);

        // Compare expected with actual
        assertEquals(expectedTop3Expensive, actualTop3Expensive);
    }

    @Test
    void testTop3Cheapest(){
        createExampleVehicle();
        createSecondExampleVehicle();
        createThirdExampleVehicle();
        createFourthExampleVehicle();

        // Add all vehicle IDs & Prices to pricesMap
        Map<Integer, Double> pricesMap = new HashMap<>();
        for (int ID : Data.getAllVehicleIDs()) {
            pricesMap.put(ID, Data.getPricesMap().get(ID));
        }

        // Get the top 3 cheapest
        ArrayList<Integer> actualTop3CheapestIDs = Data.getTopOrBottomIDsFromDoubleMap(3, false, pricesMap);
        ArrayList<Double> actualTop3Cheapest = new ArrayList<>();
        for (int ID : actualTop3CheapestIDs) {
            actualTop3Cheapest.add(Data.getVehiclePriceFromID(ID));
        }

        // Get the expected top 3 cheapest
        ArrayList<Double> expectedTop3Cheapest = new ArrayList<>();
        expectedTop3Cheapest.add(999.99); expectedTop3Cheapest.add(1999.99);; expectedTop3Cheapest.add(11999.99);

        // Compare expected with actual
        assertEquals(expectedTop3Cheapest, actualTop3Cheapest);

    }
    @Test
    void testTop3Newest(){
        createExampleVehicle();
        createSecondExampleVehicle();
        createThirdExampleVehicle();
        createFourthExampleVehicle();

        // Add all vehicle IDs & manufacturing years to manufacturingYearsMap
        Map<Integer, Integer> manufacturingYearsMap = new HashMap<>();
        for (int ID : Data.getAllVehicleIDs()) {
            manufacturingYearsMap.put(ID, Data.getManufacturingYearsMap().get(ID));
        }

        // Get the top 3 newest vehicles
        ArrayList<Integer> actualTop3NewestIDs = Data.getTopOrBottomIDsFromIntMap(3, true, manufacturingYearsMap);
        ArrayList<Integer> actualTop3Newest = new ArrayList<>();
        for (int ID : actualTop3NewestIDs) {
            actualTop3Newest.add(Data.getVehicleManufacturingYearFromID(ID));
        }

        // Get the expected top 3 newest vehicles
        ArrayList<Integer> expectedTop3Newest = new ArrayList<>();
        expectedTop3Newest.add(2010); expectedTop3Newest.add(2005);; expectedTop3Newest.add(2001);

        // Compare expected with actual
        assertEquals(expectedTop3Newest, actualTop3Newest);
    }

    @Test
    void testTop3Oldest(){
        createExampleVehicle();
        createSecondExampleVehicle();
        createThirdExampleVehicle();
        createFourthExampleVehicle();

        // Add all vehicle IDs & manufacturing years to manufacturingYearsMap
        Map<Integer, Integer> manufacturingYearsMap = new HashMap<>();
        for (int ID : Data.getAllVehicleIDs()) {
            manufacturingYearsMap.put(ID, Data.getManufacturingYearsMap().get(ID));
        }

        // Get the top 3 oldest vehicles
        ArrayList<Integer> actualTop3OldestIDs = Data.getTopOrBottomIDsFromIntMap(3, false, manufacturingYearsMap);
        ArrayList<Integer> actualTop3Oldest = new ArrayList<>();
        for (int ID : actualTop3OldestIDs) {
            actualTop3Oldest.add(Data.getVehicleManufacturingYearFromID(ID));
        }

        // Get the expected top 3 oldest vehicles
        ArrayList<Integer> expectedTop3Oldest = new ArrayList<>();
        expectedTop3Oldest.add(1999); expectedTop3Oldest.add(2001); expectedTop3Oldest.add(2005);

        // Compare expected with actual
        assertEquals(expectedTop3Oldest, actualTop3Oldest);
    }
}
