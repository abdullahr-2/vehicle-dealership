package enums;

public enum Transmission {
    MANUAL("Manual"),
    AUTOMATIC("Automatic");

    /**
     * The display name of the Transmission enum used in string representations.
     */
    private final String stringName;

    /**
     * Constructs a Transmission with a specified display name.
     *
     * @param stringName the String representation of the Transmission
     */
    Transmission(String stringName) {
        this.stringName = stringName;
    }


    /**
     * Returns the display name of this Transmission enum.
     * <p>
     * Overrides the default toString() method to provide a more
     * user-friendly representation instead of the enum constant name.
     *
     * @return the formatted name of the transmission type
     */
    @Override
    public String toString() {
        return stringName;
    }
}
