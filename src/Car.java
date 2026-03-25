import enums.BodyStyle;
import enums.TransmissionType;
import enums.VehicleType;

import java.util.Arrays;

public class Car extends Vehicle {
    // Initialize car's bodystyle (hatchback, etc..)
    private BodyStyle bodyStyle;

    // Initialize car's number of doors
    private int numberOfDoors = 0;

    // Initialize car's seating capacity
    private int seatingCapacity = 0;

    // Initialize car's trunk capacity (in liters)
    private int trunkCapacity = 0;

    // Initialize car's transmission type (Automatic, Manual, Sequential)
    private TransmissionType transmissionType;

    // Constant String format for Car's toString method
    private static final String TO_STRING_FORMAT = "%-10d %-12s %-12s %-12.2f %-10d %-14d %-14d %-15s %-10d %-10d %-10d %-15s %n";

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
     * Returns all fields of the Car as an array of Strings
     * <p>
     * This method extends the base getAllFields method by including
     * the subclass specific fields in addition to the base fields
     * <p>
     * All values are converted to their String representations, making this method
     * suitable for tasks such as CSV file writing
     *
     * @return a String array containing, in order:
     *         type, name, price, horsepower, mileage, manufacturing year,
     *         body style, number of doors, seating capacity, trunk capacity,
     *         and transmission type
     */
    @Override
    public String[] getAllFields(){
        String [] allFields = Arrays.copyOf(super.getAllFields(),  super.getAllFields().length + 5);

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
     * Overrides the abstract toString method of the Vehicle super class
     *
     * @return a formatted String containing this car's information
     */
    @Override
    public String toString() {
        return String.format(TO_STRING_FORMAT, this.getVehicleID(), this.getType(), this.getName(), this.getPrice(), this.getMileage(), this.getHorsepower(), this.getManufacturingYear(), this.getBodyStyle(), this.getNumberOfDoors(), this.getSeatingCapacity(), this.getTrunkCapacity(), this.getTransmissionType());
    }
}
