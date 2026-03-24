public class Plane extends Vehicle{
    /**
     * Plane's wingspan
     */
    private int wingspan = 0;
    /**
     * Plane's cruisingAltitude
     */
    private int cruisingAltitude = 0;
    /**
     * Plane's numberOfEngines
     */
    private int numberOfEngines = 0;
    /**
     * Plane's passengerCapacity
     */
    private int passengerCapacity = 0;
    /**
     * Plane's landing gear configuration (tricycle, conventional, etc.)
     */
    private String landingGearConfiguration = null;

    public Plane(String type, String name, Double price, int horsepower, int mileage, int manufacturingYear) {
        super(type, name, price, horsepower, mileage, manufacturingYear);
    }

    /**
     * Get the plane's wingspan
     *
     * @return the plane's wingspan
     */
    public static int getWingspan() {
        return wingspan;
    }

    /**
     * Set the plane's wingspan
     *
     * @param wingspan The new wingspan of the plane being edited
     */
    public static void setWingspan(int wingspan) {
        Plane.wingspan = wingspan;
    }

    /**
     * Get the plane's cruising altitude
     *
     * @return the plane's cruising altitude
     */
    public static int getCruisingAltitude() {
        return cruisingAltitude;
    }

    /**
     * Set the plane's cruising altitude
     *
     * @param cruisingAltitude The new cruising altitude of the plane being edited
     */
    public static void setCruisingAltitude(int cruisingAltitude) {
        Plane.cruisingAltitude = cruisingAltitude;
    }

    /**
     * Get the plane's number of engines
     *
     * @return the plane's number of engines
     */
    public static int getNumberOfEngines() {
        return numberOfEngines;
    }

    /**
     * Set the plane's number of engines
     *
     * @param numberOfEngines The new number of engines of the plane being edited
     */
    public static void setNumberOfEngines(int numberOfEngines) {
        Plane.numberOfEngines = numberOfEngines;
    }

    /**
     * Get the plane's passenger capacity
     *
     * @return the plane's passenger capacity
     */
    public static int getPassengerCapacity() {
        return passengerCapacity;
    }

    /**
     * Set the plane's wingspan
     *
     * @param passengerCapacity The new passenger capacity of the plane being edited
     */
    public static void setPassengerCapacity(int passengerCapacity) {
        Plane.passengerCapacity = passengerCapacity;
    }

    /**
     * Get the plane's landing gear configuration
     *
     * @return the plane's landing gear configuration
     */
    public static String getLandingGearConfiguration() {
        return landingGearConfiguration;
    }

    /**
     * Set the plane's landing gear configuration
     *
     * @param landingGearConfiguration The new landing gear configuration of the plane being edited
     */
    public static void setLandingGearConfiguration(String landingGearConfiguration) {
        Plane.landingGearConfiguration = landingGearConfiguration;
    }
}
