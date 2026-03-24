import enums.VehicleType;

public class Truck extends Vehicle {
    // Initialize truck's cargoBedSize (int[] {length, width})
    private int[] cargoBedSize = new int[]{};

    // Initialize truck's towing capacity
    private int towingCapacity = 0;

    // Initialize truck's payload capacity
    private int payloadCapacity = 0;

    // Initialize truck's axle configuration
    private int[] axleConfiguration = new int[]{};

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
    public int[] getCargoBedSize() {
        return cargoBedSize;
    }

    /**
     * Set the truck's cargo bed size
     *
     * @param cargoBedSize The new cargo bed size of the truck you are editing
     */
    public void setCargoBedSize(int[] cargoBedSize) {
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
    public int[] getAxleConfiguration() {
        return axleConfiguration;
    }

    /**
     * Set the truck's axle configuration
     *
     * @param axleConfiguration The new axle configuration of the truck that you are editing
     */
    public void setAxleConfiguration(int[] axleConfiguration) {
        this.axleConfiguration = axleConfiguration;
    }

    @Override
    public String toString() {
        return "";
    }
}
