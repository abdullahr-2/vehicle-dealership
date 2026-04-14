package CPSC233W26Project.vehicles;

import CPSC233W26Project.enums.BodyStyle;
import CPSC233W26Project.enums.TransmissionType;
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
 * This class is extending Vehicle, specifically as the Vehicle type of Car.
 * <p>
 * In addition to the core attributes inherited from Vehicle,
 * this class has new fields of: body style, number of doors,
 * seating capacity, seating capacity, trunk capacity, and transmission type.
 */
public class Car extends Vehicle {
    // Initialize car's bodystyle (hatchback, etc..)
    private BodyStyle bodyStyle;

    // Initialize car's number of doors
    private int numberOfDoors;

    // Initialize car's seating capacity
    private int seatingCapacity;

    // Initialize car's trunk capacity (in liters)
    private int trunkCapacity;

    // Initialize car's transmission type (Automatic, Manual, Sequential)
    private TransmissionType transmissionType;

    // Constant String format for Car's toString method
    private static final String TO_STRING_FORMAT = "%-10s %-10d %-10d %-14d %-15s %n";

    public Car(String name, Double price, int horsepower, int mileage, int manufacturingYear, BodyStyle bodyStyle, int numberOfDoors, int seatingCapacity, int trunkCapacity, TransmissionType transmissionType) {
        super(VehicleType.CAR, name, price, horsepower, mileage, manufacturingYear);
        this.bodyStyle = bodyStyle;
        this.numberOfDoors = numberOfDoors;
        this.seatingCapacity = seatingCapacity;
        this.trunkCapacity = trunkCapacity;
        this.transmissionType = transmissionType;
    }

    /**
     * Get the car's body style
     *
     * @return The car's body style (Hatchback, etc...)
     */
    public BodyStyle getBodyStyle() {
        return bodyStyle;
    }

    /**
     * Set the car's body style
     *
     * @param bodyStyle The body style of the car you are editing
     */
    public void setBodyStyle(BodyStyle bodyStyle) {
        this.bodyStyle = bodyStyle;
    }

    /**
     * Get the car's number of doors (How many doors are on this car?)
     *
     * @return The number of doors on the car
     */
    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    /**
     * Set the car's number of doors
     *
     * @param numberOfDoors The new number of doors of the car that you are editing
     */
    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }

    /**
     * Get the car's seating capacity
     *
     * @return The car's seating capacity
     */
    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    /**
     * Set the car's seating capacity
     *
     * @param seatingCapacity The new seating capacity of the car you are editing
     */
    public void setSeatingCapacity(int seatingCapacity) {
        this.seatingCapacity = seatingCapacity;
    }

    /**
     * Get the car's trunk capacity
     *
     * @return The trunk capacity of the car
     */
    public int getTrunkCapacity() {
        return trunkCapacity;
    }

    /**
     * Set the car's trunk capacity
     *
     * @param trunkCapacity The new trunk capacity of the car you are editing
     */
    public void setTrunkCapacity(int trunkCapacity) {
        this.trunkCapacity = trunkCapacity;
    }

    /**
     * Get the car's transmission type (Manual, Automatic, Sequential)
     *
     * @return The transmission type of the car
     */
    public TransmissionType getTransmissionType() {
        return transmissionType;
    }

    /**
     * Set the car's transmission type (Manual, Automatic, Sequential)
     *
     * @param transmissionType The new transmission type of the car you are editing
     */
    public void setTransmissionType(TransmissionType transmissionType) {
        this.transmissionType = transmissionType;
    }

    /**
     * Returns all fields of the Car as an array of Strings.
     * <p>
     * This method extends the base getAllFields method by including
     * the subclass specific fields in addition to the base fields.
     * <p>
     * All values are converted to their String representations, making this method
     * suitable for tasks such as CSV file writing.
     *
     * @return a String array containing, in order:
     *         type, name, price, horsepower, mileage, manufacturing year,
     *         body style, number of doors, seating capacity, trunk capacity,
     *         and transmission type
     */
    @Override
    public String[] exportFields(){
        // Base fields inherited from the base Vehicle class
        String[] baseFields = exportBaseFields();

        // Create a copy of the base fields and add length required for additional fields
        String[] allFields = Arrays.copyOf(baseFields,  baseFields.length + 5);

        allFields[6] = this.getBodyStyle().getDataName();
        allFields[7] = String.valueOf(this.getNumberOfDoors());
        allFields[8] = String.valueOf(this.getSeatingCapacity());
        allFields[9] = String.valueOf(this.getTrunkCapacity());
        allFields[10] = this.getTransmissionType().getDataName();

        return allFields;
    }

    /**
     * Returns the car's info in a formatted style
     * <p>
     * Overrides the toString method of the Vehicle super class
     * to add Car specific information.
     *
     * @return a formatted String containing this car's information
     */
    @Override
    public String toString() {
        return super.toString() + String.format(TO_STRING_FORMAT, this.getBodyStyle(), this.getNumberOfDoors(), this.getSeatingCapacity(), this.getTrunkCapacity(), this.getTransmissionType());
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
        if(!(o  instanceof Car c)){
            return false;
        }
        boolean bodyStyleEquals = this.bodyStyle == c.bodyStyle;
        boolean seatingCapacityEquals = this.seatingCapacity == c.seatingCapacity;
        boolean trunkCapacityEquals = this.trunkCapacity == c.trunkCapacity;
        boolean numberOfDoorsEquals = this.numberOfDoors == c.numberOfDoors;
        boolean transmissionTypeEquals = this.transmissionType == c.transmissionType;

        return bodyStyleEquals && seatingCapacityEquals && trunkCapacityEquals && numberOfDoorsEquals && transmissionTypeEquals;
    }
}
