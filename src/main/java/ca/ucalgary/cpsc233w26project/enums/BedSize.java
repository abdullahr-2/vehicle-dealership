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

/**
 * This is an enum outlining all possible cargo bed sizes
 */
public enum BedSize {
    SHORT("Short"),
    STANDARD("Standard"),
    LONG("Long");

    /**
     * The display name of the Transmission enum used in string representations.
     */
    private final String stringName;

    /**
     * Constructs a BedSize with a specified display name.
     *
     * @param stringName the String representation of the BedSize
     */
    BedSize(String stringName) {
        this.stringName = stringName;
    }


    /**
     * Returns the display name of this BedSize enum.
     * <p>
     * Overrides the default toString() method to provide a more
     * user-friendly representation instead of the enum constant name.
     *
     * @return the formatted name of the bed size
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
     * Converts saved String data into the corresponding BedSize
     *
     * @param dataName the name being converted into an enum
     * @return the converted BedSize
     */
    public static BedSize fromDataName(String dataName) {
        return BedSize.valueOf(dataName);
    }
}
