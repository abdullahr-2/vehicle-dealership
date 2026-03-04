import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;
import java.util.List;

public class Menu {
    private static final Scanner scanner = new Scanner(System.in);

    // ArrayList containing all menu options available to user
    private static final ArrayList<String> initialOptions = new ArrayList<>();
    private static final ArrayList<String> addVehicleOptions = new ArrayList<>();
    private static final ArrayList<String> editVehicleDataOptions = new ArrayList<>();
    private static final ArrayList<String> outputDataOptions = new ArrayList<>();


    // Initialize options into ArrayLists
    static {

        initialOptions.add("Exit");
        initialOptions.add("Add a new Vehicle");
        initialOptions.add("Edit Vehicle data");
        initialOptions.add("Delete a Vehicle");
        initialOptions.add("Get vehicle information from currently registered vehicles");

        addVehicleOptions.add("Return to main menu");
        addVehicleOptions.add("Add a new Car");
        addVehicleOptions.add("Add a new Motorcycle");
        addVehicleOptions.add("Add a new Truck");
        addVehicleOptions.add("Add a new Plane");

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
        outputDataOptions.add("List Top 3 Vehicles (by mileage)");
        outputDataOptions.add("List Top 3 Vehicles (by horsepower)");
        outputDataOptions.add("List Top 3 Vehicles of a specific type (by mileage)");
        outputDataOptions.add("List Top 3 Vehicles of a specific type (by horsepower)");
        outputDataOptions.add("List Top 3 most expensive Vehicles");
        outputDataOptions.add("List Top 3 cheapest Vehicles");
        outputDataOptions.add("List Top 3 newest Vehicles");
        outputDataOptions.add("List Top 3 oldest Vehicles");
        outputDataOptions.add("List Top 3 best Vehicles all around");
        outputDataOptions.add("Get average mileage of all Vehicles");
        outputDataOptions.add("Get average price of all Vehicles");
        outputDataOptions.add("Compare statistics of two Vehicles");
    }

    // Constants for displaying output
    private static final String VEHICLE_FORMAT = "%-10s %-8s %-12s %-12s %-10s %-14s %-20s %n";
    private static final String VEHICLE_HEADER = String.format(VEHICLE_FORMAT, "ID", "NAME", "TYPE", "PRICE", "MILEAGE", "HORSEPOWER", "MANUFACTURING YEAR");
    private static String VEHICLE_SEP = "";
    static{
        for (int i = 0; i < VEHICLE_HEADER.length(); i++){
            VEHICLE_SEP += "-";
        }
    }

    public static final int INDEX_NAME = 0;
    public static final int INDEX_TYPE = 1;
    public static final int INDEX_PRICE = 2;
    public static final int INDEX_MILEAGE = 3;
    public static final int INDEX_HORSEPOWER = 4;
    public static final int INDEX_MANUFACTURING_YEAR = 5;

    /**
     * This function is what runs the menuLoop() function and is called from Main.java
     */
    public static void runMenu() {
        menuLoop(initialOptions, "Welcome to the vehicle dealership! What would you like to do?");

        // Run when menu loop is done
        System.out.println("Thanks for visiting the vehicle dealership!");
    }

    /**
     * Creates and returns a formatted menu message
     * Note: This function's design is based off the one given in the example video by Dr. Hudson,
     *       however we have turned that design into a function for better flexibility and reusability
     *
     * @param options: an ArrayList of Strings containing the menu options (cannot be null)
     * @param header: a String that gives context to the user, printed before the menu options
     * @return a menu message with a header and numbered menu options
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
     * @return a choice string which corresponds to an option number given by the menu
     */
    private static String getChoice() {
        String choice = "";
        do {
            try {
                String tempString = scanner.nextLine().trim();
                int tempInt = Integer.parseInt(tempString);
                choice = tempString;
            }
            catch (NumberFormatException e){
                System.out.println("Not a number!");
                System.out.print("Try again: ");
            }
        } while (choice.isEmpty());
        return choice;
    }

    /**
     * Gets input string from user and parses it into an integer
     * Also handles errors in input
     *
     * @param quantityName: a String representing the quantity name of which we are asking an integer for
     * @param editingInt: a boolean for if the quantity is being assigned to an already registered vehicle
     * @return the input string parsed as an integer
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
                System.out.println("Not a valid integer!");
            }
        }

        return value;
    }

    /**
     * Gets input string from user and parses it into a double
     * Also handles errors in input
     *
     * @param quantityName: a String representing the quantity name of which we are asking a double for
     * @param editingDouble: a boolean for if the quantity is being assigned to an already registered vehicle
     * @return the input string parsed as a double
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
                System.out.println("Not a valid number!");
            }
        }

        return value;
    }

    /**
     * Given an inputted ID and name, checks if there exists such a vehicle in the data structures of Data.java
     *
     * @param id: an inputted int representing a vehicle's registered ID
     * @param name: an inputted String which is the vehicle's registered name
     * @return true if there exists a vehicle with the inputted name and ID in Data.java, false otherwise
     */
    private static boolean checkRegisteredVehicle(int id, String name) {
        ArrayList<Integer> registeredIDs = Data.getIDsFromName(name);
        for (Integer registeredID : registeredIDs) {
            if (registeredID == id) {
                return true;
            }
        }

        System.out.printf("%nThere is no vehicle under the name %s and vehicle ID of %d registered at this dealership! %n", name, id);
        return false;
    }

    /**
     * This function runs the menu display
     * Note: This function's design is based off the one given in the example video by Dr. Hudson
     *
     * @param optionsList: an ArrayList of Strings containing the menu options (cannot be null)
     * @param header: a String that gives context to the user, printed before the menu options
     */
    private static void menuLoop(ArrayList<String> optionsList, String header) {
        int option = -1;

        // Option 0 is always exit
        while (option != 0) {
            String optMessage = getMenuOptions(optionsList, header);
            System.out.println(optMessage);

            // Get user input
            String choice = getChoice();
            option = Integer.parseInt(choice);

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
                default -> System.out.printf("Option %d not recognized!%n", option);
            }

            if (option != 0) {
                System.out.println("Press Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    /**
     * This is a sub-menu for adding new vehicles
     * This is merely a copy of the runMenu() functions but with different text and switch cases
     *
     * When you choose a valid option that is not 0, it will run the registerNewVehicle(vehicleType) function where the vehicleType is a String corresponding the chosen option
     */
    private static void addNewVehicleMenu() {
        int option = -1;

        while (option != 0) {
            String menu = getMenuOptions(addVehicleOptions, "What kind of vehicle would you like to add?");

            System.out.println(menu);

            // Get user input
            String choice = getChoice();
            option = Integer.parseInt(choice);

            switch (option) {
                case 0 -> System.out.println("Returning to Main Menu...");
                case 1 -> registerNewVehicle("Car");
                case 2 -> registerNewVehicle("Motorcycle");
                case 3 -> registerNewVehicle("Truck");
                case 4 -> registerNewVehicle("Plane");
                default -> System.out.printf("Option %d not recognized!%n", option);
            }

            if (option != 0) {
                System.out.println("Press Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    /**
     * This is a sub-menu for editing the data on already existing vehicles
     * This is merely a copy of the menuLoop() functions but with different text and different switch cases
     */
    private static void editVehicleDataMenu() {
        int option = -1;

        while (option != 0) {
            String menu = getMenuOptions(editVehicleDataOptions, "What vehicle data would you like to edit?");

            System.out.println(menu);

            // Get user input
            String choice = getChoice();
            option = Integer.parseInt(choice);

            switch (option) {
                case 0 -> System.out.println("Returning to Main Menu...");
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
     * This is a sub-menu for getting info on registered vehicles
     * This is merely a copy of the menuLoop() functions but with different text and different switch cases
     */
    private static void getVehicleInfoMenu() {
        int option = -1;

        while (option != 0) {
            String menu = getMenuOptions(outputDataOptions, "What information would you like?");

            System.out.println(menu);

            // Get user input
            String choice = scanner.nextLine();
            option = Integer.parseInt(choice);

            switch (option) {
                case 0 -> System.out.println("Returning to Main Menu...");
                case 1 -> displayVehicleInfo();
                case 2 -> displayAllVehicleInfo();
                case 3 -> displayAllVehicleInfoSpecificType();
                case 4 -> displayVehicleCount();
                case 5 -> topThreeMileageGeneral();
                case 6 -> topThreeHorsepowerGeneral();
                case 7 -> System.out.println("7"); // Specific
                case 8 -> System.out.println("8"); // Specific
                case 9 -> topThreeExpensive();
                case 10 -> topThreeCheapest();
                case 11 -> System.out.println("11"); //Top Three Newest
                case 12 -> topThreeOldest();
                case 13 -> System.out.println("13"); //Top Three Best
                case 14 -> displayAverageMileage();
                case 15 -> displayAveragePrice();
                case 16 -> compare();
                default -> System.out.printf("Option %d not recognized!%n", option);
            }

            if (option != 0) {
                System.out.println("Press Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    /**
     * Allows a user to register a new vehicle (add its info to Data.java) from the menu
     *
     * @param vehicleType: a String representing the type of vehicle being registered (Car/Motorcycle/Truck/Plane)
     */
    private static void registerNewVehicle(String vehicleType) {
        String name = getNameInput(false);
        int horsepower = getHorsepowerInput(false);
        int mileage = getMileageInput(false);
        int manufacturingYear = getManufacturingYearInput(false);
        double price = getPriceInput(false);
        Data.addVehicle(vehicleType, name, price, horsepower, mileage, manufacturingYear);

        // Get the last element of an ArrayList of IDs with the same name (last ID is always the newest)
        int vehicleID = Data.getIDsFromName(name).getLast();

        System.out.printf("%nNew %s has been registered with the name: %s %n", vehicleType, name);
    }

    /**
     * This allows a user to delete a registered vehicle from the menu
     */
    private static void menuDeleteVehicle() {
        System.out.println("Please enter the vehicle info you would like to delete");
        String name = getNameInput(false);
        int id = getVehicleIDInput();
        if (checkRegisteredVehicle(id, name)) {
            Data.deleteVehicle(id);
            System.out.printf("%nDeleted the vehicle with name %s and vehicle ID of %d ! %n", name, id);
        }
        else {
            System.out.println("No vehicles have been deleted!");
        }
        System.out.println("Returning to Main Menu...");
    }

    private static void menuEditVehicleName() {
        System.out.println("Editing vehicle name");
        int id = getVehicleIDInput();
        if (Data.getAllVehicleIDs().contains(id)) {
            String newName = getNameInput(true);
            Data.editVehicleName(id, newName);
            System.out.printf("%nThe vehicle's new name is now %s! %n", newName);
        }
        else {
            System.out.printf("There is currently no vehicle here with that vehicle %d! %n", id);
            System.out.println("No vehicles have been edited!");
        }
    }

    private static void menuEditVehiclePrice() {
        System.out.println("Editing vehicle price");
        int id = getVehicleIDInput();
        if (Data.getAllVehicleIDs().contains(id)) {
            double newPrice = getPriceInput(true);
            Data.editVehiclePrice(id, newPrice);
            System.out.printf("%nThe vehicle's new price is now %.2f! %n", newPrice);
        }
        else {
            System.out.println("There is no vehicle here with that vehicle ID!");
            System.out.println("No vehicles have been edited!");
        }
    }

    private static void menuEditVehicleHorsepower() {
        System.out.println("Editing vehicle horsepower");
        int id = getVehicleIDInput();
        if (Data.getAllVehicleIDs().contains(id)) {
            int newHorsepower = getHorsepowerInput(true);
            Data.editVehicleHorsepower(id, newHorsepower);
            System.out.printf("%nThe vehicle's new horsepower is now %d! %n", newHorsepower);
        }
        else {
            System.out.println("There is no vehicle here with that vehicle ID!");
            System.out.println("No vehicles have been edited!");
        }
    }

    private static void menuEditVehicleMileage() {
        System.out.println("Editing vehicle mileage");
        int id = getVehicleIDInput();
        if (Data.getAllVehicleIDs().contains(id)) {
            int newMileage = getMileageInput(true);
            Data.editVehicleMileage(id, newMileage);
            System.out.printf("%nThe vehicle's new horsepower is now %d! %n", newMileage);
        }
        else {
            System.out.println("There is no vehicle here with that vehicle ID!");
            System.out.println("No vehicles have been edited!");
        }
    }

    private static void menuEditVehicleManufacturingYear() {
        System.out.println("Editing vehicle manufacturing year");
        int id = getVehicleIDInput();
        if (Data.getAllVehicleIDs().contains(id)) {
            int newManufacturingYear = getManufacturingYearInput(true);
            Data.editVehicleManufacturingYear(id, newManufacturingYear);
            System.out.printf("%nThe vehicle's new horsepower is now %d! %n", newManufacturingYear);
        }
        else {
            System.out.println("There is no vehicle here with that vehicle ID!");
            System.out.println("No vehicles have been edited!");
        }
        System.out.println("Returning to Main Menu...");
    }

    private static int getVehicleIDInput() {
        return getUserInputInt("Vehicle ID", false);
    }

    /**
     * Prompts the user for the name they will give assign vehicle
     *
     * @param editingName: a boolean for if the name is being assigned to an already registered vehicle
     * @return the inputted name String
     */
    private static String getNameInput(boolean editingName) {
        if (editingName) { System.out.print("Enter the vehicle's new name: "); }
        else { System.out.print("Enter the vehicle's name: "); }
        String name;
        do {
            name = scanner.nextLine().trim();
        } while(name.isEmpty());

        return name;
    }

    /**
     * Prompts the user for the vehicle type
     * This will mainly be used when user's need info for vehicles of a specific type
     *
     * @return the inputted type String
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
     * @param editingPrice: a boolean for if the price is being assigned to an already registered vehicle
     * @return the inputted price parsed as a double
     */
    private static double getPriceInput(boolean editingPrice) {
        return getUserInputDouble("Price", editingPrice);
    }

    /**
     * Prompts the user for the horsepower they will assign their vehicle
     *
     * @param editingHorsepower: a boolean for if the horsepower is being assigned to an already registered vehicle
     * @return the inputted horsepower parsed as an int
     */
    private static int getHorsepowerInput(boolean editingHorsepower) {
        return getUserInputInt("Horsepower", editingHorsepower);
    }

    /**
     * Prompts the user for the horsepower they will assign their vehicle
     *
     * @param editingMileage: a boolean for if the mileage is being assigned to an already registered vehicle
     * @return the inputted mileage parsed as an int
     */
    private static int getMileageInput(boolean editingMileage) {
        return getUserInputInt("Mileage", editingMileage);
    }

    /**
     * Prompts the user for the horsepower they will assign their vehicle
     *
     * @param editingManufacturingYear: a boolean for if the manufacturing year is being assigned to an already registered vehicle
     * @return the inputted manufacturing year parsed as an int
     */
    private static int getManufacturingYearInput(boolean editingManufacturingYear) {
        return getUserInputInt("Manufacturing Year", editingManufacturingYear);
    }

    /**
     * Display the header design for output
      */
    private static void displayHeader() {
        System.out.println(VEHICLE_HEADER);
        System.out.println(VEHICLE_SEP);
    }

    /**
     * Displays the information of a requested vehicleID in the proper format
     * @param vehicleID: the ID of the vehicle whose information will be displayed
     *
     */
    private static void displayFormattedInfo(int vehicleID) {
        String[] info = Data.getVehiclesInfo(vehicleID);
        System.out.printf(VEHICLE_FORMAT, vehicleID, info[INDEX_NAME], info[INDEX_TYPE], info[INDEX_PRICE], info[INDEX_MILEAGE], info[INDEX_HORSEPOWER], info[INDEX_MANUFACTURING_YEAR]);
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

        for(Integer id: Data.getAllVehicleIDs()){
            displayFormattedInfo(id);
        }
    }

    /**
     * Combines the header and vehicle information output
     * This displays the info for all registered vehicles of a single type (the one requested by the user)
     */
    private static void displayAllVehicleInfoSpecificType() {
        String neededType = getTypeInput();

        // First check if the vehicle type is even registered
        if (Data.getTypesMap().containsValue(neededType)) {
            displayHeader();

            for (Integer id : Data.getTypesMap().keySet()) {
                if (Data.getTypesMap().get(id).equals(neededType)) {
                    displayFormattedInfo(id);
                }
            }
        }
        else {
            System.out.printf("There is no vehicle in this dealership with type %s %n", neededType);
        }
    }

    /**
     * Displays the count of all registered vehicles and the count for each type of vehicle
     */
    private static void displayVehicleCount() {
        System.out.printf("The count of all vehicles is: %d %n", Data.getGeneralVehicleCount());
        System.out.printf("The count of cars is: %d %n", Data.getVehicleCountByType("Car"));
        System.out.printf("The count of motorcycles is: %d %n", Data.getVehicleCountByType("Motorcycle"));
        System.out.printf("The count of trucks is: %d %n", Data.getVehicleCountByType("Truck"));
        System.out.printf("The count of planes is: %d %n", Data.getVehicleCountByType("Plane"));
    }


    /*
List top 3 Vehicles for a specific Vehicle (by mileage)
List top 3 Vehicles for a specific Vehicle (by horsepower)
List top 3 Vehicles in general (by mileage)
List top 3 Vehicles in general (by horsepower)
List top 3 most expensive Vehicles
List top 3 cheapest Vehicles
List top 3 newest Vehicles
List top 3 oldest Vehicles
List top 3 best Vehicles (based on Cost, mileage, type, and horsepower, manufacturing year)
Get average mileage of all Vehicles
Get average price of all Vehicles
Compare statistics of two Vehicles

     */

    public static void topThreeMileageGeneral(){
        displayHeader();
        ArrayList <Integer> topThreeMileage = (ArrayList<Integer>) Data.getTopThree((ArrayList<Integer>) Data.getMileagesMap().values());
        //Need to wrok on this, not working really.
        for(Integer id : Data.getAllVehicleIDs()){
            if(topThreeMileage.contains(Data.getMileagesMap().get(id))) { //compares a single mileage to the top there mileage. If it is included in the list it will print.
                displayFormattedInfo(id);
            }
        }
    }
    private static void topThreeHorsepowerGeneral() {
        displayHeader();

        ArrayList<Integer> allHorsepower = new ArrayList<>();
        for (Integer value : Data.getHorsepowersMap().values()) {
            if (!allHorsepower.contains(value)) {
                allHorsepower.add(value);
            }
        }
        allHorsepower.sort(Collections.reverseOrder());
        List<Integer> firstThree = allHorsepower.subList(0, 3);

        for (Integer id : Data.getAllVehicleIDs()) {
            String[] info = Data.getVehiclesInfo(id);
            assert info != null;
            if (!firstThree.contains(Integer.parseInt(info[INDEX_HORSEPOWER]))) {
                displayFormattedInfo(id);
            }
        }
    }
    private static void topThreeExpensive(){
        //Same Idea but with costs included
        displayHeader();
        ArrayList<Double> allPrices = new ArrayList<>();
        for (Double value : Data.getPricesMap().values()) {
            if (!allPrices.contains(value)) {
                allPrices.add(value);
            }
        }
        allPrices.sort(Collections.reverseOrder());
        List<Double> firstThree = allPrices.subList(0, 3);

        for (Integer ID : Data.getAllVehicleIDs()) {
            String[] info = Data.getVehiclesInfo(ID);
            if (!firstThree.contains(Double.parseDouble(info[INDEX_PRICE]))) {
                displayFormattedInfo(ID);
            }
        }
    }
    public static void topThreeCheapest(){
        displayHeader();
        ArrayList<Double> allPrices = new ArrayList<>();
        for (Double value : Data.getPricesMap().values()) {
            if (!allPrices.contains(value)) {
                allPrices.add(value);
            }
        }
        Collections.sort(allPrices);
        List<Double> firstThree = allPrices.subList(0, 3);

        for (Integer ID : Data.getAllVehicleIDs()) {
            String[] info = Data.getVehiclesInfo(ID);
            if (!firstThree.contains(Double.parseDouble(info[INDEX_PRICE]))) {
                displayFormattedInfo(ID);
            }
        }
    }
    public static void topThreeOldest() {
        displayHeader();
        ArrayList<Integer> threeMileage = (ArrayList<Integer>) Data.getBottomThree((ArrayList<Integer>) Data.getManufacturingYearsMap().values());

        for (Integer id : Data.getAllVehicleIDs()) {
            if (threeMileage.contains(Data.getVehicleManufacturingYearFromID(id))) {
                displayFormattedInfo(id);
                //iterate through keys, and get milage. Maybe create a function for this. sort, and print highest three.
                //Maybe do a new header for that.

            }
        }
    }
    private static final String VEHICLE_FORMAT_CUSTOM = "%-20s %-2s %-12s %-2s %-12s %n";
    private static final String VEHICLE_HEADER_CUSTOM = String.format(VEHICLE_FORMAT_CUSTOM, "                  ", " ", "VEHICLE 1", " ", "VEHICLE 2");
    static{
        for (int i = 0; i < VEHICLE_HEADER_CUSTOM.length(); i++){
            VEHICLE_SEP += "-";
        }
    }

    public static void topThreeBest(String[] args){
        // A bit more complicated. Gonna have to create a Scale for each. get the cheapes, best, horse power, best milage, and newest.
    }

    /**
     * Displays the mean average mileage of all registered vehicles
     */
    private static void displayAverageMileage(){
        ArrayList<Integer> intMileagesList = new ArrayList<>(Data.getMileagesMap().values());
        ArrayList<Double> doubleMileagesList = new ArrayList<>();
        for (int num : intMileagesList) {
            doubleMileagesList.add((double) num);
        }

        double averageMileage = Data.getAverage(doubleMileagesList);
        System.out.printf("%nThe average mileage is: %f %n", averageMileage);
    }

    /**
     * Displays the mean average price of all registered vehicles
     */
    private static void displayAveragePrice(){
        ArrayList<Double> pricesList = new ArrayList<>(Data.getPricesMap().values());
        double averagePrice = Data.getAverage(pricesList);

        String formattedPrice = String.format("%.2f", averagePrice);
        System.out.printf("%nThe average price is: %s %n", formattedPrice);
    }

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
                System.out.println("Not a valid integer!");
            }
        }

        return value;
    }
    public static void compareTwoVehicles(){
        int vehicleOneId = getVehicleIDForCompare(1);
        int vehicleTwoId = getVehicleIDForCompare(2);

        String[] vehicleOneInfo = Data.getVehiclesInfo(vehicleOneId);
        String[] vehicleTwoInfo = Data.getVehiclesInfo(vehicleTwoId);

        System.out.println(VEHICLE_HEADER_COMPARE);
        System.out.println(VEHICLE_SEP);

        System.out.printf(VEHICLE_FORMAT_COMPARE, "ID", "|", vehicleOneId, "|", vehicleTwoId); //ID
        System.out.printf(VEHICLE_FORMAT_COMPARE, "Name", "|", vehicleOneInfo[INDEX_NAME], "|", vehicleTwoInfo[INDEX_NAME]);
        System.out.printf(VEHICLE_FORMAT_COMPARE, "Type", "|", vehicleOneInfo[INDEX_TYPE], "|", vehicleTwoInfo[INDEX_TYPE]);
        System.out.printf(VEHICLE_FORMAT_COMPARE, "Mileage", "|", vehicleOneInfo[INDEX_MILEAGE], "|", vehicleTwoInfo[INDEX_MILEAGE]);
        System.out.printf(VEHICLE_FORMAT_COMPARE, "Horsepower", "|", vehicleOneInfo[INDEX_HORSEPOWER], "|", vehicleTwoInfo[INDEX_HORSEPOWER]);
        System.out.printf(VEHICLE_FORMAT_COMPARE, "Manufacturing Year", "|", vehicleOneInfo[INDEX_MANUFACTURING_YEAR], "|", vehicleTwoInfo[INDEX_MANUFACTURING_YEAR]);
        System.out.printf(VEHICLE_FORMAT_COMPARE, "Price", "|", vehicleOneInfo[INDEX_PRICE], "|", vehicleTwoInfo[INDEX_PRICE]);

    }
}
