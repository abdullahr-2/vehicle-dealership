package CPSC233W26Project.vehicles;

import CPSC233W26Project.enums.VehicleType;
import CPSC233W26Project.interfaces.Exportable;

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
 * Abstract base class representing a general vehicle.
 * <p>
 * The Vehicle class defines the core attributes and behaviors that all specific vehicle types
 * (e.g., Car, Truck, Motorcycle, Plane) inherit. It has common attributes such as:
 * name, price, horsepower, mileage, manufacturing year, and type.
 */
public abstract class Vehicle implements Comparable<Vehicle>, Exportable {

    // Initialize ID for vehicle's
    private static int counter = 0;

    private final int vehicleID;
    private final VehicleType type;
    private String name;
    private double price;
    private int horsepower;
    private int mileage;
    private int manufacturingYear;

    private static final String TO_STRING_FORMAT = "%-10d %-12s %-12s %-12.2f %-10d %-14d %-21d";

    public Vehicle(VehicleType type, String name, Double price, int horsepower, int mileage, int manufacturingYear) {
        this.vehicleID = ++counter; // Pre-increment the counter for vehicleID
        this.type = type;
        this.name = name;
        this.price = price;
        this.horsepower = horsepower;
        this.mileage = mileage;
        this.manufacturingYear = manufacturingYear;
    }

    // **----------Getters----------**

    /**
     * Get the vehicle's vehicle id.
     * @return The vehicle id
     */
    public int getVehicleID() { return vehicleID; }

    /**
     * Get the vehicle's vehicle type.
     * @return The vehicle type
     */
    public VehicleType getType() { return type; }

    /**
     * Get the vehicle's name.
     * @return The name
     */
    public String getName() { return name; }

    /**
     * Get the vehicle's price.
     * @return The price
     */
    public double getPrice() { return price; }

    /**
     * Get the vehicle's horsepower.
     * @return The horsepower
     */
    public int getHorsepower() { return horsepower; }

    /**
     * Get the vehicle's mileage.
     * @return The mileage
     */
    public int getMileage() { return mileage; }

    /**
     * Get the vehicle's manufacturing year.
     * @return The manufacturing year
     */
    public int getManufacturingYear() { return manufacturingYear; }

    // **----------Setters (edit methods)----------**

    /**
     * Sets the vehicle's new name.
     *
     * @param name the new name
     */
    public void setName(String name) { this.name = name; }

    /**
     * Sets the vehicle's new price.
     *
     * @param price the new price
     */
    public void setPrice(double price) { this.price = price; }

    /**
     * Sets the vehicle's new horsepower.
     *
     * @param horsepower the new horsepower
     */
    public void setHorsepower(int horsepower) { this.horsepower = horsepower; }

    /**
     * Sets the vehicle's new mileage.
     *
     * @param mileage the new mileage
     */
    public void setMileage(int mileage) { this.mileage = mileage; }

    /**
     * Sets the vehicle's new manufacturing year.
     *
     * @param year the new manufacturing year
     */
    public void setManufacturingYear(int year) { this.manufacturingYear = year; }

    /**
     * Resets the vehicle ID counter back to its initial value.
     * <p>
     * This ensures that newly created vehicles will start agaim from ID 1.
     * Intended for testing or full system resets.
     */
    public static void resetCounter() {
        counter = 0;
    }

    /**
     * Compares this Vehicle with another Vehicle for ordering.
     * <p>
     * Vehicles are ordered primarily by price (ascending). If two vehicles
     * have the same price, they are then compared by manufacturing year
     * (ascending). If those are also equal, they are compared by horsepower
     * (ascending).
     * <p>
     * This ordering allows collections of vehicles to be sorted in a
     * meaningful way for analysis, such as identifying cheaper vehicles
     * or comparing performance within similar price ranges.
     *
     * @param other the Vehicle to be compared
     * @return a negative integer, zero, or a positive integer as this Vehicle
     *         is less than, equal to, or greater than the specified Vehicle
     * @throws NullPointerException if the specified Vehicle is null
     */
    @Override
    public int compareTo(Vehicle other) {
        if (other == null) {
            throw new NullPointerException("Cannot compare to null");
        }

        int priceCompare = Double.compare(this.price, other.price);
        if (priceCompare != 0) return priceCompare;

        int yearCompare = Integer.compare(this.manufacturingYear, other.manufacturingYear);
        if (yearCompare != 0) return yearCompare;

        return Integer.compare(this.horsepower, other.horsepower);
    }

    /**
     * Check if this vehicle is equal to a different object (Check if their fields are equal)
     * <p>
     * Overrides the equals method of the Comparable class
     * @return true if the other object is a vehicle and its fields are equal to the current's, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) { return true; }
        if (!(obj instanceof Vehicle v)) { return false; }
        if(this.vehicleID == v.vehicleID) { return true; }
        boolean typeEquals = this.type == v.type;
        boolean nameEquals = this.name.equals(v.name);
        boolean priceEquals = this.price == v.price;
        boolean horsepowerEquals = this.horsepower == v.horsepower;
        boolean mileageEquals = this.mileage == v.mileage;
        boolean manufacturingYearEquals = this.manufacturingYear == v.manufacturingYear;
        return typeEquals && nameEquals && priceEquals && horsepowerEquals && mileageEquals && manufacturingYearEquals;
    }

    /**
     * Returns the vehicle's hash code
     * <p>
     * Overrides the hashCode method of the Comparable class
     * @return the vehicleID converted into hash code
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(vehicleID);
    }

    /**
     * Returns all core fields of the vehicle as an array of Strings.
     * This does not include any subclass specific fields.
     * <p>
     * This method converts each attribute of the vehicle into its String
     * representation, making it useful for tasks such as file writing
     * (e.g., CSV export), display formatting, or data transfer.
     *
     * @return a String array containing, in order:
     *         type, name, price, horsepower, mileage, and manufacturing year
     */
    protected String[] exportBaseFields() {
        return new String[]{
                this.getType().getDataName(),
                this.getName(),
                Double.toString(this.getPrice()),
                Integer.toString(this.getHorsepower()),
                Integer.toString(this.getMileage()),
                Integer.toString(this.getManufacturingYear())
        };
    }

    /**
     * Abstract method implementation from the Exportable interface.
     * Exports all fields relevant to the specific vehicle,
     * with each vehicle type having their own specific fields.
     *
     * @return all the fields connected to the vehicle
     */
    @Override
    public abstract String[] exportFields();

    /**
     * Returns the vehicle's info in a formatted style
     * <p>
     * Subclasses will override to add information specific to that subtype
     *
     * @return a formatted String containing this vehicle's information
     */
    @Override
    public String toString() {
        return String.format(TO_STRING_FORMAT, this.getVehicleID(), this.getType(), this.getName(), this.getPrice(), this.getMileage(), this.getHorsepower(), this.getManufacturingYear());
    }
}