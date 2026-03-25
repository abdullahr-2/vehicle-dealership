package enums;

public enum AxleConfiguration {
    FOURBYTWO("4x2"),
    SIXBYTWO("6x2"),
    SIXBYFOUR("6x4"),
    EIGHTBYFOUR("8x4");


    /**
     * The display name of the AxleConfiguration enum used in string representations.
     */
    private final String stringName;

    /**
     * Constructs an AxleConfiguration with a specified display name.
     *
     * @param stringName the String representation of the AxleConfiguration
     */
    AxleConfiguration(String stringName) {
        this.stringName = stringName;
    }


    /**
     * Returns the display name of this AxleConfiguration enum.
     * <p>
     * Overrides the default toString() method to provide a more
     * user-friendly representation instead of the enum constant name.
     *
     * @return the formatted name of the axle configuration
     */
    @Override
    public String toString() {
        return stringName;
    }
}
