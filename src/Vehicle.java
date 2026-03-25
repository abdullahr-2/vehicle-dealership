import enums.VehicleType;

import java.util.*;
import java.util.ArrayList;

/**
 * CPSC 233 Project Data file.
 * <p>
 * This file includes a helper class of static functions and storage structures named Data.
 * Collects input from Menu.java, interprets it, then sends an output back to Menu.java
 * <p>
 * March 4, 2025
 * <p>
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 * <p>
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 * <p>
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

public abstract class Vehicle implements Comparable<Vehicle> {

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

    // Getters
    public int getVehicleID() { return vehicleID; }
    public VehicleType getType() { return type; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getHorsepower() { return horsepower; }
    public int getMileage() { return mileage; }
    public int getManufacturingYear() { return manufacturingYear; }

    // Setters (edit methods)
    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setHorsepower(int horsepower) { this.horsepower = horsepower; }
    public void setMileage(int mileage) { this.mileage = mileage; }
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
     * Compare the vehicleID of the current to a different vehicleID
     * <p>
     * Overrides the compareTo method of the Comparable class
     * @return the difference from this vehicle's ID and the other vehicle's ID
     */
    @Override
    public int compareTo(Vehicle other) {
        return this.vehicleID - other.vehicleID;
    }

    /**
     * Check if this vehicle is equal to a different object (Check if their vehicleIDs are equal)
     * <p>
     * Overrides the equals method of the Comparable class
     * @return true if the other object is a vehicle and its vehicleID is equal to the current's, false otherwise
     */
    public boolean equals(Object obj) {
        if (this == obj) { return true; }
        if (!(obj instanceof Vehicle v)) { return false; }
        return this.vehicleID == v.vehicleID;
    }

    /**
     * Returns the vehicle's hash code
     * <p>
     * Overrides the hashCode method of the Comparable class
     * @return the vehicleID converted into hash code
     */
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
    public String[] getAllFields() {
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
     * Returns the vehicle's info in a formatted style
     * <p>
     * Abstract so that each subclass can provide
     * its own specific formatting and include any additional info
     * relevant to that vehicle type
     *
     * @return a formatted String containing this vehicle's information
     */
    public  String toString() {
        return String.format(TO_STRING_FORMAT, this.getVehicleID(), this.getType(), this.getName(), this.getPrice(), this.getMileage(), this.getHorsepower(), this.getManufacturingYear());
    }
}