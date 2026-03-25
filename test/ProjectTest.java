import enums.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.util.*;

/**
 * March 25, 2025
 * <p>
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 * <p>
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 * <p>
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

class ProjectTest {

    private static final VehicleManager manager = VehicleManager.getInstance();

    private static void createExampleCar() {
        Vehicle vehicle = new Car("Honda Accord", 11999.99, 1200, 42, 2001, BodyStyle.HATCHBACK, 4, 5, 2000, TransmissionType.AUTOMATIC);
        manager.addVehicle(vehicle);
    }
    private static void createExampleMotorcyle() {
        Vehicle vehicle = new Motorcycle("Honda Gold Wing", 2999.99, 1500, 10000, 2005, HandleBarStyle.APES, 4, 5, Fairing.FULL);
        manager.addVehicle(vehicle);
    }
    private static void createExamplePlane() {
        Vehicle vehicle = new Plane("Cessna", 1999999.99, 30000, 1000, 2010, 385, 30000, 2, 200, LandingGearConfig.TANDEM);
        manager.addVehicle(vehicle);
    }
    private static void createExampleTruck() {
        Vehicle vehicle = new Truck("Optimal Primus", 50000.87, 285, 68, 2026, BedSize.LONG, 3500, 1725, AxleConfiguration.SIXBYFOUR);
        manager.addVehicle(vehicle);
    }

    // Reset data before each unit test
    @BeforeEach
    void reset() {
        manager.resetData();
    }

    //----------Testing Vehicle.java----------
    @Test
    void testAddVehicleID() {
        createExampleCar();

        int expectedID = 1;
        assertEquals(expectedID, manager.getVehiclesList().getFirst().getVehicleID(), "Vehicle ID not equivalent to expected");
    }

    @Test
    void testAddNewCar() { // Also tests Car getter's
        createExampleCar();

        Car expectedCar = new Car("Honda Accord", 11999.99, 1200, 42, 2001, BodyStyle.HATCHBACK, 4, 5, 2000, TransmissionType.AUTOMATIC);

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Car actualCar = (Car) manager.getVehicle(firstVehicleID);

        assertEquals(expectedCar.getType(), actualCar.getType(),  "Added Car does not match type");
        assertEquals(expectedCar.getName(), actualCar.getName(),  "Added Car does not match name");
        assertEquals(expectedCar.getPrice(), actualCar.getPrice(),  "Added Car does not match price");
        assertEquals(expectedCar.getHorsepower(), actualCar.getHorsepower(),  "Added Car does not match horsepower");
        assertEquals(expectedCar.getMileage(), actualCar.getMileage(),  "Added Car does not match mileage");
        assertEquals(expectedCar.getManufacturingYear(), actualCar.getManufacturingYear(),  "Added Car does not match manufacturing year");
        assertEquals(expectedCar.getBodyStyle(), actualCar.getBodyStyle(),  "Added Car does not match body style");
        assertEquals(expectedCar.getNumberOfDoors(), actualCar.getNumberOfDoors(),  "Added Car does not match number of doors");
        assertEquals(expectedCar.getSeatingCapacity(), actualCar.getSeatingCapacity(),  "Added Car does not match seating capacity");
        assertEquals(expectedCar.getTrunkCapacity(), actualCar.getTrunkCapacity(),  "Added Car does not match trunk capacity");
        assertEquals(expectedCar.getTransmissionType(), actualCar.getTransmissionType(),  "Added Car does not match transmission type");
    }

    @Test
    void testAddNewTruck() { // Also tests Truck getter's
        createExampleTruck();

        Truck expectedTruck = new Truck("Optimal Primus", 50000.87, 285, 68, 2026, BedSize.LONG, 3500, 1725, AxleConfiguration.SIXBYFOUR);

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Truck actualTruck = (Truck) manager.getVehicle(firstVehicleID);

        assertEquals(expectedTruck.getType(), actualTruck.getType(),  "Added Truck does not match type");
        assertEquals(expectedTruck.getName(), actualTruck.getName(),  "Added Truck does not match name");
        assertEquals(expectedTruck.getPrice(), actualTruck.getPrice(),  "Added Truck does not match price");
        assertEquals(expectedTruck.getHorsepower(), actualTruck.getHorsepower(),  "Added Truck does not match horsepower");
        assertEquals(expectedTruck.getMileage(), actualTruck.getMileage(),  "Added Truck does not match mileage");
        assertEquals(expectedTruck.getManufacturingYear(), actualTruck.getManufacturingYear(),  "Added Truck does not match manufacturing year");
        assertEquals(expectedTruck.getCargoBedSize(), actualTruck.getCargoBedSize(),  "Added Truck does not match cargo bed size");
        assertEquals(expectedTruck.getTowingCapacity(), actualTruck.getTowingCapacity(),  "Added Truck does not match towing capacity");
        assertEquals(expectedTruck.getPayloadCapacity(), actualTruck.getPayloadCapacity(),  "Added Truck does not match payload capacity");
        assertEquals(expectedTruck.getAxleConfiguration(), actualTruck.getAxleConfiguration(),  "Added Truck does not match axle configuration");
    }

    @Test
    void testAddNewMotorcycle() { // Also tests Motorcycle getter's
        createExampleMotorcyle();

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Motorcycle actualMotorcycle = (Motorcycle) manager.getVehicle(firstVehicleID);

        assertEquals(VehicleType.MOTORCYCLE, actualMotorcycle.getType(),  "Added Motorcycle does not match type");
        assertEquals("Honda Gold Wing", actualMotorcycle.getName(),  "Added Motorcycle does not match name");
        assertEquals(2999.99, actualMotorcycle.getPrice(),  "Added Motorcycle does not match price");
        assertEquals(1500, actualMotorcycle.getHorsepower(),  "Added Motorcycle does not match horsepower");
        assertEquals(10000, actualMotorcycle.getMileage(),  "Added Motorcycle does not match mileage");
        assertEquals(2005, actualMotorcycle.getManufacturingYear(),  "Added Motorcycle does not match manufacturing year");
        assertEquals(HandleBarStyle.APES, actualMotorcycle.getHandleBarStyle(),  "Added Motorcycle does not match handle bar style");
        assertEquals(4, actualMotorcycle.getSeatHeight(),  "Added Motorcycle does not match seat height");
        assertEquals(5, actualMotorcycle.getWheelbase(),  "Added Motorcycle does not match wheel base");
        assertEquals(Fairing.FULL, actualMotorcycle.getFairingType(),  "Added Motorcycle does not match fairing type");
    }

    @Test
    void testAddNewPlane() { // Also tests Plane getter's
        createExamplePlane();

        Plane expectedPlane = new Plane("Cessna", 1999999.99, 30000, 1000, 2010, 385, 30000, 2, 200, LandingGearConfig.TANDEM);

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Plane actualPlane = (Plane) manager.getVehicle(firstVehicleID);

        assertEquals(expectedPlane.getType(), actualPlane.getType(),  "Added Plane does not match type");
        assertEquals(expectedPlane.getName(), actualPlane.getName(),  "Added Plane does not match name");
        assertEquals(expectedPlane.getPrice(), actualPlane.getPrice(),  "Added Plane does not match price");
        assertEquals(expectedPlane.getHorsepower(), actualPlane.getHorsepower(),  "Added Plane does not match horsepower");
        assertEquals(expectedPlane.getMileage(), actualPlane.getMileage(),  "Added Plane does not match mileage");
        assertEquals(expectedPlane.getManufacturingYear(), actualPlane.getManufacturingYear(),  "Added Plane does not match manufacturing year");
        assertEquals(expectedPlane.getWingspan(), actualPlane.getWingspan(),  "Added Plane does not match wingspan");
        assertEquals(expectedPlane.getCruisingAltitude(), actualPlane.getCruisingAltitude(),  "Added Plane does not match cruising altitude");
        assertEquals(expectedPlane.getNumberOfEngines(), actualPlane.getNumberOfEngines(),  "Added Plane does not match number of engines");
        assertEquals(expectedPlane.getPassengerCapacity(), actualPlane.getPassengerCapacity(),  "Added Plane does not match passenger capacity");
        assertEquals(expectedPlane.getLandingGearConfiguration(), actualPlane.getLandingGearConfiguration(),  "Added Plane does not match landing gear configuration");
    }

    @Test
    void testEditCar() { // Also tests Car setter's
        createExampleCar();

        Car expectedCar = new Car("Nissan GT", 12999.99, 2100, 9400, 2006, BodyStyle.SPORT, 2, 5, 1200, TransmissionType.MANUAL);

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Car actualCar = (Car) manager.getVehicle(firstVehicleID);

        // Edit special fields of the Car
        actualCar.setBodyStyle(BodyStyle.SPORT);
        actualCar.setNumberOfDoors(2);
        actualCar.setSeatingCapacity(5);
        actualCar.setTrunkCapacity(1200);
        actualCar.setTransmissionType(TransmissionType.MANUAL);

        assertEquals(expectedCar.getBodyStyle(), actualCar.getBodyStyle(),  "Edited Car does not match body style");
        assertEquals(expectedCar.getNumberOfDoors(), actualCar.getNumberOfDoors(),  "Edited Car does not match number of doors");
        assertEquals(expectedCar.getSeatingCapacity(), actualCar.getSeatingCapacity(),  "Edited Car does not match seating capacity");
        assertEquals(expectedCar.getTrunkCapacity(), actualCar.getTrunkCapacity(),  "Edited Car does not match trunk capacity");
        assertEquals(expectedCar.getTransmissionType(), actualCar.getTransmissionType(),  "Edited Car does not match transmission type");
    }

    @Test
    void testEditTruck() { // Also tests Truck setter's
        createExampleTruck();

        Truck expectedTruck = new Truck("Ford 150", 42999.99, 230, 4285, 2027, BedSize.STANDARD, 4000, 2000, AxleConfiguration.FOURBYTWO);

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Truck actualTruck = (Truck) manager.getVehicle(firstVehicleID);

        // Edit special fields of truck
        actualTruck.setCargoBedSize(BedSize.STANDARD);
        actualTruck.setTowingCapacity(4000);
        actualTruck.setPayloadCapacity(2000);
        actualTruck.setAxleConfiguration(AxleConfiguration.FOURBYTWO);

        assertEquals(expectedTruck.getCargoBedSize(), actualTruck.getCargoBedSize(),  "Added Truck does not match cargo bed size");
        assertEquals(expectedTruck.getTowingCapacity(), actualTruck.getTowingCapacity(),  "Added Truck does not match towing capacity");
        assertEquals(expectedTruck.getPayloadCapacity(), actualTruck.getPayloadCapacity(),  "Added Truck does not match payload capacity");
        assertEquals(expectedTruck.getAxleConfiguration(), actualTruck.getAxleConfiguration(),  "Added Truck does not match axle configuration");
    }

    @Test
    void testEditMotorcycle() { // Also tests Motorcycle setter's
        createExampleMotorcyle();

        Motorcycle expectedMotorcycle = new Motorcycle("Wild Style", 29999.99, 4000, 10000, 2089, HandleBarStyle.DRAG, 8, 7, Fairing.QUARTER);

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Motorcycle actualMotorcycle = (Motorcycle) manager.getVehicle(firstVehicleID);

        // Edit special fields of truck
        actualMotorcycle.setHandleBarStyle(HandleBarStyle.DRAG);
        actualMotorcycle.setSeatHeight(8);
        actualMotorcycle.setWheelbase(7);
        actualMotorcycle.setFairingType(Fairing.QUARTER);

        assertEquals(expectedMotorcycle.getHandleBarStyle(), actualMotorcycle.getHandleBarStyle(),  "Edited Motorcycle does not match handle bar style");
        assertEquals(expectedMotorcycle.getSeatHeight(), actualMotorcycle.getSeatHeight(),  "Edited Motorcycle does not match seat height");
        assertEquals(expectedMotorcycle.getWheelbase(), actualMotorcycle.getWheelbase(),  "Edited Motorcycle does not match wheel base");
        assertEquals(expectedMotorcycle.getFairingType(), actualMotorcycle.getFairingType(),  "Edited Motorcycle does not match fairing type");
    }

    @Test
    void testEditPlane() { // Also tests Plane setter's
        createExamplePlane();

        Plane expectedPlane = new Plane("Boeing Equinox", 19999.99, 6000, 1000, 2010, 250, 35500, 2, 8, LandingGearConfig.TAILWHEEL);

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Plane actualPlane = (Plane) manager.getVehicle(firstVehicleID);

        // Edit special fields of plane
        actualPlane.setWingspan(250);
        actualPlane.setCruisingAltitude(35500);
        actualPlane.setNumberOfEngines(2);
        actualPlane.setPassengerCapacity(8);
        actualPlane.setLandingGearConfiguration(LandingGearConfig.TAILWHEEL);

        assertEquals(expectedPlane.getWingspan(), actualPlane.getWingspan(),  "Edited Plane does not match wingspan");
        assertEquals(expectedPlane.getCruisingAltitude(), actualPlane.getCruisingAltitude(),  "Edited Plane does not match cruising altitude");
        assertEquals(expectedPlane.getNumberOfEngines(), actualPlane.getNumberOfEngines(),  "Edited Plane does not match number of engines");
        assertEquals(expectedPlane.getPassengerCapacity(), actualPlane.getPassengerCapacity(),  "Edited Plane does not match passenger capacity");
        assertEquals(expectedPlane.getLandingGearConfiguration(), actualPlane.getLandingGearConfiguration(),  "Edited Plane does not match landing gear configuration");
    }
    /*
    @Test
    void testAddVehicleType() {
        createExampleVehicle();

        String expectedType = "Car";
        int vehicleID = new ArrayList<>(Vehicle.getAllVehicleIDs()).getFirst();
        assertEquals(expectedType, Vehicle.getVehicleTypeFromID(vehicleID), "Can't properly add a vehicle type to the vehicleTypes's hashmap");
    }

    @Test
    void testAddVehicleName() {
        createExampleVehicle();

        String expectedName = "Honda Accord";
        int vehicleID = new ArrayList<>(Vehicle.getAllVehicleIDs()).getFirst();
        assertEquals(expectedName, Vehicle.getVehicleNameFromID(vehicleID), "Can't properly add a vehicle name to the vehicleName's hashmap");
    }

    @Test
    void testAddVehiclePrice() {
        createExampleVehicle();

        double expectedPrice = 11999.99;
        int vehicleID = new ArrayList<>(Vehicle.getAllVehicleIDs()).getFirst();
        assertEquals(expectedPrice, Vehicle.getVehiclePriceFromID(vehicleID), "Can't properly add a vehicle price to the vehiclePrice's hashmap");
    }

    @Test
    void testAddVehicleHorsepower() {
        createExampleVehicle();

        int expectedHorsepower = 1200;
        int vehicleID = new ArrayList<>(Vehicle.getAllVehicleIDs()).getFirst();
        assertEquals(expectedHorsepower, Vehicle.getVehicleHorsepowerFromID(vehicleID), "Can't properly add a vehicle horsepower to the vehicleHorsepower's hashmap");
    }

    @Test
    void testAddVehicleMileage() {
        createExampleVehicle();

        int expectedMileage = 42;
        int vehicleID = new ArrayList<>(Vehicle.getAllVehicleIDs()).getFirst();
        assertEquals(expectedMileage, Vehicle.getVehicleMileageFromID(vehicleID), "Can't properly add a vehicle mileage to the vehicleMileages's hashmap");
    }

    @Test
    void testAddVehicleManufacturingYear() {
        createExampleVehicle();

        int expectedManufacturingYear = 2001;
        int vehicleID = new ArrayList<>(Vehicle.getAllVehicleIDs()).getFirst();
        assertEquals(expectedManufacturingYear, Vehicle.getVehicleManufacturingYearFromID(vehicleID), "Can't properly add a vehicle manufacturing year to the vehicleManufacturingYear's hashmap");
    }

    @Test
    void testGetIDsFromNameSingleVehicle() {
        createExampleVehicle();
        Vehicle.addVehicle("Plane", "Yamaha", 42.67, 2000, 5000, 2041);

        int expectedID = 1;
        assertEquals(expectedID, Vehicle.getIDsFromName("Honda Accord").getFirst(), "There should be two vehicles registered even if they have the same name");
    }

    @Test
    void testGetIDsFromMultipleSameNamed() {
        createExampleVehicle();
        Vehicle.addVehicle("Car", "Honda Accord", 42.67, 2000, 5000, 2041);

        ArrayList<Integer> expectedIDs = new ArrayList<>(2);
        expectedIDs.add(1); expectedIDs.add(2);

        assertEquals(expectedIDs, Vehicle.getIDsFromName("Honda Accord"), "There should be two cars registered even if they have the same name");
    }
    */

    @Test
    void testEditVehicleSingleInfo() {
        createExampleCar();

        String expectedName = "Honda Civic";

        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Vehicle actualCar = manager.getVehicle(firstVehicleID);

        manager.editVehicleName(actualCar, "Honda Civic");

        assertEquals(expectedName, actualCar.getName(), "Car's name was not properly edited");
    }

//    @Test
//    void testEditVehicleMultipleInfo() {
//        LandingGearConfig.valueOf("TANDEM");
//    }

//    @Test
//    void testToString(){
//        System.out.println(motor.toString());
//    }

    /*
    @Test
    void testEditVehicleMultipleInfo() {
        createExampleVehicle();
        int vehicleID = new ArrayList<>(Vehicle.getAllVehicleIDs()).getFirst();

        Vehicle.editVehicleName(vehicleID, "Honda Odyssey");
        Vehicle.editVehicleManufacturingYear(vehicleID, 1994);

        String expectedName = "Honda Odyssey";
        assertEquals(expectedName, Vehicle.getVehicleNameFromID(vehicleID), "Can't properly edit a vehicle name in the vehicleName's hashmap");
        assertTrue(Vehicle.getIDsFromName("Honda Accord").isEmpty(), "There should be no vehicle registered under its old name");

        int expectedManufacturingYear = 1994;
        assertEquals(expectedManufacturingYear, Vehicle.getVehicleManufacturingYearFromID(vehicleID), "Can't properly edit a vehicle name in the vehicleManufacturingYear's hashmap");
    }

    @Test
    void testDeleteVehicle() {
        createExampleVehicle();

        int vehicleID = new ArrayList<>(Vehicle.getAllVehicleIDs()).getFirst();
        Vehicle.deleteVehicle(vehicleID);
        assertTrue(Vehicle.getName().isEmpty(), "Can't properly remove a vehicle");
    }

    @Test
    void testGetVehicleInfo() {
        createExampleVehicle();

        Vehicle.addVehicle("Plane", "Belta Air T276", 72906.5863, 5000, 50000, 2192);
        ArrayList<Integer> vehicleIDs = new ArrayList<>(Vehicle.getAllVehicleIDs());

        int hondaVehicleID = vehicleIDs.getFirst();
        int beltaVehicleID = vehicleIDs.get(1);

        String[] expectedHondaInfo = { "Car", "Honda Accord", "11999.99", "42", "1200", "2001" };
        String[] expectedBeltaInfo = { "Plane", "Belta Air T276", "72906.59", "50000", "5000", "2192" };

        assertArrayEquals(expectedHondaInfo, Vehicle.getVehiclesInfo(hondaVehicleID), "Retrieved Honda Accord info not same as expected");
        assertArrayEquals(expectedBeltaInfo, Vehicle.getVehiclesInfo(beltaVehicleID), "Retrieve Belta Air T267 info not same as expected");
    }

    @Test
    void testGetVehicleInfoOnInvalidID() {
        assertNull(Vehicle.getVehiclesInfo(5), "Should not retrieve info for non-existent vehicle ID");
        assertNull(Vehicle.getVehiclesInfo(-1), "Should not retrieve info for negative vehicle ID");
        assertNull(Vehicle.getVehiclesInfo(0), "Should not retrieve info for zero vehicle ID");
    }

    @Test
    void testVehicleCountGeneral() {
        createExampleVehicle();

        int expectedCount = 1;
        int vehicleCount = Vehicle.getGeneralVehicleCount();

        assertEquals(expectedCount, vehicleCount, "There should only be one general vehicle counted");
        assertEquals(expectedCount, Vehicle.getAllVehicleIDs().size(), "Vehicle ID's set should have one item");
    }

    @Test
    void testGeneralVehicleCountForEmpty() {
        // In this case, an example vehicle is not created
        int expectedCount = 0;
        int vehicleCount = Vehicle.getGeneralVehicleCount();

        assertEquals(expectedCount, vehicleCount, "There should be no vehicles counted");
        assertTrue(Vehicle.getAllVehicleIDs().isEmpty(), "The set of vehicle ID's should be empty");
    }

    @Test
    void testVehicleCountByType() {
        createExampleVehicle();

        int expectedCount = 1;
        int carCount = Vehicle.getVehicleCountByType("Car");

        assertEquals(expectedCount, carCount, "There should only be one car counted");
        assertEquals(expectedCount, Vehicle.getTypesMap().size(), "Types map should have one item");
    }

    @Test
    void testVehicleCountByTypeForEmpty() {
        int expectedCount = 0;
        int carCount = Vehicle.getVehicleCountByType("Car");

        assertEquals(expectedCount, carCount, "There should be no cars counted");
        assertTrue(Vehicle.getTypesMap().isEmpty(), "Types map should be empty");
    }

    @Test
    void testGetAverageWithOneVehicle() {
        // Price: 11999.99, Horsepower: 1200, Mileage: 42, Year: 2001
        createExampleVehicle();

        double calculatedAveragePrice = Vehicle.getAverage(new ArrayList<>(Vehicle.getPricesMap().values()));
        double expectedAveragePrice = 11999.99;
        assertEquals(expectedAveragePrice, calculatedAveragePrice, "Calculated average price not equal to expected");

        ArrayList<Double> mileagesList = new ArrayList<>();
        for (int num : new ArrayList<>(Vehicle.getMileagesMap().values())) {
            mileagesList.add((double) num);
        }
        double calculatedAverageMileage = Vehicle.getAverage(mileagesList);
        double expectedAverageMileage = 42;
        assertEquals(expectedAverageMileage, calculatedAverageMileage, "Calculated average mileage not equal to expected");
    }

    @Test
    void testGetAverageWithMultipleVehicles() {
        // Price: 11999.99, Horsepower: 1200, Mileage: 42, Year: 2001
        createExampleVehicle();
        Vehicle.addVehicle("Motorcycle", "Dullahan", 1.99, 500, 2000, 1266);

        double calculatedAveragePrice = Vehicle.getAverage(new ArrayList<>(Vehicle.getPricesMap().values()));
        double expectedAveragePrice = (11999.99 + 1.99) / 2;

        assertEquals(expectedAveragePrice, calculatedAveragePrice, "Calculated average price not equal to expected");

        ArrayList<Double> mileagesList = new ArrayList<>();
        for (int num : new ArrayList<>(Vehicle.getMileagesMap().values())) {
            mileagesList.add((double) num);
        }
        double calculatedAverageMileage = Vehicle.getAverage(mileagesList);
        double expectedAverageMileage = (double) (42 + 2000) / 2;

        assertEquals(expectedAverageMileage, calculatedAverageMileage, "Calculated average mileage not equal to expected");
    }

    @Test
    void testAverageAfterEditingVehicle() {
        // Price: 11999.99, Horsepower: 1200, Mileage: 42, Year: 2001
        createExampleVehicle();
        Vehicle.addVehicle("Motorcycle", "Dullahan", 1.99, 500, 2000, 1266);

        // Example vehicle's vehicleID is the first added
        int exampleVehicleID = new ArrayList<>(Vehicle.getAllVehicleIDs()).getFirst();
        Vehicle.editVehiclePrice(exampleVehicleID, 1899.99);

        double calculatedAveragePrice = Vehicle.getAverage(new ArrayList<>(Vehicle.getPricesMap().values()));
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
        for (int ID : Vehicle.getAllVehicleIDs()) {
            pricesMap.put(ID, Vehicle.getPricesMap().get(ID));
        }

        // Get the top 3 most expensive
        ArrayList<Integer> actualTop3ExpensiveIDs = Vehicle.getTopOrBottomIDsFromDoubleMap(3, true, pricesMap);
        ArrayList<Double> actualTop3Expensive = new ArrayList<>();
        for (int ID : actualTop3ExpensiveIDs) {
            actualTop3Expensive.add(Vehicle.getVehiclePriceFromID(ID));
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
        for (int ID : Vehicle.getAllVehicleIDs()) {
            pricesMap.put(ID, Vehicle.getPricesMap().get(ID));
        }

        // Get the top 3 cheapest
        ArrayList<Integer> actualTop3CheapestIDs = Vehicle.getTopOrBottomIDsFromDoubleMap(3, false, pricesMap);
        ArrayList<Double> actualTop3Cheapest = new ArrayList<>();
        for (int ID : actualTop3CheapestIDs) {
            actualTop3Cheapest.add(Vehicle.getVehiclePriceFromID(ID));
        }

        // Get the expected top 3 cheapest
        ArrayList<Double> expectedTop3Cheapest = new ArrayList<>();
        expectedTop3Cheapest.add(999.99); expectedTop3Cheapest.add(1999.99); expectedTop3Cheapest.add(11999.99);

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
        for (int ID : Vehicle.getAllVehicleIDs()) {
            manufacturingYearsMap.put(ID, Vehicle.getManufacturingYearsMap().get(ID));
        }

        // Get the top 3 newest vehicles
        ArrayList<Integer> actualTop3NewestIDs = Vehicle.getTopOrBottomIDsFromIntMap(3, true, manufacturingYearsMap);
        ArrayList<Integer> actualTop3Newest = new ArrayList<>();
        for (int ID : actualTop3NewestIDs) {
            actualTop3Newest.add(Vehicle.getVehicleManufacturingYearFromID(ID));
        }

        // Get the expected top 3 newest vehicles
        ArrayList<Integer> expectedTop3Newest = new ArrayList<>();
        expectedTop3Newest.add(2010); expectedTop3Newest.add(2005); expectedTop3Newest.add(2001);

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
        for (int ID : Vehicle.getAllVehicleIDs()) {
            manufacturingYearsMap.put(ID, Vehicle.getManufacturingYearsMap().get(ID));
        }

        // Get the top 3 oldest vehicles
        ArrayList<Integer> actualTop3OldestIDs = Vehicle.getTopOrBottomIDsFromIntMap(3, false, manufacturingYearsMap);
        ArrayList<Integer> actualTop3Oldest = new ArrayList<>();
        for (int ID : actualTop3OldestIDs) {
            actualTop3Oldest.add(Vehicle.getVehicleManufacturingYearFromID(ID));
        }

        // Get the expected top 3 oldest vehicles
        ArrayList<Integer> expectedTop3Oldest = new ArrayList<>();
        expectedTop3Oldest.add(1999); expectedTop3Oldest.add(2001); expectedTop3Oldest.add(2005);

        // Compare expected with actual
        assertEquals(expectedTop3Oldest, actualTop3Oldest);
    }

    @Test
    void testSaveFile(){
        createExampleVehicle();
        createSecondExampleVehicle();
        createThirdExampleVehicle();
        File myFile = new File("save.txt");
        Reader.saveFile(myFile);
    }

    @Test
    void testReadFile(){
        File myFile = new File("save.txt");
        Reader.readFile(myFile);
        Set<Integer> IDS=Vehicle.getAllVehicleIDs();
        for (int ID : IDS) {
            String[] all = Vehicle.getVehiclesInfo(ID);
            System.out.println(Arrays.toString(all));

        }
    }
     */

}
