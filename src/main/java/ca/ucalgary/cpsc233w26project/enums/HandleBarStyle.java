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
 * This is an enum outling all possible handle bar styles
 */
public enum HandleBarStyle {
    APES("Apes"),
    MINI_APES("Mini Apes"),
    DRAG("Drag Bars"),
    MOTOCROSS("Motocross Bars");

    /**
     * The display name of the HandleBarStyle used in string representations.
     */
    private final String stringName;

    /**
     * Constructs a HandleBarStyle with a specified display name.
     *
     * @param stringName the String representation of the HandleBarStyle
     */
    HandleBarStyle(String stringName) {
        this.stringName = stringName;
    }


    /**
     * Returns the display name of this HandleBarStyle.
     * <p>
     * Overrides the default toString() method to provide a more
     * user-friendly representation instead of the enum constant name.
     *
     * @return the formatted name of the handle bar style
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
     * Converts saved String data into the corresponding HandleBarStyle
     *
     * @param dataName the name being converted into an enum
     * @return the converted HandleBarStyle
     */
    public static HandleBarStyle fromDataName(String dataName) {
        return HandleBarStyle.valueOf(dataName);
    }
}
