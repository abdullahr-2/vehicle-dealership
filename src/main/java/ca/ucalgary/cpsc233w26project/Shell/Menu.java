package ca.ucalgary.cpsc233w26project.Shell;/*
 * March 25, 2025
 *
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 *
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 *
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

import java.io.File;
import java.io.IOException;
import java.util.*;
import ca.ucalgary.cpsc233w26project.*;
import ca.ucalgary.cpsc233w26project.enums.*;
import ca.ucalgary.cpsc233w26project.vehicles.*;

/**
 * CPSC 233 Project Menu file.
 * <p>
 * This file displays the menu to the terminal, allows user input to store data and retrieve data.
 * This data is stored and retrieved from Vehicle.java, Menu.java simply does the display.
 */
public class Menu {
    private static final Scanner scanner = new Scanner(System.in);
    private static final VehicleManager manager = VehicleManager.getInstance();

    // ArrayList containing all menu options available to user
    private static final ArrayList<String> initialOptions = new ArrayList<>();
    private static final ArrayList<String> addVehicleOptions = new ArrayList<>();
    private static final ArrayList<String> getBodyStyleOptions = new ArrayList<>();
    private static final ArrayList<String> getTransmissionTypeOptions = new ArrayList<>();
    private static final ArrayList<String> getHandleBarStyleOptions = new ArrayList<>();
    private static final ArrayList<String> getFairingOptions = new ArrayList<>();
    private static final ArrayList<String> getBedSizeOptions = new ArrayList<>();
    private static final ArrayList<String> getAxleConfigurationOptions = new ArrayList<>();
    private static final ArrayList<String> getLandingGearConfigurationOptions = new ArrayList<>();
    private static final ArrayList<String> editVehicleDataOptions = new ArrayList<>();
    private static final ArrayList<String> outputDataOptions = new ArrayList<>();

    private static final ArrayList<String> saveLoadDataOptions = new ArrayList<>();


    // Initialize options into ArrayLists
    static {
        initialOptions.add("Exit");
        initialOptions.add("Add a new Vehicle");
        initialOptions.add("Edit Vehicle data");
        initialOptions.add("Delete a Vehicle");
        initialOptions.add("Output vehicle information from currently registered vehicles");
        initialOptions.add("Save/Load data");

        addVehicleOptions.add("Return to main menu");
        addVehicleOptions.add("Add a new Car");
        addVehicleOptions.add("Add a new Motorcycle");
        addVehicleOptions.add("Add a new Truck");
        addVehicleOptions.add("Add a new Plane");

        getBodyStyleOptions.add("Sedan");
        getBodyStyleOptions.add("Hatchback");
        getBodyStyleOptions.add("SUV");
        getBodyStyleOptions.add("Van");
        getBodyStyleOptions.add("Sport");

        getTransmissionTypeOptions.add("Manual transmission");
        getTransmissionTypeOptions.add("Automatic transmission");

        getHandleBarStyleOptions.add("Apes");
        getHandleBarStyleOptions.add("Mini Apes");
        getHandleBarStyleOptions.add("Drag Bars");
        getHandleBarStyleOptions.add("Motocross Bars");

        getFairingOptions.add("Full Fairing");
        getFairingOptions.add("Half Fairing");
        getFairingOptions.add("Quarter Fairing");
        getFairingOptions.add("Belly Pan");

        getBedSizeOptions.add("Short bed (5.5-5.8ft)");
        getBedSizeOptions.add("Standard bed (6.5ft)");
        getBedSizeOptions.add("Long bed (8ft)");

        getAxleConfigurationOptions.add("4x2");
        getAxleConfigurationOptions.add("6x2");
        getAxleConfigurationOptions.add("6x4");
        getAxleConfigurationOptions.add("8x4");

        getLandingGearConfigurationOptions.add("Tricycle");
        getLandingGearConfigurationOptions.add("Tailwheel");
        getLandingGearConfigurationOptions.add("Tandem");
        getLandingGearConfigurationOptions.add("Bicycle");

        editVehicleDataOptions.add("Return to main menu");
        editVehicleDataOptions.add("Edit Vehicle name");
        editVehicleDataOptions.add("Edit Vehicle price");
        editVehicleDataOptions.add("Edit Vehicle horsepower");
        editVehicleDataOptions.add("Edit Vehicle mileage");
        editVehicleDataOptions.add("Edit Vehicle manufacturing year");

        outputDataOptions.add("Return to main menu");
        outputDataOptions.add("Display a specific Vehicle's information");
        outputDataOptions.add("Display all Vehicles");
        outputDataOptions.add("Display all Vehicles of a specific type");
        outputDataOptions.add("Display count of Vehicles");
        outputDataOptions.add("List Bottom 3 Vehicles by mileage");
        outputDataOptions.add("List Top 3 Vehicles by horsepower");
        outputDataOptions.add("List Top 3 most expensive Vehicles");
        outputDataOptions.add("List Top 3 cheapest Vehicles");
        outputDataOptions.add("List Top 3 newest Vehicles");
        outputDataOptions.add("List Top 3 oldest Vehicles");
        outputDataOptions.add("Get average mileage of all Vehicles");
        outputDataOptions.add("Get average price of all Vehicles");
        outputDataOptions.add("Compare statistics of two Vehicles");

        saveLoadDataOptions.add("Return to main menu");
        saveLoadDataOptions.add("Save current data");
        saveLoadDataOptions.add("Add data from file to current data");
        saveLoadDataOptions.add("Change save file");
    }

    // Constants for displaying output
    private static final String VEHICLE_FORMAT = "%-10s %-12s %-12s %-12s %-10s %-14s %-20s %-60s %n";
    private static final String VEHICLE_HEADER = String.format(VEHICLE_FORMAT, "ID", "TYPE", "NAME", "PRICE", "MILEAGE", "HORSEPOWER", "MANUFACTURING YEAR", "TYPE SPECIFIC INFO");
    private static String VEHICLE_SEP = "";
    static{
        for (int i = 0; i < VEHICLE_HEADER.length(); i++){
            VEHICLE_SEP += "-";
        }
    }

    private static final String VEHICLE_FORMAT_COMPARE = "%18s %-2s %8s %1s %-10s %n";
    private static final String VEHICLE_HEADER_COMPARE = String.format(VEHICLE_FORMAT_COMPARE, "                  ", " ", "VEHICLE 1", " ", "VEHICLE 2");
    private static String VEHICLE_SEP_COMPARE = "";
    static{
        for (int i = 0; i < VEHICLE_HEADER_COMPARE.length(); i++){
            VEHICLE_SEP_COMPARE += "-";
        }
    }

    private static final int INDEX_TYPE = 0;
    private static final int INDEX_NAME = 1;
    private static final int INDEX_PRICE = 2;
    private static final int INDEX_MILEAGE = 3;
    private static final int INDEX_HORSEPOWER = 4;
    private static final int INDEX_MANUFACTURING_YEAR = 5;

    /**
     * This function is what runs the menuLoop() function and is called from ca.ucalgary.cpsc233w26project.Shell.Main.java
     */
    public static void runMenu() {
        menuLoop(initialOptions, "Welcome to the vehicle dealership! What would you like to do?");
        //When loop is done, it will return to ca.ucalgary.cpsc233w26project.Shell.Main
    }

    /**
     * Creates and returns a formatted menu message
     * Note: This function's design is based off the one given in the example video by Dr. Hudson,
     *       however we have turned that design into a function for better flexibility and reusability
     *       Source: https://d2l.ucalgary.ca/d2l/le/content/719643/viewContent/7310043/View
     *
     * @param options An ArrayList of Strings containing the menu options (cannot be null)
     * @param header A String that gives context to the user, printed before the menu options
     * @return A menu message with a header and numbered menu options
     */
    private static String getMenuOptions(ArrayList<String> options, String header) {
        String optMessage = header + "\n \tMenu Options \n";

        // Use string builder so that we can change the content of our string
        StringBuilder sb = new StringBuilder();
        sb.append(optMessage);

        // The string printed is formatted as follows:
        // \t adds a tab to the string
        // %d attaches a number to the message (the i being looped over), followed by a period
        // %s attaches the option string to the message (the string at index i in the options ArrayList)
        // \n adds a new line
        for (int i = 0; i < options.size(); i++) {
            sb.append(String.format("\t%d. %s\n", i, options.get(i)));
        }

        optMessage = sb.toString();
        return optMessage;
    }

    /**
     * Handle choice input from user and test for errors
     *
     * @return A choice string which corresponds to an option number given by the menu
     */
    private static int getChoice() {
        int choice = -1;

        while (choice < 0) {
            System.out.print("Enter your choice: ");

            String input = scanner.nextLine().trim();

            try {
                choice = Integer.parseInt(input);
                if (choice < 0) {
                    System.out.println("Your choice must be 0 or greater!");
                }

            } catch (NumberFormatException e) {
                System.out.printf("%nNot a valid choice! %n");
            }
        }

        return choice;
    }

    /**
     * Gets input string from user and parses it into an integer.
     * Also handles errors in input
     *
     * @param quantityName A String representing the quantity name of which we are asking an integer for
     * @param editingInt A boolean for if the quantity is being assigned to an already registered vehicle
     * @return The input string parsed as an integer
     */
    private static int getUserInputInt(String quantityName, boolean editingInt) {
        int value = -1;

        while (value <= 0) {
            if (editingInt) { System.out.printf("Enter the vehicle's new %s: ", quantityName); }
            else { System.out.printf("Enter the vehicle's %s: ", quantityName); }

            String input = scanner.nextLine().trim();

            try {
                value = Integer.parseInt(input);
                if (value <= 0) {
                    System.out.printf("%s must be greater than 0!%n", quantityName);
                }

            } catch (NumberFormatException e) {
                System.out.printf("%nNot a valid integer! %n");
            }
        }

        return value;
    }

    /**
     * Gets input string from user.
     * Also handles errors in input
     *
     * @param quantityName A String representing the quantity name of which we are asking an integer for
     * @param editingString A boolean for if the quantity is being assigned to an already registered vehicle
     * @return The input string
     */
    private static String getUserInputString(String quantityName, boolean editingString) {
        if (editingString) { System.out.printf("Enter the vehicle's new %s: ", quantityName); }
        else { System.out.printf("Enter the vehicle's %s: ", quantityName); }
        String input;
        do {
            input = scanner.nextLine().trim();
        } while(input.isEmpty());

        return input;
    }

    /**
     * Gets input string from user and parses it into a double
     * Also handles errors in input
     *
     * @param quantityName A String representing the quantity name of which we are asking a double for
     * @param editingDouble A boolean for if the quantity is being assigned to an already registered vehicle
     * @return The input string parsed as a double
     */
    private static double getUserInputDouble(String quantityName, boolean editingDouble) {
        double value = -1;

        while (value <= 0) {
            if (editingDouble) { System.out.printf("Enter the vehicle's new %s: ", quantityName); }
            else { System.out.printf("Enter the vehicle's %s: ", quantityName); }

            String input = scanner.nextLine().trim();

            try {
                value = Double.parseDouble(input);
                if (value <= 0) {
                    System.out.printf("%s must be greater than 0!%n", quantityName);
                }

            } catch (NumberFormatException e) {
                System.out.printf("%nNot a valid number! %n");
            }
        }

        return value;
    }

    /**
     * Given an inputted ID and name, checks if there exists such a vehicle in VehicleManager.
     *
     * @param id An inputted int representing a vehicle's registered ID
     * @param name An inputted String which is the vehicle's registered name
     * @return True if there exists a vehicle with the inputted name and ID in VehicleManager, false otherwise
     */
    private static boolean checkRegisteredVehicle(int id, String name) {
        for (Vehicle registeredVehicle : manager.getVehiclesList()) {
            if (registeredVehicle.getVehicleID() == id && registeredVehicle.getName().equals(name)) { return true; }
        }

        System.out.printf("%nThere is no vehicle under the name %s and vehicle ID of %d registered at this dealership! %n", name, id);
        return false;
    }

    /**
     * This function runs the menu display.
     * <p>
     * Note: This function's design is based off the one given in the example video by Dr. Hudson
     *       Source: https://d2l.ucalgary.ca/d2l/le/content/719643/viewContent/7310043/View
     *
     * @param optionsList An ArrayList of Strings containing the menu options (cannot be null)
     * @param header A String that gives context to the user, printed before the menu options
     */
    private static void menuLoop(ArrayList<String> optionsList, String header) {
        int option = -1;

        // Option 0 is always exit
        while (option != 0) {
            String optMessage = getMenuOptions(optionsList, header);
            System.out.println(optMessage);

            // Get user input
            option = getChoice();

            if (option > 0 && option < optionsList.size()) {
                System.out.printf("Selected option %d. %s%n",
                        option, optionsList.get(option));
            }

            switch (option) {
                case 0 -> System.out.println("Exiting...");
                case 1 -> addNewVehicleMenu();
                case 2 -> editVehicleDataMenu();
                case 3 -> menuDeleteVehicle();
                case 4 -> getVehicleInfoMenu();
                case 5 -> saveLoadDataMenu();
                default -> System.out.printf("Option %d not recognized!%n", option);
            }

            if (option != 0) {
                System.out.printf("%nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    /**
     * This is a sub-menu for adding new vehicles.
     * <p>
     * This is merely a copy of the runMenu() functions but with different text and switch cases.
     */
    private static void addNewVehicleMenu() {
        int option = -1;

        while (option != 0) {
            String menu = getMenuOptions(addVehicleOptions, "What kind of vehicle would you like to add?");

            System.out.println(menu);

            // Get user input
            option = getChoice();

            if (option > 0 && option < addVehicleOptions.size()) {
                System.out.printf("Selected option %d. %s%n",
                        option, addVehicleOptions.get(option));
            }

            switch (option) {
                case 0 -> System.out.println("Returning to ca.ucalgary.cpsc233w26project.Shell.Main Menu...");
                case 1 -> menuRegisterNewVehicle(VehicleType.CAR);
                case 2 -> menuRegisterNewVehicle(VehicleType.MOTORCYCLE);
                case 3 -> menuRegisterNewVehicle(VehicleType.TRUCK);
                case 4 -> menuRegisterNewVehicle(VehicleType.PLANE);
                default -> System.out.printf("Option %d not recognized!%n", option);
            }

            if (option != 0) {
                System.out.println("Press Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    /**
     * Opens a sub-menu which allows the user to choose a car body style.
     * <p>
     * This is merely a copy of the runMenu() functions but with different text and switch cases.
     *
     * @return the body style size the user chooses
     */
    private static BodyStyle getBodyStyleMenu() {
        int option = -1;

        // Transmission type we are returning
        BodyStyle bodyStyle = null;

        while (bodyStyle == null) {
            String menu = getMenuOptions(getBodyStyleOptions, "What is the cargo bed size?");

            System.out.println(menu);

            // Get user input
            option = getChoice();

            if (option >= 0 && option < getBodyStyleOptions.size()) {
                System.out.printf("Selected option %d. %s%n",
                        option, getBodyStyleOptions.get(option));

                switch (option) {
                    case 0 -> bodyStyle = BodyStyle.SEDAN;
                    case 1 -> bodyStyle = BodyStyle.HATCHBACK;
                    case 2 -> bodyStyle = BodyStyle.SUV;
                    case 3 -> bodyStyle = BodyStyle.VAN;
                    case 4 -> bodyStyle = BodyStyle.SPORT;
                    default -> System.out.printf("Option %d not recognized!%n", option);
                }
            } else {
                System.out.printf("Option %d not recognized!%n", option);
            }
        }

        return bodyStyle;
    }

    /**
     * Opens a sub-menu which allows the user to choose a transmission type.
     * <p>
     * This is merely a copy of the runMenu() functions but with different text and switch cases.
     *
     * @return the transmission type the user chooses
     */
    private static TransmissionType getTransmissionTypeMenu() {
        int option = -1;

        // Transmission type we are returning
        TransmissionType transmissionType = null;

        while (transmissionType == null) {
            String menu = getMenuOptions(getTransmissionTypeOptions, "What transmission type does it have?");

            System.out.println(menu);

            // Get user input
            option = getChoice();

            if (option >= 0 && option < getTransmissionTypeOptions.size()) {
                System.out.printf("Selected option %d. %s%n",
                        option, getTransmissionTypeOptions.get(option));

                switch (option) {
                    case 0 -> transmissionType = TransmissionType.MANUAL;
                    case 1 -> transmissionType = TransmissionType.AUTOMATIC;
                    default -> System.out.printf("Option %d not recognized!%n", option);
                }
            } else {
                System.out.printf("Option %d not recognized!%n", option);
            }
        }
        
        return transmissionType;
    }

    /**
     * Opens a sub-menu which allows the user to choose a handle style.
     * <p>
     * This is merely a copy of the runMenu() functions but with different text and switch cases.
     *
     * @return the handle bar style size the user chooses
     */
    private static HandleBarStyle getHandleBarStyleMenu() {
        int option = -1;

        // Transmission type we are returning
        HandleBarStyle handleBarStyle = null;

        while (handleBarStyle == null) {
            String menu = getMenuOptions(getHandleBarStyleOptions, "What is the cargo bed size?");

            System.out.println(menu);

            // Get user input
            option = getChoice();

            if (option >= 0 && option < getHandleBarStyleOptions.size()) {
                System.out.printf("Selected option %d. %s%n",
                        option, getHandleBarStyleOptions.get(option));

                switch (option) {
                    case 0 -> handleBarStyle = HandleBarStyle.APES;
                    case 1 -> handleBarStyle = HandleBarStyle.MINI_APES;
                    case 2 -> handleBarStyle = HandleBarStyle.DRAG;
                    case 3 -> handleBarStyle = HandleBarStyle.MOTOCROSS;
                    default -> System.out.printf("Option %d not recognized!%n", option);
                }
            } else {
                System.out.printf("Option %d not recognized!%n", option);
            }
        }

        return handleBarStyle;
    }

    /**
     * Opens a sub-menu which allows the user to choose a handle style.
     * <p>
     * This is merely a copy of the runMenu() functions but with different text and switch cases.
     *
     * @return the handle bar style size the user chooses
     */
    private static Fairing getFairingMenu() {
        int option = -1;

        // Transmission type we are returning
        Fairing fairing = null;

        while (fairing == null) {
            String menu = getMenuOptions(getFairingOptions, "What is the cargo bed size?");

            System.out.println(menu);

            // Get user input
            option = getChoice();

            if (option >= 0 && option < getFairingOptions.size()) {
                System.out.printf("Selected option %d. %s%n",
                        option, getFairingOptions.get(option));

                switch (option) {
                    case 0 -> fairing = Fairing.FULL;
                    case 1 -> fairing = Fairing.HALF;
                    case 2 -> fairing = Fairing.QUARTER;
                    case 3 -> fairing = Fairing.BELLY;
                    default -> System.out.printf("Option %d not recognized!%n", option);
                }
            } else {
                System.out.printf("Option %d not recognized!%n", option);
            }
        }

        return fairing;
    }

    /**
     * Opens a sub-menu which allows the user to choose a cargo bed size.
     * <p>
     * This is merely a copy of the runMenu() functions but with different text and switch cases.
     *
     * @return the cargo bed size the user chooses
     */
    private static BedSize getBedSizeMenu() {
        int option = -1;

        // Transmission type we are returning
        BedSize bedSize = null;

        while (bedSize == null) {
            String menu = getMenuOptions(getBedSizeOptions, "What is the cargo bed size?");

            System.out.println(menu);

            // Get user input
            option = getChoice();

            if (option >= 0 && option < getBedSizeOptions.size()) {
                System.out.printf("Selected option %d. %s%n",
                        option, getBedSizeOptions.get(option));

                switch (option) {
                    case 0 -> bedSize = BedSize.SHORT;
                    case 1 -> bedSize = BedSize.STANDARD;
                    case 2 -> bedSize = BedSize.LONG;
                    default -> System.out.printf("Option %d not recognized!%n", option);
                }
            } else {
                System.out.printf("Option %d not recognized!%n", option);
            }
        }

        return bedSize;
    }

    /**
     * Opens a sub-menu which allows the user to choose an axle configuration.
     * <p>
     * This is merely a copy of the runMenu() functions but with different text and switch cases.
     *
     * @return the axle configuration the user chooses
     */
    private static AxleConfiguration getAxleConfigurationMenu() {
        int option = -1;

        AxleConfiguration axleConfiguration = null;

        while (axleConfiguration == null) {
            String menu = getMenuOptions(getAxleConfigurationOptions, "What is the axle configuration?");

            System.out.println(menu);

            // Get user input
            option = getChoice();

            if (option >= 0 && option < getAxleConfigurationOptions.size()) {
                System.out.printf("Selected option %d. %s%n",
                        option, getAxleConfigurationOptions.get(option));

                switch (option) {
                    case 0 -> axleConfiguration = AxleConfiguration.FOURBYTWO;
                    case 1 -> axleConfiguration = AxleConfiguration.SIXBYTWO;
                    case 2 -> axleConfiguration = AxleConfiguration.SIXBYFOUR;
                    case 3 -> axleConfiguration = AxleConfiguration.EIGHTBYFOUR;
                    default -> System.out.printf("Option %d not recognized!%n", option);
                }
            } else {
                System.out.printf("Option %d not recognized!%n", option);
            }
        }

        return axleConfiguration;
    }

    /**
     * Opens a sub-menu which allows the user to choose a landing gear configuration.
     * <p>
     * This is merely a copy of the runMenu() functions but with different text and switch cases.
     *
     * @return the landing gear configuration the user chooses
     */
    private static LandingGearConfig getLandingGearConfigurationMenu() {
        int option = -1;

        LandingGearConfig landingGearConfig = null;

        while (landingGearConfig == null) {
            String menu = getMenuOptions(getLandingGearConfigurationOptions, "What is the axle configuration?");

            System.out.println(menu);

            // Get user input
            option = getChoice();

            if (option >= 0 && option < getLandingGearConfigurationOptions.size()) {
                System.out.printf("Selected option %d. %s%n",
                        option, getLandingGearConfigurationOptions.get(option));

                switch (option) {
                    case 0 -> landingGearConfig = LandingGearConfig.TRICYCLE;
                    case 1 -> landingGearConfig = LandingGearConfig.TAILWHEEL;
                    case 2 -> landingGearConfig = LandingGearConfig.TANDEM;
                    case 3 -> landingGearConfig = LandingGearConfig.BICYCLE;
                    default -> System.out.printf("Option %d not recognized!%n", option);
                }
            } else {
                System.out.printf("Option %d not recognized!%n", option);
            }
        }

        return landingGearConfig;
    }

    /**
     * This is a sub-menu for editing the data on already existing vehicles.
     * <p>
     * This is merely a copy of the menuLoop() functions but with different text and different switch cases.
     */
    private static void editVehicleDataMenu() {
        int option = -1;

        while (option != 0) {
            String menu = getMenuOptions(editVehicleDataOptions, "What vehicle data would you like to edit?");

            System.out.println(menu);

            // Get user input
            option = getChoice();

            if (option > 0 && option < editVehicleDataOptions.size()) {
                System.out.printf("Selected option %d. %s%n",
                        option, editVehicleDataOptions.get(option));
            }

            switch (option) {
                case 0 -> System.out.println("Returning to ca.ucalgary.cpsc233w26project.Shell.Main Menu...");
                case 1 -> menuEditVehicleName();
                case 2 -> menuEditVehiclePrice();
                case 3 -> menuEditVehicleHorsepower();
                case 4 -> menuEditVehicleMileage();
                case 5 -> menuEditVehicleManufacturingYear();
                default -> System.out.printf("Option %d not recognized!%n", option);
            }

            if (option != 0) {
                System.out.printf("%nPress Enter to continue... %n");
                scanner.nextLine();
            }
        }
    }

    /**
     * This is a sub-menu for getting info on registered vehicles.
     * <p>
     * This is merely a copy of the menuLoop() functions but with different text and different switch cases.
     */
    private static void getVehicleInfoMenu() {
        int option = -1;

        while (option != 0) {
            String menu = getMenuOptions(outputDataOptions, "What information would you like?");

            System.out.println(menu);

            // Get user input
            option = getChoice();

            if (option > 0 && option < outputDataOptions.size()) {
                System.out.printf("Selected option %d. %s%n",
                        option, outputDataOptions.get(option));
            }

            switch (option) {
                case 0 -> System.out.println("Returning to ca.ucalgary.cpsc233w26project.Shell.Main Menu...");
                case 1 -> displayVehicleInfo();
                case 2 -> displayAllVehicleInfo();
                case 3 -> displayAllVehicleInfoSpecificType();
                case 4 -> displayVehicleCount();
                case 5 -> bottomThreeMileage();
                case 6 -> topThreeHorsepower();
                case 7 -> topThreeExpensive();
                case 8 -> topThreeCheapest();
                case 9 -> topThreeNewest();
                case 10 -> topThreeOldest();
                case 11 -> displayAverageMileage();
                case 12 -> displayAveragePrice();
                case 13 -> compareTwoVehicles();
                default -> System.out.printf("Option %d not recognized!%n", option);
            }

            if (option != 0) {
                System.out.println("Press Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    /**
     * Menu that allows users to save data to a file, or load data from a file.
     * <p>
     * This is merely a copy of the runMenu() functions but with different text and switch cases.
     */
    private static void saveLoadDataMenu() {
        int option = -1;

        while (option != 0) {
            String menu = getMenuOptions(saveLoadDataOptions, "Save/Load Data");

            System.out.println(menu);

            // Get user input
            option = getChoice();

            if (option > 0 && option < saveLoadDataOptions.size()) {
                System.out.printf("Selected option %d. %s%n",
                        option, saveLoadDataOptions.get(option));
            }

            switch (option) {
                case 0 -> System.out.println("Returning to ca.ucalgary.cpsc233w26project.Shell.Main Menu...");
                case 1 -> saveData();
                case 2 -> loadData();
                case 3 -> changeSaveFile();
                default -> System.out.printf("Option %d not recognized!%n", option);
            }

            if (option != 0) {
                System.out.println("Press Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    /**
     * Allows user to save current data into a file.
     */
    private static void saveData(){
        System.out.print("Where will you store the data (Enter 'exit' to cancel)? ");

        String input;
        boolean success = false;

        do {
            input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Save cancelled");
                return; // Exit out of function
            }

            if (input.isEmpty()) {
                System.out.print("Please enter a valid file path: ");
                continue;
            }

            File saveFile = new File(input);

            try {
                // Check if the save file already exits
                if (saveFile.exists()) {
                    System.out.printf("File %s already exists. Overwrite? (y/n): ", saveFile.getName());
                    String overwrite = scanner.nextLine().trim().toLowerCase();

                    if (!overwrite.equals("y")) {
                        System.out.println("Choose a different file path.");
                        continue; // Go back to original prompt
                    }
                } else {
                    // Create the file if it doesn't exist
                    saveFile.createNewFile();
                }

                // Save the data
                Reader.saveFile(saveFile, manager);
                System.out.printf("Current data saved to %s. %n", saveFile.getAbsolutePath());
                success = true;
            } catch (IOException e) {
                System.out.println("Error saving file: " + e.getMessage());
                System.out.print("Please enter a valid file path: ");
            }
        } while(!success);
    }

    /**
     * Allows user to load data from an existing file and add that data to current data.
     */
    private static void loadData(){
        System.out.print("Enter file name to load data from (Enter 'exit' to cancel): ");

        boolean success = false;

        do {
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Save cancelled");
                return; // Exit out of function
            }

            if (input.isEmpty()) {
                System.out.print("Please enter a valid file path: ");
                continue;
            }

            File file = new File(input);

            if (!file.exists()) {
                System.out.print("File does not exist. Enter a valid file path: ");
                continue;
            }

            try {
                System.out.println("Loading data...");
                Reader.readFile(file, manager);

                System.out.println("Data successfully loaded from " + file.getAbsolutePath());
                success = true;
            } catch (Exception e) {
                System.out.println("Error loading data: " + e.getMessage());
                System.out.print("Please enter a valid file path: ");
            }
        } while (!success);
    }

    /**
     * Allows users to wipe all current data and replace that data with data from an existing file.
     */
    private static void changeSaveFile() {
        System.out.print("Enter file name to load data from and replace current data (Enter 'exit' to cancel): ");

        boolean success = false;

        do {
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Save cancelled");
                return; // Exit out of function
            }

            if (input.isEmpty()) {
                System.out.print("Please enter a valid file path: ");
                continue;
            }

            File file = new File(input);

            if (!file.exists()) {
                System.out.print("File does not exist. Enter a valid file path: ");
                continue;
            }

            try {
                // Delete current data
                manager.resetData();

                System.out.println("Loading data...");
                Reader.readFile(file, manager);

                System.out.println("Current data cleared and new data successfully loaded from " + file.getAbsolutePath());
                success = true;
            } catch (Exception e) {
                System.out.println("Error loading data: " + e.getMessage());
                System.out.print("Please enter a valid file path: ");
            }
        } while (!success);
    }

    /**
     * Allows a user to register a new vehicle from the menu
     *
     * @param vehicleType A String representing the type of vehicle being registered (Car/Motorcycle/Truck/Plane)
     */
    private static void menuRegisterNewVehicle(VehicleType vehicleType) {
        String name = getNameInput(false);
        double price = getPriceInput(false);
        int horsepower = getHorsepowerInput(false);
        int mileage = getMileageInput(false);
        int manufacturingYear = getManufacturingYearInput(false);

        Vehicle vehicle = null;

        switch (vehicleType) {
            case CAR -> vehicle = menuRegisterNewCar(name, horsepower, mileage, manufacturingYear, price);
            case MOTORCYCLE -> vehicle = menuRegisterNewMotorcycle(name, horsepower, mileage, manufacturingYear, price);
            case TRUCK -> vehicle = menuRegisterNewTruck(name, horsepower, mileage, manufacturingYear, price);
            case PLANE -> vehicle = menuRegisterNewPlane(name, horsepower, mileage, manufacturingYear, price);
        }
        // Get the last element of an ArrayList of IDs with the same name (last ID is always the newest)
        if (vehicle != null) { manager.addVehicle(vehicle); }
        System.out.printf("%nNew %s has been registered with the name: %s %n", vehicleType, name);
    }

    /**
     * Function to register a new car from the menu
     *
     * @param name the name
     * @param horsepower the horsepower
     * @param mileage the mileage
     * @param manufacturingYear the manufacturing year
     * @param price the price
     * @return The new Car object
     */
    private static Car menuRegisterNewCar(String name, int horsepower, int mileage, int manufacturingYear, double price) {
        BodyStyle bodyStyle = getBodyStyleMenu();
        int numberOfDoors = getUserInputInt("Number of Doors", false);
        int seatingCapacity = getUserInputInt("Seating Capacity",false);
        int trunkCapacity = getUserInputInt("Trunk Capacity (in liters)",false);
        TransmissionType transmissionType = getTransmissionTypeMenu();
        return new Car(name, price, horsepower, mileage, manufacturingYear, bodyStyle, numberOfDoors, seatingCapacity, trunkCapacity, transmissionType);
    }

    /**
     * Function to register a new motorcycle from the menu
     *
     * @param name the name
     * @param horsepower the horsepower
     * @param mileage the mileage
     * @param manufacturingYear the manufacturing year
     * @param price the price
     * @return The new Motorcycle object
     */
    private static Motorcycle menuRegisterNewMotorcycle(String name, int horsepower, int mileage, int manufacturingYear, double price) {
        HandleBarStyle handleBarStyle = getHandleBarStyleMenu();
        int seatHeight = getUserInputInt("Seat Height (in inches)",false);
        int wheelbase = getUserInputInt("Wheelbase (in inches)", false);
        Fairing fairingType = getFairingMenu();
        return new Motorcycle(name, price, horsepower,mileage,manufacturingYear, handleBarStyle, seatHeight, wheelbase, fairingType);
    }

    /**
     * Function to register a new truck from the menu
     *
     * @param name the name
     * @param horsepower the horsepower
     * @param mileage the mileage
     * @param manufacturingYear the manufacturing year
     * @param price the price
     * @return The new Truck object
     */
    private static Truck menuRegisterNewTruck(String name, int horsepower, int mileage, int manufacturingYear, double price) {
        BedSize cargoBedSize = getBedSizeMenu();
        int towingCapacity = getUserInputInt("Towing Capacity (in pounds)",false);
        int payloadCapacity = getUserInputInt("Payload Capacity (in pounds)",false);
        AxleConfiguration axleConfiguration = getAxleConfigurationMenu();
        return new Truck(name, price, horsepower, mileage, manufacturingYear, cargoBedSize, towingCapacity, payloadCapacity, axleConfiguration);
    }

    /**
     * Function to register a new plane from the menu
     *
     * @param name the name
     * @param horsepower the horsepower
     * @param mileage the mileage
     * @param manufacturingYear the manufacturing year
     * @param price the price
     * @return The new Plane object
     */
    private static Plane menuRegisterNewPlane(String name, int horsepower, int mileage, int manufacturingYear, double price) {
        int wingspan = getUserInputInt("Wingspan (in feet)",false);
        int cruisingAltitude = getUserInputInt("Cruising Altitude (in feet)",false);
        int numOfEngines = getUserInputInt("Number of Engines",false);
        int passengerCapacity = getUserInputInt("Passenger Capacity",false);
        LandingGearConfig landingGearConfig = getLandingGearConfigurationMenu();
        return new Plane(name, price, horsepower, mileage, manufacturingYear, wingspan, cruisingAltitude, numOfEngines, passengerCapacity, landingGearConfig);
    }

    /**
     * This allows a user to delete a registered vehicle from the menu
     */
    private static void menuDeleteVehicle() {
        System.out.println("Please enter the vehicle info you would like to delete");
        String name = getNameInput(false);
        int id = getVehicleIDInput();

        if (checkRegisteredVehicle(id, name)) {
            manager.deleteVehicle(id);
            System.out.printf("%nDeleted the vehicle with name %s and vehicle ID of %d ! %n", name, id);
        }
        else {
            System.out.println("No vehicles have been deleted!");
        }
        System.out.println("Returning to ca.ucalgary.cpsc233w26project.Shell.Main Menu...");
    }

    /**
     * This allows a user to edit the name of a registered vehicle from the menu
     */
    private static void menuEditVehicleName() {
        System.out.println("Editing vehicle name");
        int id = getVehicleIDInput();

        if (manager.getVehicle(id) != null) {
            Vehicle vehicle = manager.getVehicle(id);
            String newName = getNameInput(true);

            manager.editVehicleName(vehicle, newName);

            System.out.printf("%nThe vehicle's new name is now %s! %n", newName);
        } else {
            System.out.printf("There is currently no vehicle here with that vehicle %d! %n", id);
            System.out.println("No vehicles have been edited!");
        }
    }

    /**
     * This allows a user to edit the price of a registered vehicle from the menu
     */
    private static void menuEditVehiclePrice() {
        System.out.println("Editing vehicle price");
        int id = getVehicleIDInput();

        if (manager.getVehicle(id) != null) {
            Vehicle vehicle = manager.getVehicle(id);
            double newPrice = getPriceInput(true);

            manager.editVehiclePrice(vehicle, newPrice);

            System.out.printf("%nThe vehicle's new price is now %.2f! %n", newPrice);
        } else {
            System.out.println("There is no vehicle here with that vehicle ID!");
            System.out.println("No vehicles have been edited!");
        }
    }

    /**
     * This allows a user to edit the horsepower of a registered vehicle from the menu
     */
    private static void menuEditVehicleHorsepower() {
        System.out.println("Editing vehicle horsepower");
        int id = getVehicleIDInput();

        if (manager.getVehicle(id) != null) {
            Vehicle vehicle = manager.getVehicle(id);
            int newHorsepower = getHorsepowerInput(true);

            manager.editVehicleHorsepower(vehicle, newHorsepower);

            System.out.printf("%nThe vehicle's new horsepower is now %d! %n", newHorsepower);
        } else {
            System.out.println("There is no vehicle here with that vehicle ID!");
            System.out.println("No vehicles have been edited!");
        }
    }

    /**
     * This allows a user to edit the mileage of a registered vehicle from the menu
     */
    private static void menuEditVehicleMileage() {
        System.out.println("Editing vehicle mileage");
        int id = getVehicleIDInput();

        if (manager.getVehicle(id) != null) {
            Vehicle vehicle = manager.getVehicle(id);
            int newMileage = getMileageInput(true);

            manager.editVehicleMileage(vehicle, newMileage);

            System.out.printf("%nThe vehicle's new horsepower is now %d! %n", newMileage);
        } else {
            System.out.println("There is no vehicle here with that vehicle ID!");
            System.out.println("No vehicles have been edited!");
        }
    }

    /**
     * This allows a user to edit the manufacturing year of a registered vehicle from the menu
     */
    private static void menuEditVehicleManufacturingYear() {
        System.out.println("Editing vehicle manufacturing year");
        int id = getVehicleIDInput();

        if (manager.getVehicle(id) != null) {
            Vehicle vehicle = manager.getVehicle(id);
            int newManufacturingYear = getManufacturingYearInput(true);

            manager.editVehicleManufacturingYear(vehicle, newManufacturingYear);

            System.out.printf("%nThe vehicle's new horsepower is now %d! %n", newManufacturingYear);
        } else {
            System.out.println("There is no vehicle here with that vehicle ID!");
            System.out.println("No vehicles have been edited!");
        }
        System.out.println("Returning to ca.ucalgary.cpsc233w26project.Shell.Main Menu...");
    }

    /**
     * Prompts the user for a vehicle ID int
     * @return The int value the user inputted
     */
    private static int getVehicleIDInput() {
        return getUserInputInt("Vehicle ID", false);
    }

    /**
     * Prompts the user for the name they will assign a vehicle
     *
     * @param editingName A boolean for if the name is being assigned to an already registered vehicle
     * @return The inputted name String
     */
    private static String getNameInput(boolean editingName) {
        return getUserInputString("Name", editingName);
    }

    /**
     * Prompts the user for the vehicle type
     * This will mainly be used when user's need info for vehicles of a specific type
     *
     * @return The inputted type String
     */
    private static String getTypeInput() {
        System.out.print("Enter the vehicle type (Car/Motorcycle/Truck/Plane): ");
        String type;
        do {
            type = scanner.nextLine().trim();
        } while(type.isEmpty());

        return type;
    }

    /**
     * Prompts the user for the horsepower they will assign their vehicle
     *
     * @param editingPrice A boolean for if the price is being assigned to an already registered vehicle
     * @return The inputted price parsed as a double
     */
    private static double getPriceInput(boolean editingPrice) {
        return getUserInputDouble("Price", editingPrice);
    }

    /**
     * Prompts the user for the horsepower they will assign their vehicle
     *
     * @param editingHorsepower A boolean for if the horsepower is being assigned to an already registered vehicle
     * @return The inputted horsepower parsed as an int
     */
    private static int getHorsepowerInput(boolean editingHorsepower) {
        return getUserInputInt("Horsepower", editingHorsepower);
    }

    /**
     * Prompts the user for the horsepower they will assign their vehicle
     *
     * @param editingMileage A boolean for if the mileage is being assigned to an already registered vehicle
     * @return The inputted mileage parsed as an int
     */
    private static int getMileageInput(boolean editingMileage) {
        return getUserInputInt("Mileage", editingMileage);
    }

    /**
     * Prompts the user for the horsepower they will assign their vehicle
     *
     * @param editingManufacturingYear A boolean for if the manufacturing year is being assigned to an already registered vehicle
     * @return The inputted manufacturing year parsed as an int
     */
    private static int getManufacturingYearInput(boolean editingManufacturingYear) {
        return getUserInputInt("Manufacturing Year", editingManufacturingYear);
    }

    /**
     * Display the header design for output
      */
    private static void displayHeader() {
        System.out.println();
        System.out.println();
        System.out.println(VEHICLE_HEADER);
        System.out.println(VEHICLE_SEP);
    }

    /**
     * Displays the information of a requested vehicleID in the proper format
     *
     * @param vehicleID the ID of the vehicle whose information will be displayed
     */
    private static void displayFormattedInfo(int vehicleID) {
        Vehicle vehicle = manager.getVehicle(vehicleID);

        String infoString = vehicle.toString();
        System.out.print(infoString);
    }

    /**
     * Given values of the same type from vehicle 1 and vehicle 2, returns an appropriate equality symbol depending on which value is greater
     *
     * @param vehicleOneValue The value of a specific type for vehicle 1
     * @param vehicleTwoValue The value of a specific type for vehicle 2
     * @return The appropriate equality symbol depending on the values given
     */

    private static String printEqualitySymbol(double vehicleOneValue, double vehicleTwoValue){
        if( vehicleOneValue > vehicleTwoValue) {
            return ">";
        }
        else if (vehicleOneValue < vehicleTwoValue) {
            return "<";
        }
        else {
            return "=";
        }
    }

    /**
     * Combines the header and vehicle information output
     * This displays the info for one vehicle (the one requested by the user)
     */
    private static void displayVehicleInfo(){
        int id = getVehicleIDInput();
        String name = getNameInput(false);

        if (checkRegisteredVehicle(id, name)) {
            displayHeader();
            displayFormattedInfo(id);
        }
    }

    /**
     * Combines the header and vehicle information output
     * This displays the info for all registered vehicles
     */
    private static void displayAllVehicleInfo(){
        displayHeader();

        for(Vehicle vehicle : manager.getVehiclesList()){
            int id = vehicle.getVehicleID();
            displayFormattedInfo(id);
        }
    }

    /**
     * Combines the header and vehicle information output
     * This displays the info for all registered vehicles of a single type (the one requested by the user)
     */
    private static void displayAllVehicleInfoSpecificType() {
        String typeInput = getTypeInput();
        try {
            VehicleType neededType = VehicleType.valueOf(typeInput.toUpperCase());

            boolean found = false;

            for (Vehicle vehicle : manager.getVehiclesList()) {
                if (vehicle.getType() == neededType) {
                    // Print header ONLY the first time
                    if (!found) {
                        displayHeader();
                    }

                    displayFormattedInfo(vehicle.getVehicleID());
                    found = true;
                }
            }

            if (!found) {
                System.out.printf("There is currently no vehicle in this dealership with type %s %n", neededType);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid vehicle type: " + typeInput);
        }
    }

    /**
     * Displays the count of all registered vehicles and the count for each type of vehicle
     */
    private static void displayVehicleCount() {
        System.out.printf("The count of all vehicles is: %d %n", manager.getVehicleCount());
        System.out.printf("The count of cars is: %d %n", manager.getVehicleCountByType(VehicleType.CAR));
        System.out.printf("The count of motorcycles is: %d %n", manager.getVehicleCountByType(VehicleType.MOTORCYCLE));
        System.out.printf("The count of trucks is: %d %n", manager.getVehicleCountByType(VehicleType.TRUCK));
        System.out.printf("The count of planes is: %d %n", manager.getVehicleCountByType(VehicleType.PLANE));
    }

    /**
     * Gets the top three highest mileages registered and outputs all necessary info on all the vehicles with those amounts.
     */
    private static void bottomThreeMileage(){
        // There must at least be three vehicles registered to use this function
        if (manager.getVehicleCount() >= 3) {
            displayHeader();

            ArrayList<Integer> firstThreeIDs = manager.getIDTopOrBottomMileage(3, true);

            for (int id : firstThreeIDs) {
                displayFormattedInfo(id);
            }
        }
        else {
            System.out.println("Not enough vehicles registered to determine top 3 mileages!");
        }
    }

    /**
     * Gets the top three highest horsepowers registered and outputs all necessary info on all the vehicles with those amounts.
     */
    private static void topThreeHorsepower() {
        // There must at least be three vehicles registered to use this function
        if (manager.getVehicleCount() >= 3) {
            displayHeader();

            ArrayList<Integer> firstThreeIDs = manager.getIDTopOrBottomHorsepower(3, true);

            for (int id : firstThreeIDs) {
                displayFormattedInfo(id);
            }
        }
        else {
            System.out.println("Not enough vehicles registered to determine top 3 horsepowers!");
        }
    }

    /**
     * Gets the top three highest prices registered and outputs all necessary info on all the vehicles with those amounts.
     */
    private static void topThreeExpensive(){
        // There must at least be three vehicles registered to use this function
        if (manager.getVehicleCount() >= 3) {
            displayHeader();

            ArrayList<Integer> firstThreeIDs = manager.getIDTopOrBottomPrice(3, true);

            for (int id : firstThreeIDs) {
                displayFormattedInfo(id);
            }
        }
        else {
            System.out.println("Not enough vehicles registered to determine top 3 most expensive!");
        }
    }

    /**
     * Gets the bottom three lowest prices registered and outputs all necessary info on all the vehicles with those amounts.
     */
    private static void topThreeCheapest(){
        // There must at least be three vehicles registered to use this function
        if (manager.getVehicleCount() >= 3) {
            displayHeader();

            ArrayList<Integer> firstThreeIDs = manager.getIDTopOrBottomPrice(3, false);

            for (int id : firstThreeIDs) {
                displayFormattedInfo(id);
            }
        }
        else {
            System.out.println("Not enough vehicles registered to determine top 3 cheapest!");
        }
    }

    /**
     * Gets the top three highest manufacturing years registered and outputs all necessary info on all the vehicles with those amounts.
     */
    private static void topThreeNewest() {
        // There must at least be three vehicles registered to use this function
        if (manager.getVehicleCount() >= 3) {
            displayHeader();

            ArrayList<Integer> firstThreeIDs = manager.getIDTopOrBottomManufacturingYear(3, true);

            for (int id : firstThreeIDs) {
                displayFormattedInfo(id);
            }
        }
        else {
            System.out.println("Not enough vehicles registered to determine top 3 newest!");
        }
    }

    /**
     * Gets the bottom three lowest manufacturing years registered and outputs all necessary info on all the vehicles with those amounts.
     */
    private static void topThreeOldest() {
        // There must at least be three vehicles registered to use this function
        if (manager.getVehicleCount() >= 3) {
            displayHeader();

            ArrayList<Integer> firstThreeIDs = manager.getIDTopOrBottomManufacturingYear(3, false);

            for (int id : firstThreeIDs) {
                displayFormattedInfo(id);
            }
        }
        else {
            System.out.println("Not enough vehicles registered to determine top 3 oldest!");
        }
    }

    /**
     * Displays the mean average mileage of all registered vehicles
     */
    private static void displayAverageMileage(){
        double averageMileage = manager.getAverageMileage();
        System.out.printf("%nThe average mileage is: %f %n", averageMileage);
    }

    /**
     * Displays the mean average price of all registered vehicles
     */
    private static void displayAveragePrice(){
        double averagePrice = manager.getAveragePrice();

        String formattedPrice = String.format("%.2f", averagePrice);
        System.out.printf("%nThe average price is: %s %n", formattedPrice);
    }

    /**
     * Prompts the user for the vehicleID's of the vehicles they want comparisons of
     * @param vehicleNumber Int representing when the vehicle's info will be displayed (first or second vehicle in comparison)
     * @return The int value of the user's input
     */
    private static int getVehicleIDForCompare(int vehicleNumber){
        int value = -1;

        while (value <= 0) {
            System.out.printf("Enter the vehicle ID of vehicle %d: ", vehicleNumber);

            String input = scanner.nextLine().trim();

            try {
                value = Integer.parseInt(input);
                if (value <= 0) {
                    System.out.printf("%d must be greater than 0!%n", vehicleNumber);
                }

            } catch (NumberFormatException e) {
                System.out.printf("%nNot a valid integer! %n");
            }
        }
        return value;
    }

    /**
     * Displays/Compares the statistics of two vehicles chosen by the user
     */
    private static void compareTwoVehicles(){
        if (manager.getVehicleCount() > 1) {
            int vehicleOneId = getVehicleIDForCompare(1);
            int vehicleTwoId = getVehicleIDForCompare(2);

            Vehicle vehicleOne = manager.getVehicle(vehicleOneId);
            Vehicle vehicleTwo = manager.getVehicle(vehicleTwoId);

            System.out.println();
            System.out.println();
            System.out.println(VEHICLE_HEADER_COMPARE);
            System.out.println(VEHICLE_SEP_COMPARE);

            System.out.printf(VEHICLE_FORMAT_COMPARE, "ID", "|", vehicleOneId, " ", vehicleTwoId); //ID
            System.out.println(VEHICLE_SEP_COMPARE);
            System.out.printf(VEHICLE_FORMAT_COMPARE, "Type", "|", vehicleOne.getType(), " ", vehicleTwo.getType());
            System.out.println(VEHICLE_SEP_COMPARE);
            System.out.printf(VEHICLE_FORMAT_COMPARE, "Name", "|", vehicleOne.getName(), " ", vehicleTwo.getName());
            System.out.println(VEHICLE_SEP_COMPARE);
            System.out.printf(VEHICLE_FORMAT_COMPARE, "Mileage", "|", vehicleOne.getMileage(), printEqualitySymbol(vehicleOne.getMileage(), vehicleTwo.getMileage()), vehicleTwo.getMileage());
            System.out.println(VEHICLE_SEP_COMPARE);
            System.out.printf(VEHICLE_FORMAT_COMPARE, "Horsepower", "|", vehicleOne.getHorsepower(), printEqualitySymbol(vehicleOne.getHorsepower(), vehicleTwo.getHorsepower()), vehicleTwo.getHorsepower());
            System.out.println(VEHICLE_SEP_COMPARE);
            System.out.printf(VEHICLE_FORMAT_COMPARE, "Manufacturing Year", "|", vehicleOne.getManufacturingYear(), printEqualitySymbol(vehicleTwo.getManufacturingYear(), vehicleTwo.getManufacturingYear()), vehicleTwo.getManufacturingYear());
            System.out.println(VEHICLE_SEP_COMPARE);
            System.out.printf(VEHICLE_FORMAT_COMPARE, "Price", "|", vehicleOne.getPrice(), printEqualitySymbol(vehicleOne.getPrice(), vehicleTwo.getPrice()), vehicleTwo.getPrice());
            System.out.println(VEHICLE_SEP_COMPARE);
        }
        else {
            System.out.printf("%nNot enough vehicles registered to compare! Only %d vehicles registered currently %n", manager.getVehicleCount());
        }
    }
}

