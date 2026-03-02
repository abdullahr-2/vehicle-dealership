import java.net.IDN;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Collections;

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

        addVehicleOptions.add("Exit");
        addVehicleOptions.add("Add a Car");
        addVehicleOptions.add("Add a Motorcycle");
        addVehicleOptions.add("Add a Truck");
        addVehicleOptions.add("Add a Plane");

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

    // Runs the menu loop on the terminal
    public static void menuLoop() {
        System.out.println(getMenuOptions(initialOptions, "Welcome to the car dealership! What would you like to do?"));
    }

    /*
    Display all Vehicles
Display all Vehicles of a specific type
*/
    private static final String VEHICLE_FORMAT= "%-2s, %-4s %-8s %-20s %-8s %-8s %-9s%n";
    private static final String VEHICLE_HEADER= String.format(VEHICLE_FORMAT, "ID", "NAME", "MODEL","MANUFACTURING YEAR", "MILLAGE", "HORSEPOWER", "PRICE");
    private static String VEHICLE_SEP = "";
    static{
        for (int i = 0; i < VEHICLE_HEADER.length(); i++){
            VEHICLE_SEP += "-";
        }
    }
    /*
    public Object[] getAllVehicles(int ID){
        String type=Vehicle.vehicleTypes.get(ID);
        String name=Vehicle.vehicleNames.get(ID);
        Float price=Vehicle.vehiclePrices.get(ID);
        int horsepower=Vehicle.vehicleHorsepowers.get(ID);
        int mileage =Vehicle.vehicleMileages.get(ID);
        int manufacturingYear =Vehicle.vehicleManufacturingYears.get(ID);
    }*/
    public static void displayAll(String[] args){
        System.out.println(VEHICLE_HEADER);
        System.out.println(VEHICLE_SEP);
        for(Integer ID: Data.vehicleIDs){
            String type=Data.vehicleTypes.get(ID);
            String name=Data.vehicleNames.get(ID);
            Double price=Data.vehiclePrices.get(ID);
            int horsepower=Data.vehicleHorsepowers.get(ID);
            int mileage =Data.vehicleMileages.get(ID);
            int manufacturingYear =Data.vehicleManufacturingYears.get(ID);
            System.out.printf(VEHICLE_FORMAT,ID, name, type, manufacturingYear, mileage, horsepower, price);
        }
    }

    public static void displayAllSpecific(String[] args, String neededType) {
        System.out.println(VEHICLE_HEADER);
        System.out.println(VEHICLE_SEP);
        for(Integer ID: Data.vehicleIDs){
            String type=Data.vehicleTypes.get(ID);
            String name=Data.vehicleNames.get(ID);
            Double price=Data.vehiclePrices.get(ID);
            int horsepower=Data.vehicleHorsepowers.get(ID);
            int mileage =Data.vehicleMileages.get(ID);
            int manufacturingYear =Data.vehicleManufacturingYears.get(ID);
            if(type.equals(neededType)){
                System.out.printf(VEHICLE_FORMAT,ID, name, type, manufacturingYear, mileage, horsepower, price);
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

    public static void topThreeMileageSpecific(String[] args){
        System.out.println(VEHICLE_HEADER);
        System.out.println(VEHICLE_SEP);
        ArrayList<Integer> allMileages = new ArrayList<>();
        for(Integer value: Data.vehicleMileages.values()) {
            if(!allMileages.contains(value)){
                allMileages.add(value);
            }
        }
        allMileages.sort(Collections.reverseOrder());
        List<Integer> firstThree = allMileages.subList(0, 3);

        for(Integer ID: Data.vehicleIDs){
            String type=Data.vehicleTypes.get(ID);
            String name=Data.vehicleNames.get(ID);
            Double price=Data.vehiclePrices.get(ID);
            int horsepower=Data.vehicleHorsepowers.get(ID);
            int mileage =Data.vehicleMileages.get(ID);
            int manufacturingYear =Data.vehicleManufacturingYears.get(ID);
            if(!firstThree.contains(mileage)) {
                System.out.printf(VEHICLE_FORMAT, ID, name, type, manufacturingYear, mileage, horsepower, price);
                //iterate through keys, and get milage. Maybe create a function for this. sort, and print highest three.
                //Maybe do a new header for that.
            }
        }
    }
    public static void topThreeHorsepowerSpecific(String[] args){
        //same idea as milage
    }
    public static void topThreeMileageGeneral(String[] args){

    }
    public static void topThreeHorsepowerGeneral(String[] args){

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
        return 0;
    }
    public static int averagePrice(){
        return 0;
    }
    public static void compare(){

    }
}
