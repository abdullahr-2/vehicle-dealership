/*
 * March 25, 2025
 *
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 *
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 *
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

package ca.ucalgary.cpsc233w26project.enums;

/*
 * This is an enum outlining all possible axle configurations
 */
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

    /**
     * Returns the name for saving/loading
     *
     * @return name for saving/loading
     */
    public String getDataName() {
        return name();
    }

    /**
     * Converts saved String data into the corresponding AxleConfiguration
     *
     * @param dataName the name being converted into an enum
     * @return the converted AxleConfiguration
     */
    public static AxleConfiguration fromDataName(String dataName) {
        return AxleConfiguration.valueOf(dataName);
    }
}
