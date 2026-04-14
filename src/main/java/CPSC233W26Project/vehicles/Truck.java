package CPSC233W26Project.vehicles;

import CPSC233W26Project.enums.AxleConfiguration;
import CPSC233W26Project.enums.BedSize;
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
 * This class is extending Vehicle, specifically as the Vehicle type of Truck.
 * <p>
 * In addition to the core attributes inherited from Vehicle,
 * this class has new fields of: cargo bed size, towing capacity,
 * payload capacity, and axle configuration.
 */
public class Truck extends Vehicle {
    // Initialize truck's cargoBedSize (short, standard, or long)
    private BedSize cargoBedSize;


    // Initialize truck's towing capacity (in pounds)
    private int towingCapacity;


    // Initialize truck's payload capacity (in pounds)
    private int payloadCapacity;


    // Initialize truck's axle configuration
    private AxleConfiguration axleConfiguration;

    // Constant String format for Truck's toString method
    private static final String TO_STRING_FORMAT = "%-10s %-10d %-10d %-10s %n";

    public Truck(String name, Double price, int horsepower, int mileage, int manufacturingYear, BedSize cargoBedSize, int towingCapacity, int payloadCapacity, AxleConfiguration axleConfiguration) {
        super(VehicleType.TRUCK, name, price, horsepower, mileage, manufacturingYear);
        this.cargoBedSize = cargoBedSize;
        this.towingCapacity = towingCapacity;
        this.payloadCapacity = payloadCapacity;
        this.axleConfiguration = axleConfiguration;
    }

    /**
     * Get the truck's cargo bed size
     *
     * @return The truck's cargo bed size
     */
    public BedSize getCargoBedSize() {
        return cargoBedSize;
    }

    /**
     * Set the truck's cargo bed size
     *
     * @param cargoBedSize The new cargo bed size of the truck you are editing
     */
    public void setCargoBedSize(BedSize cargoBedSize) {
        this.cargoBedSize = cargoBedSize;
    }

    /**
     * Get the truck's towing capacity
     *
     * @return The truck's towing capacity
     */
    public int getTowingCapacity() {
        return towingCapacity;
    }

    /**
     * Set the truck's towing capacity
     *
     * @param towingCapacity The new towing capacity of the truck you are editing
     */
    public void setTowingCapacity(int towingCapacity) {
        this.towingCapacity = towingCapacity;
    }

    /**
     * Get the truck's payload capacity
     *
     * @return The truck's payload capacity
     */
    public int getPayloadCapacity() {
        return this.payloadCapacity;
    }

    /**
     * Set the truck's payload capacity
     *
     * @param payloadCapacity The new payload capacity of the truck you are editing
     */
    public void setPayloadCapacity(int payloadCapacity) {
        this.payloadCapacity = payloadCapacity;
    }

    /**
     * Get the truck's axle configuration
     *
     * @return The truck's axle configuration
     */
    public AxleConfiguration getAxleConfiguration() {
        return axleConfiguration;
    }

    /**
     * Set the truck's axle configuration
     *
     * @param axleConfiguration The new axle configuration of the truck that you are editing
     */
    public void setAxleConfiguration(AxleConfiguration axleConfiguration) {
        this.axleConfiguration = axleConfiguration;
    }

    /**
     * Returns all fields of the Truck as an array of Strings
     * <p>
     * This method extends the base getAllFields method by including
     * the subclass specific fields in addition to the base fields
     * <p>
     * All values are converted to their String representations, making this method
     * suitable for tasks such as CSV file writing
     *
     * @return a String array containing, in order:
     *         type, name, price, horsepower, mileage, manufacturing year,
     *         cargo bed size, towing capacity, payload capacity, and axle configuration
     */
    @Override
    public String[] exportFields(){
        // Base fields inherited from the base Vehicle class
        String[] baseFields = exportBaseFields();

        // Create a copy of the base fields and add length required for additional fields
        String[] allFields = Arrays.copyOf(baseFields,  baseFields.length + 4);

        allFields[6] = this.getCargoBedSize().getDataName();
        allFields[7] = String.valueOf(this.getTowingCapacity());
        allFields[8] = String.valueOf(this.getPayloadCapacity());
        allFields[9] = this.getAxleConfiguration().getDataName();

        return allFields;
    }
    /**
     * Returns the truck's info in a formatted style
     * <p>
     * Overrides the oString method of the Vehicle super class
     * to add Truck specific information.
     *
     * @return a formatted String containing this truck's information
     */
    @Override
    public String toString() {
        return super.toString() + String.format(TO_STRING_FORMAT, this.getCargoBedSize(), this.getTowingCapacity(), this.getPayloadCapacity(), this.getAxleConfiguration());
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
        if(!(o  instanceof Truck t)){
            return false;
        }
        boolean CargoBedSizeEquals = this.cargoBedSize.equals(t.cargoBedSize);
        boolean TowingCapacityEquals = this.towingCapacity == t.towingCapacity;
        boolean PayloadCapacityEquals = this.payloadCapacity == t.payloadCapacity;
        boolean AxleConfigurationEquals = this.axleConfiguration.equals(t.axleConfiguration);

        return CargoBedSizeEquals && TowingCapacityEquals && PayloadCapacityEquals && AxleConfigurationEquals;
    }
}
