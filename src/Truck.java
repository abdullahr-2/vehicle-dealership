import enums.VehicleType;

public class Truck extends Vehicle{
    // Initialize truck's cargoBedSize (int[] {length, width})
    private static int[] cargoBedSize = new int[]{};

    // Initialize truck's towing capacity
    private static int towingCapacity = 0;

    // Initialize truck's payload capacity
    private static int payloadCapacity = 0;

    // Initialize truck's axle configuration
    private static int[] axleConfiguration = new int[]{};

    public Truck(String name, Double price, int horsepower, int mileage, int manufacturingYear, int[] cargoBedSize, int towingCapacity, int payloadCapacity, int[] axleConfiguration) {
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
    public static int[] getCargoBedSize() {
        return cargoBedSize;
    }

    /**
     * Set the truck's cargo bed size
     *
     * @param cargoBedSize The new cargo bed size of the truck you are editing
     */
    public static void setCargoBedSize(int[] cargoBedSize) {
        Truck.cargoBedSize = cargoBedSize;
    }

    /**
     * Get the truck's towing capacity
     *
     * @return The truck's towing capacity
     */
    public static int getTowingCapacity() {
        return towingCapacity;
    }

    /**
     * Set the truck's towing capacity
     *
     * @param towingCapacity The new towing capacity of the truck you are editing
     */
    public static void setTowingCapacity(int towingCapacity) {
        Truck.towingCapacity = towingCapacity;
    }

    /**
     * Get the truck's payload capacity
     *
     * @return The truck's payload capacity
     */
    public static int getPayloadCapacity() {
        return payloadCapacity;
    }

    /**
     * Set the truck's payload capacity
     *
     * @param payloadCapacity The new payload capacity of the truck you are editing
     */
    public static void setPayloadCapacity(int payloadCapacity) {
        Truck.payloadCapacity = payloadCapacity;
    }

    /**
     * Get the truck's axle configuration
     *
     * @return The truck's axle configuration
     */
    public static int[] getAxleConfiguation() {
        return axleConfiguration;
    }

    /**
     * Set the truck's axle configuration
     *
     * @param axleConfiguation The new axle configuration of the truck that you are editing
     */
    public static void setAxleConfiguation(int[] axleConfiguation) {
        Truck.axleConfiguration = axleConfiguation;
    }
}
