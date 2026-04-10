package main.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import main.java.dealership.enums.*;
import main.java.dealership.util.*;
import main.java.dealership.vehicles.*;
import java.io.File;
import java.util.*;

/*
 * March 25, 2025
 *
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 *
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 *
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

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

    private static Car createExampleCar() {
        Car vehicle = new Car("Honda Accord", 11999.99, 1200, 42, 2001, BodyStyle.HATCHBACK, 4, 5, 2000, TransmissionType.AUTOMATIC);
        manager.addVehicle(vehicle);
        return vehicle;
    }

    private static Motorcycle createExampleMotorcyle() {
        Motorcycle vehicle = new Motorcycle("Honda Gold Wing", 2999.99, 1500, 10000, 2005, HandleBarStyle.APES, 4, 5, Fairing.FULL);
        manager.addVehicle(vehicle);
        return vehicle;
    }

    private static Plane createExamplePlane() {
        Plane vehicle = new Plane("Cessna", 1999999.99, 30000, 1000, 2010, 385, 30000, 2, 200, LandingGearConfig.TANDEM);
        manager.addVehicle(vehicle);
        return vehicle;
    }

    private static Truck createExampleTruck() {
        Truck vehicle = new Truck("Optimal Primus", 50000.87, 285, 68, 2026, BedSize.LONG, 3500, 1725, AxleConfiguration.SIXBYFOUR);
        manager.addVehicle(vehicle);
        return vehicle;
    }

    // Reset data before each unit test
    @BeforeEach
    void reset() {
        manager.resetData();
    }

    //----------Testing VehicleManager.java----------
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

        assertEquals(expectedCar.getType(), actualCar.getType(), "Added Car does not match type");
        assertEquals(expectedCar.getName(), actualCar.getName(), "Added Car does not match name");
        assertEquals(expectedCar.getPrice(), actualCar.getPrice(), "Added Car does not match price");
        assertEquals(expectedCar.getHorsepower(), actualCar.getHorsepower(), "Added Car does not match horsepower");
        assertEquals(expectedCar.getMileage(), actualCar.getMileage(), "Added Car does not match mileage");
        assertEquals(expectedCar.getManufacturingYear(), actualCar.getManufacturingYear(), "Added Car does not match manufacturing year");
        assertEquals(expectedCar.getBodyStyle(), actualCar.getBodyStyle(), "Added Car does not match body style");
        assertEquals(expectedCar.getNumberOfDoors(), actualCar.getNumberOfDoors(), "Added Car does not match number of doors");
        assertEquals(expectedCar.getSeatingCapacity(), actualCar.getSeatingCapacity(), "Added Car does not match seating capacity");
        assertEquals(expectedCar.getTrunkCapacity(), actualCar.getTrunkCapacity(), "Added Car does not match trunk capacity");
        assertEquals(expectedCar.getTransmissionType(), actualCar.getTransmissionType(), "Added Car does not match transmission type");
    }

    @Test
    void testAddNewTruck() { // Also tests Truck getter's
        createExampleTruck();

        Truck expectedTruck = new Truck("Optimal Primus", 50000.87, 285, 68, 2026, BedSize.LONG, 3500, 1725, AxleConfiguration.SIXBYFOUR);

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Truck actualTruck = (Truck) manager.getVehicle(firstVehicleID);

        assertEquals(expectedTruck.getType(), actualTruck.getType(), "Added Truck does not match type");
        assertEquals(expectedTruck.getName(), actualTruck.getName(), "Added Truck does not match name");
        assertEquals(expectedTruck.getPrice(), actualTruck.getPrice(), "Added Truck does not match price");
        assertEquals(expectedTruck.getHorsepower(), actualTruck.getHorsepower(), "Added Truck does not match horsepower");
        assertEquals(expectedTruck.getMileage(), actualTruck.getMileage(), "Added Truck does not match mileage");
        assertEquals(expectedTruck.getManufacturingYear(), actualTruck.getManufacturingYear(), "Added Truck does not match manufacturing year");
        assertEquals(expectedTruck.getCargoBedSize(), actualTruck.getCargoBedSize(), "Added Truck does not match cargo bed size");
        assertEquals(expectedTruck.getTowingCapacity(), actualTruck.getTowingCapacity(), "Added Truck does not match towing capacity");
        assertEquals(expectedTruck.getPayloadCapacity(), actualTruck.getPayloadCapacity(), "Added Truck does not match payload capacity");
        assertEquals(expectedTruck.getAxleConfiguration(), actualTruck.getAxleConfiguration(), "Added Truck does not match axle configuration");
    }

    @Test
    void testAddNewMotorcycle() { // Also tests Motorcycle getter's
        createExampleMotorcyle();

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Motorcycle actualMotorcycle = (Motorcycle) manager.getVehicle(firstVehicleID);

        assertEquals(VehicleType.MOTORCYCLE, actualMotorcycle.getType(), "Added Motorcycle does not match type");
        assertEquals("Honda Gold Wing", actualMotorcycle.getName(), "Added Motorcycle does not match name");
        assertEquals(2999.99, actualMotorcycle.getPrice(), "Added Motorcycle does not match price");
        assertEquals(1500, actualMotorcycle.getHorsepower(), "Added Motorcycle does not match horsepower");
        assertEquals(10000, actualMotorcycle.getMileage(), "Added Motorcycle does not match mileage");
        assertEquals(2005, actualMotorcycle.getManufacturingYear(), "Added Motorcycle does not match manufacturing year");
        assertEquals(HandleBarStyle.APES, actualMotorcycle.getHandleBarStyle(), "Added Motorcycle does not match handle bar style");
        assertEquals(4, actualMotorcycle.getSeatHeight(), "Added Motorcycle does not match seat height");
        assertEquals(5, actualMotorcycle.getWheelbase(), "Added Motorcycle does not match wheel base");
        assertEquals(Fairing.FULL, actualMotorcycle.getFairingType(), "Added Motorcycle does not match fairing type");
    }

    @Test
    void testAddNewPlane() { // Also tests Plane getter's
        createExamplePlane();

        Plane expectedPlane = new Plane("Cessna", 1999999.99, 30000, 1000, 2010, 385, 30000, 2, 200, LandingGearConfig.TANDEM);

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Plane actualPlane = (Plane) manager.getVehicle(firstVehicleID);

        assertEquals(expectedPlane.getType(), actualPlane.getType(), "Added Plane does not match type");
        assertEquals(expectedPlane.getName(), actualPlane.getName(), "Added Plane does not match name");
        assertEquals(expectedPlane.getPrice(), actualPlane.getPrice(), "Added Plane does not match price");
        assertEquals(expectedPlane.getHorsepower(), actualPlane.getHorsepower(), "Added Plane does not match horsepower");
        assertEquals(expectedPlane.getMileage(), actualPlane.getMileage(), "Added Plane does not match mileage");
        assertEquals(expectedPlane.getManufacturingYear(), actualPlane.getManufacturingYear(), "Added Plane does not match manufacturing year");
        assertEquals(expectedPlane.getWingspan(), actualPlane.getWingspan(), "Added Plane does not match wingspan");
        assertEquals(expectedPlane.getCruisingAltitude(), actualPlane.getCruisingAltitude(), "Added Plane does not match cruising altitude");
        assertEquals(expectedPlane.getNumberOfEngines(), actualPlane.getNumberOfEngines(), "Added Plane does not match number of engines");
        assertEquals(expectedPlane.getPassengerCapacity(), actualPlane.getPassengerCapacity(), "Added Plane does not match passenger capacity");
        assertEquals(expectedPlane.getLandingGearConfiguration(), actualPlane.getLandingGearConfiguration(), "Added Plane does not match landing gear configuration");
    }

    @Test
    void testEditVehicle() {
        createExampleTruck();

        Truck expectedTruck = new Truck("Ford 150", 29999.99, 3000, 3200, 2025, BedSize.STANDARD, 2000,2000, AxleConfiguration.FOURBYTWO);

        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Truck actualTruck = (Truck) manager.getVehicle(firstVehicleID);

        // Edit common fields of vehicle
        actualTruck.setName("Ford 150");
        actualTruck.setPrice(29999.99);
        actualTruck.setHorsepower(3000);
        actualTruck.setMileage(3200);
        actualTruck.setManufacturingYear(2025);

        assertEquals(expectedTruck.getName(), actualTruck.getName(), "Edited vehicle does not match name");
        assertEquals(expectedTruck.getPrice(), actualTruck.getPrice(), "Edited vehicle does not match price");
        assertEquals(expectedTruck.getHorsepower(), actualTruck.getHorsepower(), "Edited vehicle does not match horsepower");
        assertEquals(expectedTruck.getMileage(), actualTruck.getMileage(), "Edited vehicle does not match mileage");
        assertEquals(expectedTruck.getManufacturingYear(), actualTruck.getManufacturingYear(), "Edited vehicle does not match manufacturing year");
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

        assertEquals(expectedCar.getBodyStyle(), actualCar.getBodyStyle(), "Edited Car does not match body style");
        assertEquals(expectedCar.getNumberOfDoors(), actualCar.getNumberOfDoors(), "Edited Car does not match number of doors");
        assertEquals(expectedCar.getSeatingCapacity(), actualCar.getSeatingCapacity(), "Edited Car does not match seating capacity");
        assertEquals(expectedCar.getTrunkCapacity(), actualCar.getTrunkCapacity(), "Edited Car does not match trunk capacity");
        assertEquals(expectedCar.getTransmissionType(), actualCar.getTransmissionType(), "Edited Car does not match transmission type");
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

        assertEquals(expectedTruck.getCargoBedSize(), actualTruck.getCargoBedSize(), "Added Truck does not match cargo bed size");
        assertEquals(expectedTruck.getTowingCapacity(), actualTruck.getTowingCapacity(), "Added Truck does not match towing capacity");
        assertEquals(expectedTruck.getPayloadCapacity(), actualTruck.getPayloadCapacity(), "Added Truck does not match payload capacity");
        assertEquals(expectedTruck.getAxleConfiguration(), actualTruck.getAxleConfiguration(), "Added Truck does not match axle configuration");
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

        assertEquals(expectedMotorcycle.getHandleBarStyle(), actualMotorcycle.getHandleBarStyle(), "Edited Motorcycle does not match handle bar style");
        assertEquals(expectedMotorcycle.getSeatHeight(), actualMotorcycle.getSeatHeight(), "Edited Motorcycle does not match seat height");
        assertEquals(expectedMotorcycle.getWheelbase(), actualMotorcycle.getWheelbase(), "Edited Motorcycle does not match wheel base");
        assertEquals(expectedMotorcycle.getFairingType(), actualMotorcycle.getFairingType(), "Edited Motorcycle does not match fairing type");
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

        assertEquals(expectedPlane.getWingspan(), actualPlane.getWingspan(), "Edited Plane does not match wingspan");
        assertEquals(expectedPlane.getCruisingAltitude(), actualPlane.getCruisingAltitude(), "Edited Plane does not match cruising altitude");
        assertEquals(expectedPlane.getNumberOfEngines(), actualPlane.getNumberOfEngines(), "Edited Plane does not match number of engines");
        assertEquals(expectedPlane.getPassengerCapacity(), actualPlane.getPassengerCapacity(), "Edited Plane does not match passenger capacity");
        assertEquals(expectedPlane.getLandingGearConfiguration(), actualPlane.getLandingGearConfiguration(), "Edited Plane does not match landing gear configuration");
    }

    @Test
    void testCompareTo() {
        Car car = createExampleCar();
        Motorcycle motorcycle = createExampleMotorcyle();
        Truck truck = createExampleTruck();
        Plane plane = createExamplePlane();

        int expectedDifference = 2;
        int actualDifference = truck.compareTo(car);
        assertEquals(expectedDifference, actualDifference, "(1) compareTo function not working as expected");
        int expectedDifference2 = 3;
        int actualDifference2 = plane.compareTo(car);
        assertEquals(expectedDifference2, actualDifference2, "(2) compareTo function not working as expected");
        int expectedDifference3 = -1;
        int actualDifference3 = motorcycle.compareTo(truck);
        assertEquals(expectedDifference3, actualDifference3, "(3) compareTo function not working as expected");
        int expectedDifference4 = 7;
        int actualDifference4 = plane.compareTo(motorcycle);
        assertNotEquals(expectedDifference4, actualDifference4, "(4) compareTo function not working as expected");
    }

    @Test
    void testEquals() {
        Car car = createExampleCar();
        Truck truck = createExampleTruck();

        assertTrue(car.equals(car), "equals function not working as intended");
        assertFalse(car.equals(truck), "equals function not working as intended");
    }

    // TESTING TOP OR BOTTOM METHODS
    @Test
    void testPriceRanking() {
        Car car = createExampleCar();
        Motorcycle motorcycle = createExampleMotorcyle();
        Truck truck = createExampleTruck();
        Plane plane = createExamplePlane();

        ArrayList<Integer> expectedTopIDs = new ArrayList<>();
        expectedTopIDs.add(plane.getVehicleID()); // Most expensive
        expectedTopIDs.add(truck.getVehicleID()); // Second most expensive
        expectedTopIDs.add(car.getVehicleID()); // Third most expensive
        expectedTopIDs.add(motorcycle.getVehicleID()); // Least expensive

        ArrayList<Integer> expectedBottomIDs = new ArrayList<>();
        expectedBottomIDs.add(motorcycle.getVehicleID()); // Cheapest
        expectedBottomIDs.add(car.getVehicleID()); // Second cheapest
        expectedBottomIDs.add(truck.getVehicleID()); // Third cheapest
        expectedBottomIDs.add(plane.getVehicleID()); // Least cheap

        assertEquals(expectedTopIDs, manager.getIDTopOrBottomPrice(4, true), "Price top ranking not equivalent to expected");
        assertEquals(expectedBottomIDs, manager.getIDTopOrBottomPrice(4, false), "Price bottom ranking not equivalent to expected");
    }

    @Test
    void testHorsepowerRanking() {
        Car car = createExampleCar();
        Motorcycle motorcycle = createExampleMotorcyle();
        Truck truck = createExampleTruck();
        Plane plane = createExamplePlane();

        ArrayList<Integer> expectedTopIDs = new ArrayList<>();
        expectedTopIDs.add(plane.getVehicleID()); // Highest horsepower
        expectedTopIDs.add(motorcycle.getVehicleID()); // Second-highest horsepower
        expectedTopIDs.add(car.getVehicleID()); // Third-highest horsepower
        expectedTopIDs.add(truck.getVehicleID()); // Lowest horsepower

        ArrayList<Integer> expectedBottomIDs = new ArrayList<>();
        expectedBottomIDs.add(truck.getVehicleID()); // Lowest horsepower
        expectedBottomIDs.add(car.getVehicleID()); // Second-lowest horsepower
        expectedBottomIDs.add(motorcycle.getVehicleID()); // Third-lowest horsepower
        expectedBottomIDs.add(plane.getVehicleID()); // Highest horsepower

        assertEquals(expectedTopIDs, manager.getIDTopOrBottomHorsepower(4, true), "Horsepower top ranking not equivalent to expected");
        assertEquals(expectedBottomIDs, manager.getIDTopOrBottomHorsepower(4, false), "Horsepower bottom ranking not equivalent to expected");
    }

    @Test
    void testMileageRanking() {
        Car car = createExampleCar();
        Motorcycle motorcycle = createExampleMotorcyle();
        Truck truck = createExampleTruck();
        Plane plane = createExamplePlane();

        ArrayList<Integer> expectedTopIDs = new ArrayList<>();
        expectedTopIDs.add(motorcycle.getVehicleID()); // Highest mileage
        expectedTopIDs.add(plane.getVehicleID()); // Second-highest mileage
        expectedTopIDs.add(truck.getVehicleID()); // Third-highest mileage
        expectedTopIDs.add(car.getVehicleID()); // Lowest mileage

        ArrayList<Integer> expectedBottomIDs = new ArrayList<>();
        expectedBottomIDs.add(car.getVehicleID()); // Lowest mileage
        expectedBottomIDs.add(truck.getVehicleID()); // Second-lowest mileage
        expectedBottomIDs.add(plane.getVehicleID()); // Third-lowest mileage
        expectedBottomIDs.add(motorcycle.getVehicleID()); // Highest mileage

        assertEquals(expectedTopIDs, manager.getIDTopOrBottomMileage(4, true), "Mileage top ranking not equivalent to expected");
        assertEquals(expectedBottomIDs, manager.getIDTopOrBottomMileage(4, false), "Mileage bottom ranking not equivalent to expected");
    }

    @Test
    void testManufacturingYearRanking() {
        Car car = createExampleCar();
        Motorcycle motorcycle = createExampleMotorcyle();
        Truck truck = createExampleTruck();
        Plane plane = createExamplePlane();

        ArrayList<Integer> expectedTopIDs = new ArrayList<>();
        expectedTopIDs.add(truck.getVehicleID()); // Newest
        expectedTopIDs.add(plane.getVehicleID()); // Second-newest
        expectedTopIDs.add(motorcycle.getVehicleID()); // Third-newest
        expectedTopIDs.add(car.getVehicleID()); // Oldest

        ArrayList<Integer> expectedBottomIDs = new ArrayList<>();
        expectedBottomIDs.add(car.getVehicleID()); // Oldest
        expectedBottomIDs.add(motorcycle.getVehicleID()); // Second-oldest
        expectedBottomIDs.add(plane.getVehicleID()); // Third-oldest
        expectedBottomIDs.add(truck.getVehicleID()); // Newest

        assertEquals(expectedTopIDs, manager.getIDTopOrBottomManufacturingYear(4, true), "Manufacturing year top ranking not equivalent to expected");
        assertEquals(expectedBottomIDs, manager.getIDTopOrBottomManufacturingYear(4, false), "Manufacturing year bottom ranking not equivalent to expected");
    }

    @Test
    void testGetTopThreePrice() {
        Car car = createExampleCar();
        Motorcycle motorcycle = createExampleMotorcyle();
        Truck truck = createExampleTruck();
        Plane plane = createExamplePlane();

        ArrayList<Integer> expectedTopIDs = new ArrayList<>();
        expectedTopIDs.add(plane.getVehicleID()); // Most expensive
        expectedTopIDs.add(truck.getVehicleID()); // Second most expensive
        expectedTopIDs.add(car.getVehicleID()); // Third most expensive

        ArrayList<Integer> expectedBottomIDs = new ArrayList<>();
        expectedBottomIDs.add(motorcycle.getVehicleID()); // Cheapest
        expectedBottomIDs.add(car.getVehicleID()); // Second cheapest
        expectedBottomIDs.add(truck.getVehicleID()); // Third cheapest

        assertEquals(expectedTopIDs, manager.getIDTopOrBottomPrice(3, true), "Price top 3 not equivalent to expected");
        assertEquals(expectedBottomIDs, manager.getIDTopOrBottomPrice(3, false), "Price bottom 3 not equivalent to expected");
    }

    // TESTING AVERAGE METHODS
    @Test
    void testGetAveragePrice() {
        Car car = createExampleCar();
        Plane plane = createExamplePlane();

        double expectedAveragePrice = (car.getPrice() + plane.getPrice()) / manager.getVehicleCount();

        assertEquals(expectedAveragePrice, manager.getAveragePrice(), "Average price not calculated correctly");
    }

    @Test
    void testGetAverageMileage() {
        Car car = createExampleCar();
        Plane plane = createExamplePlane();

        double expectedAverageMileage = ((double) (car.getMileage() + plane.getMileage())) / manager.getVehicleCount();

        assertEquals(expectedAverageMileage, manager.getAverageMileage(), "Average mileage not calculated correctly");
    }

    @Test
    void testGetAveragePrice_NoVehicles() {
        double expectedAveragePrice = 0;

        assertEquals(expectedAveragePrice, manager.getAveragePrice(), "Average price without vehicles should be 0");
    }

    @Test
    void testGetAverageMileage_NoVehicles() {
        double expectedAverageMileage = 0;

        assertEquals(expectedAverageMileage, manager.getAverageMileage(), "Average mileage without vehicles should be 0");
    }

    @Test
    void testGetAllFieldsPlane() { // Indirectly tests Vehicle getAllFields
        Plane plane = createExamplePlane();

        String[] expected = new String[] {"PLANE", "Cessna", "1999999.99", "30000", "1000", "2010", "385", "30000", "2", "200", "TANDEM"};
        String[] actual = plane.getAllFields();

        assertArrayEquals(expected, actual, "Plane getAllFields function not working as expected");
    }

    @Test
    void testGetAllFieldsCar() { // Indirectly tests Vehicle getAllFields
        Car car = createExampleCar();

        String[] expected = new String[] {"CAR", "Honda Accord", "11999.99", "1200", "42", "2001", "HATCHBACK", "4", "5", "2000", "AUTOMATIC"};
        String[] actual = car.getAllFields();

        assertArrayEquals(expected, actual, "Car getAllFields function not working as expected");
    }

    @Test
    void testGetAllFieldsTruck() { // Indirectly tests Vehicle getAllFields
        Truck truck = createExampleTruck();

        String[] expected = new String[] {"TRUCK", "Optimal Primus", "50000.87", "285", "68", "2026", "LONG", "3500", "1725", "SIXBYFOUR"};
        String[] actual = truck.getAllFields();

        assertArrayEquals(expected, actual, "Truck getAllFields function not working as expected");
    }

    @Test
    void testGetAllFieldsMotorcycle() { // Indirectly tests Vehicle getAllFields
        Motorcycle motorcycle = createExampleMotorcyle();

        String[] expected = new String[] {"MOTORCYCLE", "Honda Gold Wing", "2999.99", "1500", "10000", "2005", "APES", "4", "5", "FULL"};
        String[] actual = motorcycle.getAllFields();

        assertArrayEquals(expected, actual, "Motorcycle getAllFields function not working as expected");
    }

    @Test
    void testToStringCar() {
        Car car = createExampleCar();

        String expected = "1          Car          Honda Accord 11999.99     42         1200           2001                 Hatchback  4          5          2000           Automatic";
        String actual = car.toString().stripTrailing();

        assertEquals(expected, actual, "Car toString not working as expected");
    }

    @Test
    void testToStringMotorcycle() {
        Motorcycle motorcycle = createExampleMotorcyle();

        String expected = "1          Motorcycle   Honda Gold Wing 2999.99      10000      1500           2005                 Apes       4          5          Full Fairing";
        String actual = motorcycle.toString().stripTrailing();

        assertEquals(expected, actual, "Motorcycle toString not working as expected");
    }

    @Test
    void testToStringTruck() {
        Truck truck = createExampleTruck();

        String expected = "1          Truck        Optimal Primus 50000.87     68         285            2026                 Long       3500       1725       6x4";
        String actual = truck.toString().stripTrailing();

        assertEquals(expected, actual, "Truck toString not working as expected");
    }

    @Test
    void testToStringPlane() {
        Plane plane = createExamplePlane();

        String expected = "1          Plane        Cessna       1999999.99   1000       30000          2010                 385        30000      2          200            Tandem";
        String actual = plane.toString().stripTrailing();

        assertEquals(expected, actual, "Plane toString not working as expected");
    }
}