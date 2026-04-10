/*
 * March 25, 2025
 *
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 *
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 *
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

package ca.ucalgary.cpsc233w26project.enums;

/**
 * This is an enum outlining all possible vehicle types
 */
public enum VehicleType {
    CAR("Car"),
    TRUCK("Truck"),
    MOTORCYCLE("Motorcycle"),
    PLANE("Plane");

    /**
     * The display name of the VehicleType used in string representations.
     */
    private final String stringName;

    /**
     * Constructs a VehicleType with a specified display name.
     *
     * @param stringName the String representation of the VehicleType
     */
    VehicleType(String stringName) {
        this.stringName = stringName;
    }


    /**
     * Returns the display name of this VehicleType.
     * <p>
     * Overrides the default toString() method to provide a more
     * user-friendly representation instead of the enum constant name.
     *
     * @return the formatted name of the vehicle type
     */
    @Override
    public String toString() {
        return stringName;
    }

    /**
     * Returns the name for saving/loading
     *
     * @return name for saving/loading
     */
    public String getDataName() {
        return name();
    }

    /**
     * Converts saved String data into the corresponding VehicleType
     *
     * @param dataName the name being converted into an enum
     * @return the converted VehicleType
     */
    public static VehicleType fromDataName(String dataName) {
        return VehicleType.valueOf(dataName);
    }
}
