package CPSC233W26Project.vehicles;

import CPSC233W26Project.enums.Fairing;
import CPSC233W26Project.enums.HandleBarStyle;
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
 * This class is extending Vehicle, specifically as the Vehicle type of Motorcycle.
 * <p>
 * In addition to the core attributes inherited from Vehicle,
 * this class has new fields of: handle bar style, seat height,
 * wheelbase, and fairing type.
 */
public class Motorcycle extends Vehicle {
     // Motorcycle's handle bar style (Mini Apes, Apes, Drag Bars, etc.)
    private HandleBarStyle handleBarStyle;

     // Motorcycle's seat height (in inches)
    private int seatHeight;

     // Motorcycle's wheelbase (distance between front and rear wheel in inches)
    private int wheelbase;

     // Motorcycle's fairing type (full, half, batwing, etc.)
    private Fairing fairingType;

    // Constant String format for Motorcycle's toString method
    private static final String TO_STRING_FORMAT = "%-10s %-10d %-10d %-12s %n";

    public Motorcycle(String name, Double price, int horsepower, int mileage, int manufacturingYear, HandleBarStyle handleBarStyle, int seatHeight, int wheelbase, Fairing fairingType) {
        super(VehicleType.MOTORCYCLE, name, price, horsepower, mileage, manufacturingYear);
        this.handleBarStyle = handleBarStyle;
        this.seatHeight = seatHeight;
        this.wheelbase = wheelbase;
        this.fairingType = fairingType;
    }

    /**
     * Get the motorcycle's handle bar style
     *
     * @return the motorcycle's handle bar style
     */
    public HandleBarStyle getHandleBarStyle() {
        return handleBarStyle;
    }

    /**
     * Set the motorcycle's handle bar style
     *
     * @param handleBarStyle The new handle bar style of the motorcycle being edited
     */
    public void setHandleBarStyle(HandleBarStyle handleBarStyle) {
        this.handleBarStyle = handleBarStyle;
    }

    /**
     * Get the motorcycle's seat height
     *
     * @return the motorcycle's seat height
     */
    public int getSeatHeight() {
        return seatHeight;
    }

    /**
     * Set the motorcycle's seat height
     *
     * @param seatHeight The new seat height of the motorcycle being edited
     */
    public void setSeatHeight(int seatHeight) {
        this.seatHeight = seatHeight;
    }

    /**
     * Get the motorcycle's wheelbase
     *
     * @return the motorcycle's wheelbase
     */
    public int getWheelbase() {
        return wheelbase;
    }

    /**
     * Set the motorcycle's wheelbase
     *
     * @param wheelbase The new wheelbase of the motorcycle being edited
     */
    public void setWheelbase(int wheelbase) {
        this.wheelbase = wheelbase;
    }

    /**
     * Get the motorcycle's fairing type
     *
     * @return the motorcycle's fairing type
     */
    public Fairing getFairingType() {
        return fairingType;
    }

    /**
     * Set the motorcycle's fairing type
     *
     * @param fairingType The new fairing type of the motorcycle being edited
     */
    public void setFairingType(Fairing fairingType) {
        this.fairingType = fairingType;
    }

    /**
     * Returns all fields of the Motorcycle as an array of Strings
     * <p>
     * This method extends the base getAllFields method by including
     * the subclass specific fields in addition to the base fields
     * <p>
     * All values are converted to their String representations, making this method
     * suitable for tasks such as CSV file writing
     *
     * @return a String array containing, in order:
     *         type, name, price, horsepower, mileage, manufacturing year,
     *         handle bar style, seat height, wheelbase, and fairing type
     */
    @Override
    public String[] exportFields(){
        // Base fields inherited from the base Vehicle class
        String[] baseFields = exportBaseFields();

        // Create a copy of the base fields and add length required for additional fields
        String[] allFields = Arrays.copyOf(baseFields,  baseFields.length + 4);

        allFields[6] = this.getHandleBarStyle().getDataName();
        allFields[7] = String.valueOf(this.getSeatHeight());
        allFields[8] = String.valueOf(this.getWheelbase());
        allFields[9] = this.getFairingType().getDataName();

        return allFields;
    }

    /**
     * Returns the motorcycle's info in a formatted style
     * <p>
     * Overrides the toString method of the Vehicle super class
     * to add Motorcycle specific info.
     *
     * @return a formatted String containing this motorcycle's information
     */
    @Override
    public String toString() {
        return super.toString() +String.format(TO_STRING_FORMAT, this.getHandleBarStyle(), this.getSeatHeight(), this.getWheelbase(), this.getFairingType());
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
        if(!(o  instanceof Motorcycle m)) {
            return false;
        }
        boolean handelBarStyleEquals = this.handleBarStyle == m.handleBarStyle;
        boolean seatHeightEquals = this.seatHeight == m.seatHeight;
        boolean wheelbaseEquals = this.wheelbase == m.wheelbase;
        boolean fairingTypeEquals = this.fairingType == m.fairingType;

        return handelBarStyleEquals && seatHeightEquals && wheelbaseEquals && fairingTypeEquals;
    }
}
