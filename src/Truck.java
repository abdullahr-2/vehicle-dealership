import enums.AxleConfiguration;
import enums.BedSize;
import enums.VehicleType;

import java.util.Arrays;

public class Truck extends Vehicle {
    // Initialize truck's cargoBedSize (short, standard, or long)
    private BedSize cargoBedSize;

    // Initialize truck's towing capacity in pounds
    private int towingCapacity = 0;

    // Initialize truck's payload capacity in pounds
    private int payloadCapacity = 0;

    // Initialize truck's axle configuration
    private AxleConfiguration axleConfiguration;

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
    @Override
    public String[] getAllFields(){
        String[] allFields = Arrays.copyOf(super.getAllFields(),  super.getAllFields().length+4);
        allFields[6]=cargoBedSize.toString();
        allFields[7]=String.valueOf(towingCapacity);
        allFields[8]=String.valueOf(payloadCapacity);
        allFields[9]=axleConfiguration.toString();
        return allFields;
    }

    private static final String FORMAT = "%s\t%s\t%s\t%s\t%n";
    private static final String HEADER = Vehicle.VEHICLE_HEADER+String.format(FORMAT, "Cargo Bed Size", "Towing Capacity", "Payload Capacity", "Axle Configuration");
    //        cargoBedSize;
    //        towingCapacity;
    //        payloadCapacity;
    //        axleConfiguration;
    @Override
    public String toString() {
        return super.toString() + String.format(FORMAT, cargoBedSize, towingCapacity, payloadCapacity, axleConfiguration);
    }
}
