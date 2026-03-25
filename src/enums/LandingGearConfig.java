package enums;

public enum LandingGearConfig {
    TRICYCLE("Tricycle"),
    TAILWHEEL("Tailwheel"),
    TANDEM("Tandem"),
    BICYCLE("Bicycle");

    /**
     * The display name of the LandingGearConfig used in string representations.
     */
    private final String stringName;

    /**
     * Constructs a LandingGearConfig with a specified display name.
     *
     * @param stringName the String representation of the LandingGearConfig
     */
    LandingGearConfig(String stringName) {
        this.stringName = stringName;
    }


    /**
     * Returns the display name of this LandingGearConfig.
     * <p>
     * Overrides the default toString() method to provide a more
     * user-friendly representation instead of the enum constant name.
     *
     * @return the formatted name of the landing gear cnfiguration
     */
    @Override
    public String toString() {
        return stringName;
    }

//    public static LandingGearConfig valueOf(String name) {
//        for (LandingGearConfig landingGearConfig : LandingGearConfig.values()) {
//            if (landingGearConfig.stringName.equals(name)) {
//                return landingGearConfig;
//            }
//        }
//        return null;
//    }
}
