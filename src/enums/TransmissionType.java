package enums;

public enum TransmissionType {
    MANUAL("Manual"),
    AUTOMATIC("Automatic");

    /**
     * The display name of the Transmission enum used in string representations.
     */
    private final String stringName;

    /**
     * Constructs a TransmissionType with a specified display name.
     *
     * @param stringName the String representation of the TransmissionType
     */
    TransmissionType(String stringName) {
        this.stringName = stringName;
    }


    /**
     * Returns the display name of this TransmissionType enum.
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
