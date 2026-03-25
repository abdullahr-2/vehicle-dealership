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

    /**
     * Returns the name for saving/loading
     *
     * @return name for saving/loading
     */
    public String getDataName() {
        return name();
    }

    /**
     * Converts saved String data into the corresponding TransmissionType
     *
     * @param dataName the name being converted into an enum
     * @return the converted TransmissionType
     */
    public static TransmissionType fromDataName(String dataName) {
        return TransmissionType.valueOf(dataName);
    }
}
