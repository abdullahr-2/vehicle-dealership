import java.util.ArrayList;
import java.util.Scanner;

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

    // Runs the menu loop on the terminal
    public static void menuLoop() {

    }
}
