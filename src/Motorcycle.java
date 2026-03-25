import enums.VehicleType;

import java.util.Arrays;

public class Motorcycle extends Vehicle {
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

    public Motorcycle(String name, Double price, int horsepower, int mileage, int manufacturingYear, String handleBarStyle, int seatHeight, int wheelbase, String fairingType) {
        super(VehicleType.MOTORCYCLE, name, price, horsepower, mileage, manufacturingYear);
        this.handleBarStyle = handleBarStyle;
        this.seatHeight = seatHeight;
        this.wheelbase = wheelbase;
        this.fairingType = fairingType;
    }

    /**
     * Get the motorcycle's handle bar style
     *
     * @return the motorcycle's handle bar style
     */
    public String getHandleBarStyle() {
        return handleBarStyle;
    }

    /**
     * Set the motorcycle's handle bar style
     *
     * @param handleBarStyle The new handle bar style of the motorcycle being edited
     */
    public void setHandleBarStyle(String handleBarStyle) {
        this.handleBarStyle = handleBarStyle;
    }

    /**
     * Get the motorcycle's seat height
     *
     * @return the motorcycle's seat height
     */
    public int getSeatHeight() {
        return seatHeight;
    }

    /**
     * Set the motorcycle's seat height
     *
     * @param seatHeight The new seat height of the motorcycle being edited
     */
    public void setSeatHeight(int seatHeight) {
        this.seatHeight = seatHeight;
    }

    /**
     * Get the motorcycle's wheelbase
     *
     * @return the motorcycle's wheelbase
     */
    public int getWheelbase() {
        return wheelbase;
    }

    /**
     * Set the motorcycle's wheelbase
     *
     * @param wheelbase The new wheelbase of the motorcycle being edited
     */
    public void setWheelbase(int wheelbase) {
        this.wheelbase = wheelbase;
    }

    /**
     * Get the motorcycle's fairing type
     *
     * @return the motorcycle's fairing type
     */
    public String getFairingType() {
        return fairingType;
    }

    /**
     * Set the motorcycle's fairing type
     *
     * @param fairingType The new fairing type of the motorcycle being edited
     */
    public void setFairingType(String fairingType) {
        this.fairingType = fairingType;
    }

    @Override
    public String[] getAllFields(){
        String[] allFields = Arrays.copyOf(super.getAllFields(),  super.getAllFields().length+4);
        allFields[6]=handleBarStyle;
        allFields[7]=String.valueOf(seatHeight);
        allFields[8]=String.valueOf(wheelbase);
        allFields[9]=fairingType;
        return allFields;
    }

    private static final String FORMAT = "%-10s %-5s %-5s %-10s %n";
    public static final String HEADER = Vehicle.VEHICLE_HEADER+String.format(FORMAT, "Handle Bar Style", "Seat Height", "Wheel Base", "Fairing Type");
    @Override
    public String toString() {
        return super.toString() + String.format(FORMAT, handleBarStyle, seatHeight, wheelbase, fairingType);
    }
}
