import enums.Transmission;
import enums.VehicleType;

public class Car extends Vehicle {
    // Initialize car's bodystyle (hatchback, etc..)
    private static String bodyStyle = null;

    // Initialize car's number of doors
    private static int numberOfDoors = 0;

    // Initialize car's seating capacity
    private static int seatingCapacity = 0;

    // Initialize car's trunk capacity
    private static int trunkCapacity = 0;

    // Initialize car's transmission type (Automatic, Manual, Sequential)
    private static Transmission transmissionType;

    public Car(String name, Double price, int horsepower, int mileage, int manufacturingYear, String bodyStyle, int numberOfDoors, int seatingCapacity, int trunkCapacity, Transmission transmissionType) {
        super(VehicleType.CAR, name, price, horsepower, mileage, manufacturingYear);
        Car.bodyStyle = bodyStyle;
        Car.numberOfDoors = numberOfDoors;
        Car.seatingCapacity = seatingCapacity;
        Car.trunkCapacity = trunkCapacity;
        Car.transmissionType = transmissionType;
    }

    /**
     * Get the car's body style
     *
     * @return The car's body style (Hatchback, etc...)
     */
    public static String getBodyStyle() {
        return bodyStyle;
    }

    /**
     * Set the car's body style
     *
     * @param bodyStyle The body style of the car you are editing
     */
    public static void setBodyStyle(String bodyStyle) {
        Car.bodyStyle = bodyStyle;
    }

    /**
     * Get the car's number of doors (How many doors are on this car?)
     *
     * @return The number of doors on the car
     */
    public static int getNumberOfDoors() {
        return numberOfDoors;
    }

    /**
     * Set the car's number of doors
     *
     * @param numberOfDoors The new number of doors of the car that you are editing
     */
    public static void setNumberOfDoors(int numberOfDoors) {
        Car.numberOfDoors = numberOfDoors;
    }

    /**
     * Get the car's seating capacity
     *
     * @return The car's seating capacity
     */
    public static int getSeatingCapacity() {
        return seatingCapacity;
    }

    /**
     * Set the car's seating capacity
     *
     * @param seatingCapacity The new seating capacity of the car you are editing
     */
    public static void setSeatingCapacity(int seatingCapacity) {
        Car.seatingCapacity = seatingCapacity;
    }

    /**
     * Get the car's trunk capacity
     *
     * @return The trunk capacity of the car
     */
    public static int getTrunkCapacity() {
        return trunkCapacity;
    }

    /**
     * Set the car's trunk capacity
     *
     * @param trunkCapacity The new trunk capacity of the car you are editing
     */
    public static void setTrunkCapacity(int trunkCapacity) {
        Car.trunkCapacity = trunkCapacity;
    }

    /**
     * Get the car's transmission type (Manual, Automatic, Sequential)
     *
     * @return The transmission type of the car
     */
    public static Transmission getTransmissionType() {
        return transmissionType;
    }

    /**
     * Set the car's transmission type (Manual, Automatic, Sequential)
     *
     * @param transmissionType The new transmission type of the car you are editing
     */
    public static void setTransmissionType(Transmission transmissionType) {
        Car.transmissionType = transmissionType;
    }
}
