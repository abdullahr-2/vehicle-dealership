package enums;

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
}
