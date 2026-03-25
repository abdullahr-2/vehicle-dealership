package enums;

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
}
