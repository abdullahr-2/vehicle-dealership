package enums;

public enum VehicleType {
    CAR("vehicles.Car"),
    TRUCK("vehicles.Truck"),
    MOTORCYCLE("vehicles.Motorcycle"),
    PLANE("vehicles.Plane");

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
