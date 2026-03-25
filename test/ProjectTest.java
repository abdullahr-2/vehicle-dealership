import enums.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import vehicles.*;

import static org.junit.jupiter.api.Assertions.*;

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

    //----------Testing vehicles.Vehicle.java----------
    @Test
    void testAddVehicleID() {
        createExampleCar();

        int expectedID = 1;
        assertEquals(expectedID, manager.getVehiclesList().getFirst().getVehicleID(), "vehicles.Vehicle ID not equivalent to expected");
    }

    @Test
    void testAddNewCar() { // Also tests vehicles.Car getter's
        createExampleCar();

        Car expectedCar = new Car("Honda Accord", 11999.99, 1200, 42, 2001, BodyStyle.HATCHBACK, 4, 5, 2000, TransmissionType.AUTOMATIC);

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Car actualCar = (Car) manager.getVehicle(firstVehicleID);

        assertEquals(expectedCar.getType(), actualCar.getType(), "Added vehicles.Car does not match type");
        assertEquals(expectedCar.getName(), actualCar.getName(), "Added vehicles.Car does not match name");
        assertEquals(expectedCar.getPrice(), actualCar.getPrice(), "Added vehicles.Car does not match price");
        assertEquals(expectedCar.getHorsepower(), actualCar.getHorsepower(), "Added vehicles.Car does not match horsepower");
        assertEquals(expectedCar.getMileage(), actualCar.getMileage(), "Added vehicles.Car does not match mileage");
        assertEquals(expectedCar.getManufacturingYear(), actualCar.getManufacturingYear(), "Added vehicles.Car does not match manufacturing year");
        assertEquals(expectedCar.getBodyStyle(), actualCar.getBodyStyle(), "Added vehicles.Car does not match body style");
        assertEquals(expectedCar.getNumberOfDoors(), actualCar.getNumberOfDoors(), "Added vehicles.Car does not match number of doors");
        assertEquals(expectedCar.getSeatingCapacity(), actualCar.getSeatingCapacity(), "Added vehicles.Car does not match seating capacity");
        assertEquals(expectedCar.getTrunkCapacity(), actualCar.getTrunkCapacity(), "Added vehicles.Car does not match trunk capacity");
        assertEquals(expectedCar.getTransmissionType(), actualCar.getTransmissionType(), "Added vehicles.Car does not match transmission type");
    }

    @Test
    void testAddNewTruck() { // Also tests vehicles.Truck getter's
        createExampleTruck();

        Truck expectedTruck = new Truck("Optimal Primus", 50000.87, 285, 68, 2026, BedSize.LONG, 3500, 1725, AxleConfiguration.SIXBYFOUR);

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Truck actualTruck = (Truck) manager.getVehicle(firstVehicleID);

        assertEquals(expectedTruck.getType(), actualTruck.getType(), "Added vehicles.Truck does not match type");
        assertEquals(expectedTruck.getName(), actualTruck.getName(), "Added vehicles.Truck does not match name");
        assertEquals(expectedTruck.getPrice(), actualTruck.getPrice(), "Added vehicles.Truck does not match price");
        assertEquals(expectedTruck.getHorsepower(), actualTruck.getHorsepower(), "Added vehicles.Truck does not match horsepower");
        assertEquals(expectedTruck.getMileage(), actualTruck.getMileage(), "Added vehicles.Truck does not match mileage");
        assertEquals(expectedTruck.getManufacturingYear(), actualTruck.getManufacturingYear(), "Added vehicles.Truck does not match manufacturing year");
        assertEquals(expectedTruck.getCargoBedSize(), actualTruck.getCargoBedSize(), "Added vehicles.Truck does not match cargo bed size");
        assertEquals(expectedTruck.getTowingCapacity(), actualTruck.getTowingCapacity(), "Added vehicles.Truck does not match towing capacity");
        assertEquals(expectedTruck.getPayloadCapacity(), actualTruck.getPayloadCapacity(), "Added vehicles.Truck does not match payload capacity");
        assertEquals(expectedTruck.getAxleConfiguration(), actualTruck.getAxleConfiguration(), "Added vehicles.Truck does not match axle configuration");
    }

    @Test
    void testAddNewMotorcycle() { // Also tests vehicles.Motorcycle getter's
        createExampleMotorcyle();

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Motorcycle actualMotorcycle = (Motorcycle) manager.getVehicle(firstVehicleID);

        assertEquals(VehicleType.MOTORCYCLE, actualMotorcycle.getType(), "Added vehicles.Motorcycle does not match type");
        assertEquals("Honda Gold Wing", actualMotorcycle.getName(), "Added vehicles.Motorcycle does not match name");
        assertEquals(2999.99, actualMotorcycle.getPrice(), "Added vehicles.Motorcycle does not match price");
        assertEquals(1500, actualMotorcycle.getHorsepower(), "Added vehicles.Motorcycle does not match horsepower");
        assertEquals(10000, actualMotorcycle.getMileage(), "Added vehicles.Motorcycle does not match mileage");
        assertEquals(2005, actualMotorcycle.getManufacturingYear(), "Added vehicles.Motorcycle does not match manufacturing year");
        assertEquals(HandleBarStyle.APES, actualMotorcycle.getHandleBarStyle(), "Added vehicles.Motorcycle does not match handle bar style");
        assertEquals(4, actualMotorcycle.getSeatHeight(), "Added vehicles.Motorcycle does not match seat height");
        assertEquals(5, actualMotorcycle.getWheelbase(), "Added vehicles.Motorcycle does not match wheel base");
        assertEquals(Fairing.FULL, actualMotorcycle.getFairingType(), "Added vehicles.Motorcycle does not match fairing type");
    }

    @Test
    void testAddNewPlane() { // Also tests vehicles.Plane getter's
        createExamplePlane();

        Plane expectedPlane = new Plane("Cessna", 1999999.99, 30000, 1000, 2010, 385, 30000, 2, 200, LandingGearConfig.TANDEM);

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Plane actualPlane = (Plane) manager.getVehicle(firstVehicleID);

        assertEquals(expectedPlane.getType(), actualPlane.getType(), "Added vehicles.Plane does not match type");
        assertEquals(expectedPlane.getName(), actualPlane.getName(), "Added vehicles.Plane does not match name");
        assertEquals(expectedPlane.getPrice(), actualPlane.getPrice(), "Added vehicles.Plane does not match price");
        assertEquals(expectedPlane.getHorsepower(), actualPlane.getHorsepower(), "Added vehicles.Plane does not match horsepower");
        assertEquals(expectedPlane.getMileage(), actualPlane.getMileage(), "Added vehicles.Plane does not match mileage");
        assertEquals(expectedPlane.getManufacturingYear(), actualPlane.getManufacturingYear(), "Added vehicles.Plane does not match manufacturing year");
        assertEquals(expectedPlane.getWingspan(), actualPlane.getWingspan(), "Added vehicles.Plane does not match wingspan");
        assertEquals(expectedPlane.getCruisingAltitude(), actualPlane.getCruisingAltitude(), "Added vehicles.Plane does not match cruising altitude");
        assertEquals(expectedPlane.getNumberOfEngines(), actualPlane.getNumberOfEngines(), "Added vehicles.Plane does not match number of engines");
        assertEquals(expectedPlane.getPassengerCapacity(), actualPlane.getPassengerCapacity(), "Added vehicles.Plane does not match passenger capacity");
        assertEquals(expectedPlane.getLandingGearConfiguration(), actualPlane.getLandingGearConfiguration(), "Added vehicles.Plane does not match landing gear configuration");
    }

    @Test
    void testEditCar() { // Also tests vehicles.Car setter's
        createExampleCar();

        Car expectedCar = new Car("Nissan GT", 12999.99, 2100, 9400, 2006, BodyStyle.SPORT, 2, 5, 1200, TransmissionType.MANUAL);

        // Since there is only one registered vehicle, the first should be it
        int firstVehicleID = manager.getVehiclesList().getFirst().getVehicleID();
        Car actualCar = (Car) manager.getVehicle(firstVehicleID);

        // Edit special fields of the vehicles.Car
        actualCar.setBodyStyle(BodyStyle.SPORT);
        actualCar.setNumberOfDoors(2);
        actualCar.setSeatingCapacity(5);
        actualCar.setTrunkCapacity(1200);
        actualCar.setTransmissionType(TransmissionType.MANUAL);

        assertEquals(expectedCar.getBodyStyle(), actualCar.getBodyStyle(), "Edited vehicles.Car does not match body style");
        assertEquals(expectedCar.getNumberOfDoors(), actualCar.getNumberOfDoors(), "Edited vehicles.Car does not match number of doors");
        assertEquals(expectedCar.getSeatingCapacity(), actualCar.getSeatingCapacity(), "Edited vehicles.Car does not match seating capacity");
        assertEquals(expectedCar.getTrunkCapacity(), actualCar.getTrunkCapacity(), "Edited vehicles.Car does not match trunk capacity");
        assertEquals(expectedCar.getTransmissionType(), actualCar.getTransmissionType(), "Edited vehicles.Car does not match transmission type");
    }

    @Test
    void testEditTruck() { // Also tests vehicles.Truck setter's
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

        assertEquals(expectedTruck.getCargoBedSize(), actualTruck.getCargoBedSize(), "Added vehicles.Truck does not match cargo bed size");
        assertEquals(expectedTruck.getTowingCapacity(), actualTruck.getTowingCapacity(), "Added vehicles.Truck does not match towing capacity");
        assertEquals(expectedTruck.getPayloadCapacity(), actualTruck.getPayloadCapacity(), "Added vehicles.Truck does not match payload capacity");
        assertEquals(expectedTruck.getAxleConfiguration(), actualTruck.getAxleConfiguration(), "Added vehicles.Truck does not match axle configuration");
    }

    @Test
    void testEditMotorcycle() { // Also tests vehicles.Motorcycle setter's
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

        assertEquals(expectedMotorcycle.getHandleBarStyle(), actualMotorcycle.getHandleBarStyle(), "Edited vehicles.Motorcycle does not match handle bar style");
        assertEquals(expectedMotorcycle.getSeatHeight(), actualMotorcycle.getSeatHeight(), "Edited vehicles.Motorcycle does not match seat height");
        assertEquals(expectedMotorcycle.getWheelbase(), actualMotorcycle.getWheelbase(), "Edited vehicles.Motorcycle does not match wheel base");
        assertEquals(expectedMotorcycle.getFairingType(), actualMotorcycle.getFairingType(), "Edited vehicles.Motorcycle does not match fairing type");
    }

    @Test
    void testEditPlane() { // Also tests vehicles.Plane setter's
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

        assertEquals(expectedPlane.getWingspan(), actualPlane.getWingspan(), "Edited vehicles.Plane does not match wingspan");
        assertEquals(expectedPlane.getCruisingAltitude(), actualPlane.getCruisingAltitude(), "Edited vehicles.Plane does not match cruising altitude");
        assertEquals(expectedPlane.getNumberOfEngines(), actualPlane.getNumberOfEngines(), "Edited vehicles.Plane does not match number of engines");
        assertEquals(expectedPlane.getPassengerCapacity(), actualPlane.getPassengerCapacity(), "Edited vehicles.Plane does not match passenger capacity");
        assertEquals(expectedPlane.getLandingGearConfiguration(), actualPlane.getLandingGearConfiguration(), "Edited vehicles.Plane does not match landing gear configuration");
    }
}