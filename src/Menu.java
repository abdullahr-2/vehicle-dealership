import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    private static final Scanner scanner = new Scanner(System.in);

    // ArrayList containing all menu options available to user
    private static final ArrayList<String> initialOptions = new ArrayList<>();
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

        editVehicleDataOptions.add("Exit");
        editVehicleDataOptions.add("Edit Vehicle name");
        editVehicleDataOptions.add("Edit Vehicle price");
        editVehicleDataOptions.add("Edit Vehicle horsepower");
        editVehicleDataOptions.add("Edit Vehicle mileage");
        editVehicleDataOptions.add("Edit Vehicle manufacturing year");

        outputDataOptions.add("Exit");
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

    /**
     * Runs the menu loop on the terminal
     * Note: This function's design is based off the one given in the example video by Dr. Hudson,
     */
    public static void menuLoop() {
        String optMessage = getMenuOptions(initialOptions, "Welcome to the car dealership! What would you like to do?");
        System.out.println(optMessage);

        // Get input from user
        String choice = scanner.nextLine();
        int option = Integer.parseInt(choice);
        while (option != 0) {
            if (option > 0 && option < initialOptions.size()) {
                System.out.printf("Selected option %d. %s%n", option, initialOptions.get(option));
                System.out.println("Press any Enter key to continue...");
                scanner.nextLine();
            }

            switch (option) {
                case 1 -> addNewVehicle();
                case 2 -> editVehicleData();
                case 3 -> deleteVehicle();
                case 4 -> getVehicleInfo();
                default -> System.out.printf("Option %d not recognized!%n", option);
            }
            System.out.println("Press any Enter key to see menu again...");
            scanner.nextLine();
            System.out.println(optMessage);
            choice = scanner.nextLine();
            option = Integer.parseInt(choice);
        }
        System.out.print("Thanks for visiting our car dealership!");
    }

    private static void addNewVehicle() {
        boolean success = false;
        do {
            String vehicleType = getVehicleType();
            String name = getName();
            int horsepower = getHorsepower();
            int mileage = getMileage();
            int manufacturingYear = getManufacturingYear();
            double price = getPrice();
            // success = Data.storeNewVehicle(vehicleType, name, horsepower, mileage, manufacturingYear, price);
            success = true;
        } while (!success);
    }

    private static void editVehicleData() { }
    private static void deleteVehicle() { }
    private static void getVehicleInfo() { }

    private static String getVehicleType() {
        System.out.print("Enter the vehicle type: ");
        String vehicleType;
        do {
            vehicleType = scanner.nextLine().trim();
        } while(vehicleType.isEmpty());

        return vehicleType;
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
