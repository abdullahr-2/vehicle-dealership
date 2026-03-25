import enums.VehicleType;

import java.util.Arrays;

public class Plane extends Vehicle {
    /**
     * Plane's wingspan in feet
     */
    private int wingspan = 0;
    /**
     * Plane's cruisingAltitude in feet
     */
    private int cruisingAltitude = 0;
    /**
     * Plane's numberOfEngines
     */
    private int numberOfEngines = 0;
    /**
     * Plane's passengerCapacity
     */
    private int passengerCapacity = 0;
    /**
     * Plane's landing gear configuration (tricycle, conventional, etc.)
     */
    private String landingGearConfiguration = null;

    public Plane(String name, Double price, int horsepower, int mileage, int manufacturingYear, int wingspan, int cruisingAltitude, int numberOfEngines, int passengerCapacity) {
        super(VehicleType.PLANE, name, price, horsepower, mileage, manufacturingYear);
        this.wingspan = wingspan;
        this.cruisingAltitude = cruisingAltitude;
        this.numberOfEngines = numberOfEngines;
        this.passengerCapacity = passengerCapacity;
        this.landingGearConfiguration = getLandingGearConfiguration();
    }

    /**
     * Get the plane's wingspan
     *
     * @return the plane's wingspan
     */
    public int getWingspan() {
        return wingspan;
    }

    /**
     * Set the plane's wingspan
     *
     * @param wingspan The new wingspan of the plane being edited
     */
    public void setWingspan(int wingspan) {
        this.wingspan = wingspan;
    }

    /**
     * Get the plane's cruising altitude
     *
     * @return the plane's cruising altitude
     */
    public int getCruisingAltitude() {
        return cruisingAltitude;
    }

    /**
     * Set the plane's cruising altitude
     *
     * @param cruisingAltitude The new cruising altitude of the plane being edited
     */
    public void setCruisingAltitude(int cruisingAltitude) {
        this.cruisingAltitude = cruisingAltitude;
    }

    /**
     * Get the plane's number of engines
     *
     * @return the plane's number of engines
     */
    public int getNumberOfEngines() {
        return numberOfEngines;
    }

    /**
     * Set the plane's number of engines
     *
     * @param numberOfEngines The new number of engines of the plane being edited
     */
    public void setNumberOfEngines(int numberOfEngines) {
        this.numberOfEngines = numberOfEngines;
    }

    /**
     * Get the plane's passenger capacity
     *
     * @return the plane's passenger capacity
     */
    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    /**
     * Set the plane's wingspan
     *
     * @param passengerCapacity The new passenger capacity of the plane being edited
     */
    public void setPassengerCapacity(int passengerCapacity) {
        this.passengerCapacity = passengerCapacity;
    }

    /**
     * Get the plane's landing gear configuration
     *
     * @return the plane's landing gear configuration
     */
    public String getLandingGearConfiguration() {
        return landingGearConfiguration;
    }

    /**
     * Set the plane's landing gear configuration
     *
     * @param landingGearConfiguration The new landing gear configuration of the plane being edited
     */
    public void setLandingGearConfiguration(String landingGearConfiguration) {
        this.landingGearConfiguration = landingGearConfiguration;
    }


    @Override
    public String[] getAllFields(){
        String[] allFields = Arrays.copyOf(super.getAllFields(),  super.getAllFields().length+4);
        allFields[6]=String.valueOf(wingspan);
        allFields[7]=String.valueOf(cruisingAltitude);
        allFields[8]=String.valueOf(numberOfEngines);
        allFields[9]=landingGearConfiguration;
        return allFields;
    }
    private static final String FORMAT = "%s\t%s\t%s\t%s\t%s\t%n";
    public static final String HEADER = Vehicle.VEHICLE_HEADER + String.format(FORMAT, "Wingspan", "Cruising Altitude", "Number of Engines","Passenger Capacity", "Landing gear Configuration");
//wingspan;
//cruisingAltitude;
//numberOfEngines;
//passengerCapacity;
//getLandingGearConfiguration();
    @Override
    public String toString() {
        return String.format(FORMAT, getWingspan(),getCruisingAltitude(),getNumberOfEngines(),getPassengerCapacity(),getLandingGearConfiguration());
    }
}
