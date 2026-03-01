import java.util.ArrayList;
import java.util.Scanner;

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

    // Function that allows the menu to run when run from Main.java
    public static void menuLoop() {
        runMenu(initialOptions, "Welcome to the vehicle dealership! What would you like to do?");
        System.out.println("Thanks for visiting the vehicle dealership!");
    }

    /**
     * This function runs the menu display
     * Note: This function's design is based off the one given in the example video by Dr. Hudson
     *
     * @param optionsList: an ArrayList of Strings containing the menu options (cannot be null)
     * @param header: a String that gives context to the user, printed before the menu options
     */
    private static void runMenu(ArrayList<String> optionsList, String header) {
        int option = -1;

        // Option 0 is always exit
        while (option != 0) {
            String optMessage = getMenuOptions(optionsList, header);
            System.out.println(optMessage);

            // Get user input
            String choice = scanner.nextLine();
            option = Integer.parseInt(choice);

            if (option > 0 && option < optionsList.size()) {
                System.out.printf("Selected option %d. %s%n",
                        option, optionsList.get(option));
            }

            switch (option) {
                case 0 -> System.out.println("Exiting...");
                case 1 -> addNewVehicle();
                case 2 -> editVehicleData();
                case 3 -> deleteVehicle();
                case 4 -> getVehicleInfo();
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
    private static void addNewVehicle() {
        int option = -1;

        while (option != 0) {
            String menu = getMenuOptions(addVehicleOptions, "What kind of vehicle would you like to add?");

            System.out.println(menu);

            // Get user input
            String choice = scanner.nextLine();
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
    private static void editVehicleData() {
        int option = -1;

        while (option != 0) {
            String menu = getMenuOptions(editVehicleDataOptions, "What vehicle data would you like to edit?");

            System.out.println(menu);

            // Get user input
            String choice = scanner.nextLine();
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
    private static void getVehicleInfo() {
        int option = -1;

        while (option != 0) {
            String menu = getMenuOptions(outputDataOptions, "What information would you like?");

            System.out.println(menu);

            // Get user input
            String choice = scanner.nextLine();
            option = Integer.parseInt(choice);

            switch (option) {
                case 0 -> System.out.println("Returning to Main Menu...");
                case 1 -> System.out.println("1");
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
        System.out.print("Enter the vehicle's horsepower: ");
        String horsepower = scanner.nextLine().trim();
        while (horsepower.length() <= 0) {
            System.out.println("Horsepower cannot be less than or equal to 0!");
            horsepower = scanner.nextLine();
        }

        return Integer.parseInt(horsepower);
    }

    private static int getMileage() {
        System.out.print("Enter the vehicle's mileage: ");
        String mileage = scanner.nextLine().trim();
        while (mileage.length() <= 0) {
            System.out.println("Mileage cannot be less than or equal to 0!");
            mileage = scanner.nextLine();
        }

        return Integer.parseInt(mileage);
    }

    private static int getManufacturingYear() {
        System.out.print("Enter the vehicle's manufacturing year: ");
        String manufacturingYear = scanner.nextLine().trim();
        while (manufacturingYear.length() <= 0) {
            System.out.println("Manufacturing year cannot be less than or equal to 0!");
            manufacturingYear = scanner.nextLine();
        }

        return Integer.parseInt(manufacturingYear);
    }

    private static double getPrice() {
        System.out.print("Enter the vehicle's price: $");
        String price = scanner.nextLine().trim();
        while (price.length() <= 0) {
            System.out.println("Price cannot be less than or equal to $0!");
            price = scanner.nextLine();
        }

        return Double.parseDouble(price);
    }

    /*
    Display all Vehicles
    Display all Vehicles of a specific type
    */

    public static void displayAll(String[] args){

    }

    public static void displayAllSpecific(String[] args){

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

    public static void topThreeMileageSpecific(String[] args){

    }
    public static void topThreeHorsepowerSpecific(String[] args){

    }
    public static void topThreeMileageGeneral(String[] args){

    }
    public static void topThreeHorsepowerGeneral(String[] args){

    }
    public static void topThreeExpensive(String[] args){

    }
    public static void topThreeCheapest(String[] args){

    }
    public static void topThreeOldest(String[] args){

    }
    public static void topThreeBest(String[] args){

    }
    public static int averageMileage(){
        return 0;
    }
    public static int averagePrice(){
        return 0;
    }
    public static void compare(){

    }
}
