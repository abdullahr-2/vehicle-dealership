import enums.VehicleType;

public class Motorcycle extends Vehicle{
    /**
     * Motorcycle's handle bar style (Mini Apes, Apes, Drag Bars, etc.)
     */
    private String handleBarStyle = null;
    /**
     * Motorcycle's seat height (in inches)
     */
    private int seatHeight = 0;
    /**
     * Motorcycle's wheelbase (distance between front and rear wheel)
     */
    private int wheelbase = 0;
    /**
     * Motorcycle's fairing type (full, half, batwing, etc.)
     */
    private String fairingType = null;

    public Motorcycle(VehicleType type, String name, Double price, int horsepower, int mileage, int manufacturingYear, String handleBarStyle, int seatHeight, int wheelbase, String fairingType) {
        super(type, name, price, horsepower, mileage, manufacturingYear);
        this.handleBarStyle=handleBarStyle;
        this.seatHeight=seatHeight;
        this.wheelbase=wheelbase;
        this.fairingType=fairingType;
    }

    /**
     * Get the motorcycle's handle bar style
     *
     * @return the motorcycle's handle bar style
     */
    public static String getHandleBarStyle() {
        return handleBarStyle;
    }

    /**
     * Set the motorcycle's handle bar style
     *
     * @param handleBarStyle The new handle bar style of the motorcycle being edited
     */
    public static void setHandleBarStyle(String handleBarStyle) {
        Motorcycle.handleBarStyle = handleBarStyle;
    }

    /**
     * Get the motorcycle's seat height
     *
     * @return the motorcycle's seat height
     */
    public static int getSeatHeight() {
        return seatHeight;
    }

    /**
     * Set the motorcycle's seat height
     *
     * @param seatHeight The new seat height of the motorcycle being edited
     */
    public static void setSeatHeight(int seatHeight) {
        Motorcycle.seatHeight = seatHeight;
    }

    /**
     * Get the motorcycle's wheelbase
     *
     * @return the motorcycle's wheelbase
     */
    public static int getWheelbase() {
        return wheelbase;
    }

    /**
     * Set the motorcycle's wheelbase
     *
     * @param wheelbase The new wheelbase of the motorcycle being edited
     */
    public static void setWheelbase(int wheelbase) {
        Motorcycle.wheelbase = wheelbase;
    }

    /**
     * Get the motorcycle's fairing type
     *
     * @return the motorcycle's fairing type
     */
    public static String getFairingType() {
        return fairingType;
    }

    /**
     * Set the motorcycle's fairing type
     *
     * @param fairingType The new fairing type of the motorcycle being edited
     */
    public static void setFairingType(String fairingType) {
        Motorcycle.fairingType = fairingType;
    }
}
