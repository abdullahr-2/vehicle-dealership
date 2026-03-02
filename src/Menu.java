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
    private static ArrayList<String> options;
    private static String header;

    // Initialize options into ArrayLists
    static {

        initialOptions.add("Exit");
        initialOptions.add("Add a new Vehicle");
        initialOptions.add("Edit Vehicle data");
        initialOptions.add("Delete a Vehicle");
        initialOptions.add("Get vehicle info from current data");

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
        outputDataOptions.add("Display all Vehicles");
        outputDataOptions.add("Display all Vehicles of a specific type");
        outputDataOptions.add("List Top 3 Vehicles of a specific type (by mileage)");
        outputDataOptions.add("List Top 3 Vehicles of a specific type (by horsepower)");
        outputDataOptions.add("List Top 3 Vehicles (by mileage)");
        outputDataOptions.add("List Top 3 Vehicles (by horsepower)");
        outputDataOptions.add("List Top 3 most expensive Vehicles");
        outputDataOptions.add("List Top 3 cheapest Vehicles");
        outputDataOptions.add("List Top 3 newest Vehicles");
        outputDataOptions.add("List Top 3 oldest Vehicles");
        outputDataOptions.add("List Top 3 best Vehicles all around");
        outputDataOptions.add("Get average mileage of all Vehicles");
        outputDataOptions.add("Get average price of all Vehicles");
        outputDataOptions.add("Compare statistics of two Vehicles");
    }

    // Function that allows the menu to display when run from Main.java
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
     * Gets input string from user and parses  it into an integer
     * Also handles errors in input
     *
     * @param quantityName: a String representing the quantity name of which we are asking an integer for
     * @return the input string parsed as an integer
     */
    private static int getInputInt(String quantityName) {
        int value = -1;

        while (value <= 0) {
            System.out.printf("Enter the vehicle's %s: ", quantityName);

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
     * @return the input string parsed as a double
     */
    private static double getInputDouble(String quantityName) {
        double value = -1;

        while (value <= 0) {
            System.out.printf("Enter the vehicle's %s: ", quantityName);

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
                case 3 -> deleteVehicle();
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
     * When you choose a valid option that is not 0, it will run the createNewVehicle(vehicleType) function where the vehicleType is a String corresponding the chosen option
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
                case 1 -> createNewVehicle("Car");
                case 2 -> createNewVehicle("Motorcycle");
                case 3 -> createNewVehicle("Truck");
                case 4 -> createNewVehicle("Plane");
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
     * This is merely a copy of the runMenu() functions but with different text and switch cases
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
                case 1 -> editVehicleName();
                case 2 -> editVehiclePrice();
                case 3 -> editVehicleHorsepower();
                case 4 -> editVehicleMileage();
                case 5 -> editVehicleManufacturingYear();
                default -> System.out.printf("Option %d not recognized!%n", option);
            }

            if (option != 0) {
                System.out.println("Press Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    // This allows a user to delete an existing vehicle
    private static void deleteVehicle() {
        System.out.println("Chose delete vehicle.");
    }

    /**
     * This is a sub-menu for getting vehicle info
     * This is merely a copy of the runMenu() functions but with different text and switch cases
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
                case 1 -> {
                    System.out.println("1");
                    displayAll();
                }
                case 2 -> System.out.println("2");
                case 3 -> System.out.println("3");
                case 4 -> System.out.println("4");
                case 5 -> System.out.println("5");
                case 6 -> System.out.println("6");
                case 7 -> System.out.println("7");
                case 8 -> System.out.println("8");
                case 9 -> System.out.println("9");
                case 10 -> System.out.println("10");
                case 11 -> System.out.println("11");
                case 12 -> System.out.println("12");
                case 13 -> System.out.println("13");
                case 14 -> System.out.println("14");
                default -> System.out.printf("Option %d not recognized!%n", option);
            }

            if (option != 0) {
                System.out.println("Press Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    private static void createNewVehicle(String vehicleType) {
        boolean success = false;
        do {
            String name = getName();
            int horsepower = getHorsepower();
            int mileage = getMileage();
            int manufacturingYear = getManufacturingYear();
            double price = getPrice();
            // success = Data.storeNewVehicle(vehicleType, name, horsepower, mileage, manufacturingYear, price);
            success = true;
        } while (!success);
    }

    private static void editVehicleName() {
        System.out.println("Editing vehicle name");
        getName();
    }

    private static void editVehiclePrice() {
        System.out.println("Editing vehicle price");
        getPrice();
    }

    private static void editVehicleHorsepower() {
        System.out.println("Editing vehicle horsepower");
        getHorsepower();
    }

    private static void editVehicleMileage() {
        System.out.println("Editing vehicle mileage");
        getMileage();
    }

    private static void editVehicleManufacturingYear() {
        System.out.println("Editing vehicle manufacturing year");
        getManufacturingYear();
    }

    private static String getName() {
        System.out.print("Enter the vehicle's name: ");
        String name;
        do {
            name = scanner.nextLine().trim();
        } while(name.isEmpty());

        return name;
    }

    private static int getHorsepower() {
        return getInputInt("Horsepower");
    }

    private static int getMileage() {
        return getInputInt("Mileage");
    }

    private static int getManufacturingYear() {
        return getInputInt("Manufacturing Year");
    }

    private static double getPrice() {
        return getInputDouble("Price");
    }


    /*
    Display all Vehicles
Display all Vehicles of a specific type
*/
    private static final String VEHICLE_FORMAT= "%-2s, %-4s %-8s %-20s %-8s %-8s %-9s%n";
    private static final String VEHICLE_HEADER= String.format(VEHICLE_FORMAT, "ID", "NAME", "TYPE","MANUFACTURING YEAR", "MILLAGE", "HORSEPOWER", "PRICE");
    private static String VEHICLE_SEP = "";
    static{
        for (int i = 0; i < VEHICLE_HEADER.length(); i++){
            VEHICLE_SEP += "-";
        }
    }

    public static final int INDEX_NAME=0;
    public static final int INDEX_TYPE=1;
    public static final int INDEX_HORSEPOWER=4;
    public static final int INDEX_MILEAGE=3;
    public static final int INDEX_MANUFACTURING_YEAR=2;
    public static final int INDEX_PRICE=5;

    public static String[] getAllVehicles(int ID){
        String type=Data.vehicleTypes.get(ID);
        String name=Data.vehicleNames.get(ID);
        String price=String.valueOf(Data.vehiclePrices.get(ID));
        String horsepower = String.valueOf(Data.vehicleHorsepowers.get(ID));
        String mileage = String.valueOf(Data.vehicleMileages.get(ID));
        String manufacturingYear = String.valueOf(Data.vehicleManufacturingYears.get(ID));
        return new String[]{type, name,price,horsepower,mileage,manufacturingYear};
    }

//    private static void

    public static void displayAll(){
        displayHeader();
        for(Integer ID: Data.vehicleIDs){
            String[] info=getAllVehicles(ID);
            display(info,ID);
        }
    }
    public static void display(String [] info, int ID){
        System.out.printf(VEHICLE_FORMAT,ID, info[INDEX_NAME], info[INDEX_TYPE], info[INDEX_MANUFACTURING_YEAR], info[INDEX_MILEAGE], info[INDEX_HORSEPOWER],info[INDEX_PRICE]);

    }
    private static void displayHeader(){
        System.out.println(VEHICLE_HEADER);
        System.out.println(VEHICLE_SEP);
    }

    public static void displayAllSpecific(String[] args, String neededType) {
        displayHeader();
        for(Integer ID: Data.vehicleIDs){
            String[] info=getAllVehicles(ID);
            if(info[INDEX_TYPE].equals(neededType)){
                display(info, ID);
            }
        }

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

    public static void topThreeMileageSpecific(String[] args, String neededType){
        displayHeader();
        ArrayList<Integer> allMileages = new ArrayList<>();
        for(Integer value: Data.vehicleMileages.values()) {
            if(!allMileages.contains(value)){
                allMileages.add(value);
            }
        }
        allMileages.sort(Collections.reverseOrder());
        List<Integer> firstThree = allMileages.subList(0, 3);

        for(Integer ID: Data.vehicleIDs){
            String[] info=getAllVehicles(ID);
            if(!firstThree.contains(Integer.parseInt(info[INDEX_MILEAGE]))) {
                if(info[INDEX_TYPE].equals(neededType)){
                    display(info, ID);
                }
                //iterate through keys, and get milage. Maybe create a function for this. sort, and print highest three.
                //Maybe do a new header for that.
            }
        }
    }
    public static void topThreeHorsepowerSpecific(String[] args, String neededType){
        displayHeader();
        ArrayList<Integer> allPower = new ArrayList<>();
        for(Integer value: Data.vehicleHorsepowers.values()) {
            if(!allPower.contains(value)){
                allPower.add(value);
            }
        }
        allPower.sort(Collections.reverseOrder());
        List<Integer> firstThree = allPower.subList(0, 3);

        for(Integer ID: Data.vehicleIDs){
            String[] info=getAllVehicles(ID);
            if(!firstThree.contains(Integer.parseInt(info[INDEX_HORSEPOWER]))) {
                if(info[INDEX_TYPE].equals(neededType)){
                    display(info, ID);
                }
            }
        //same idea as milage
        }
    }
    public static void topThreeMileageGeneral(String[] args){
        displayHeader();


        ArrayList<Integer> allMileages = new ArrayList<>();
        for(Integer value: Data.vehicleMileages.values()) {
            if(!allMileages.contains(value)){
                allMileages.add(value);
            }
        }
        allMileages.sort(Collections.reverseOrder());
        List<Integer> firstThree = allMileages.subList(0, 3);

        for(Integer ID: Data.vehicleIDs){
            String[] info=getAllVehicles(ID);
            if(!firstThree.contains(Integer.parseInt(info[INDEX_MILEAGE]))) {
                    display(info, ID);
                //iterate through keys, and get milage. Maybe create a function for this. sort, and print highest three.
                //Maybe do a new header for that.
            }
        }
    }
    public static void topThreeHorsepowerGeneral(String[] args) {
        displayHeader();
        ArrayList<Integer> allPower = new ArrayList<>();
        for (Integer value : Data.vehicleHorsepowers.values()) {
            if (!allPower.contains(value)) {
                allPower.add(value);
            }
        }
        allPower.sort(Collections.reverseOrder());
        List<Integer> firstThree = allPower.subList(0, 3);

        for (Integer ID : Data.vehicleIDs) {
            String[] info = getAllVehicles(ID);
            if (!firstThree.contains(Integer.parseInt(info[INDEX_HORSEPOWER]))) {
                display(info, ID);
            }
        }
    }
    public static void topThreeExpensive(String[] args){
        //Same Idea but with costs included
    }
    public static void topThreeCheapest(String[] args){

    }
    public static void topThreeOldest(String[] args){
        //Use cost
    }
    public static void topThreeBest(String[] args){
        // A bit more complicated. Gonna have to create a Scale for each. get the cheapes, best, horse power, best milage, and newest.
    }
    public static int averageMileage(){
        ArrayList<Integer> allPower = new ArrayList<>();
        int i=0;
        int allAdded=0;
        for (Integer value : Data.vehicleMileages.values()) {
            i++;
            allAdded+=value;
            }
        return allAdded/i;
        }


    public static int averagePrice(){
        ArrayList<Integer> allPower = new ArrayList<>();
        int i=0;
        int allAdded=0;
        for (Double value : Data.vehiclePrices.values()) {
            i++;
            allAdded+=value;
        }
        return allAdded/i;
    }
    public static void compare(){

    }
}
