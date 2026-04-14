package CPSC233W26Project.vehicles;

import CPSC233W26Project.enums.LandingGearConfig;
import CPSC233W26Project.enums.VehicleType;
import java.util.Arrays;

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
 * CPSC 233 Project Data file.
 * <p>
 * This class is extending Vehicle, specifically as the Vehicle type of Plane.
 * <p>
 * In addition to the core attributes inherited from Vehicle,
 * this class has new fields of: wingspan, cruising altitude,
 * number of engines, passenger capacity, and landing gear configuration
 */
public class Plane extends Vehicle {
     // Plane's wingspan (in feet)
    private int wingspan;

     // Plane's cruisingAltitude (in feet)
    private int cruisingAltitude;

     // Plane's numberOfEngines
    private int numberOfEngines;

     // Plane's passengerCapacity
    private int passengerCapacity;

     // Plane's landing gear configuration (tricycle, conventional, etc.)
    private LandingGearConfig landingGearConfiguration;

    // Constant String format for Plane's toString method
    private static final String TO_STRING_FORMAT = "%-10d %-10d %-10d %-14d %-15s %n";

    public Plane(String name, Double price, int horsepower, int mileage, int manufacturingYear, int wingspan, int cruisingAltitude, int numberOfEngines, int passengerCapacity, LandingGearConfig landingGearConfiguration) {
        super(VehicleType.PLANE, name, price, horsepower, mileage, manufacturingYear);
        this.wingspan = wingspan;
        this.cruisingAltitude = cruisingAltitude;
        this.numberOfEngines = numberOfEngines;
        this.passengerCapacity = passengerCapacity;
        this.landingGearConfiguration = landingGearConfiguration;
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
    public LandingGearConfig getLandingGearConfiguration() {
        return landingGearConfiguration;
    }

    /**
     * Set the plane's landing gear configuration
     *
     * @param landingGearConfiguration The new landing gear configuration of the plane being edited
     */
    public void setLandingGearConfiguration(LandingGearConfig landingGearConfiguration) {
        this.landingGearConfiguration = landingGearConfiguration;
    }


    /**
     * Returns all fields of the Plane as an array of Strings
     * <p>
     * This method extends the base getAllFields method by including
     * the subclass specific fields in addition to the base fields
     * <p>
     * All values are converted to their String representations, making this method
     * suitable for tasks such as CSV file writing
     *
     * @return a String array containing, in order:
     *         wingspan, cruising altitude, number of engines,
     *         passenger capacity, and landing gear configuration
     */
    @Override
    public String[] exportFields(){
        // Base fields inherited from the base Vehicle class
        String[] baseFields = exportBaseFields();

        // Create a copy of the base fields and add length required for additional fields
        String[] allFields = Arrays.copyOf(baseFields,  baseFields.length + 5);

        allFields[6] = String.valueOf(this.getWingspan());
        allFields[7] = String.valueOf(this.getCruisingAltitude());
        allFields[8] = String.valueOf(this.getNumberOfEngines());
        allFields[9] = String.valueOf(this.getPassengerCapacity());
        allFields[10] = this.getLandingGearConfiguration().getDataName();

        return allFields;
    }


    /**
     * Returns the plane's info in a formatted style
     * <p>
     * Overrides the toString method of the Vehicle super class
     * to add Plane specific info.
     *
     * @return a formatted String containing this plane's information
     */
    @Override
    public String toString() {
        return super.toString() + String.format(TO_STRING_FORMAT, this.getWingspan(), this.getCruisingAltitude(), this.getNumberOfEngines(), this.getPassengerCapacity(), this.getLandingGearConfiguration());
    }

    /**
     * Check if this vehicle is equal to a different object (Check if their fields are equal)
     * <p>
     * Overrides the equals method of the Comparable class
     * @return true if the other object is a vehicle and its fields are equal to the current's, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if(!super.equals(o)){return false;}
        if(!(o  instanceof Plane p)){
            return false;
        }
        boolean wingsSpansEquals = this.wingspan == p.wingspan;
        boolean cruisingAltitudeEquals = this.cruisingAltitude == p.cruisingAltitude;
        boolean numberOfEnginesEquals = this.numberOfEngines == p.numberOfEngines;
        boolean passengerCapacityEquals = this.passengerCapacity == p.passengerCapacity;
        boolean landingGearConfigurationEquals = this.landingGearConfiguration == p.landingGearConfiguration;

        return wingsSpansEquals && cruisingAltitudeEquals && numberOfEnginesEquals && passengerCapacityEquals && landingGearConfigurationEquals;
    }
}
