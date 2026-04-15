package CPSC233W26Project.GUI;

import CPSC233W26Project.vehicles.Vehicle;
import CPSC233W26Project.vehicles.VehicleManager;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;

import java.util.ArrayList;
import java.util.HashMap;

import static CPSC233W26Project.shell.Menu.*;

/*
 * April 15, 2026
 *
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 *
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 *
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

/**
 * CPSC 233 Project GUI file.
 * <p>
 * Manages the Compare Statistics window.
 * Users can choose two vehicles, and these vehicles will have their base attributes compared.
 */
public class CompareStatisticsController {

    /**
     * Manager for the vehicles
     */
    private static final VehicleManager manager = VehicleManager.getInstance();

    /**
     * First vehicle drop-down
     */
    @FXML
    private ComboBox<String> firstVehicleDropdown;

    /**
     * Second vehicle drop-down
     */
    @FXML
    private ComboBox<String> secondVehicleDropdown;

    /**
     * Statistics text description
     */
    @FXML
    private TextArea statistics;

    /**
     * Hashmap for vehicleNameAndID <--> Vehicle (Used for input/output of combo-boxes, makes them look neat)
     */
    private HashMap<String, Vehicle> stringVehicleHashMap = new HashMap<>();

    /**
     * Initialize vehicles, combo-boxes, and statistics text area
     */
    @FXML
    public void initialize() {
        ArrayList<Vehicle> vehicles = manager.getVehiclesList();
        String vehicleNameAndID;

        for (Vehicle vehicle : vehicles) {
            vehicleNameAndID = String.format("%s(%d)", vehicle.getName(), vehicle.getVehicleID());
            stringVehicleHashMap.put(vehicleNameAndID, vehicle);
            firstVehicleDropdown.getItems().add(vehicleNameAndID);
            secondVehicleDropdown.getItems().add(vehicleNameAndID);
        }

        statistics.setText("");
    }

    /**
     * Logic to show statistics of comparison of vehicles selected
     */
    @FXML
    private void showStatisticsAndCompare() {
        //Get the values of the combo-boxes
        Vehicle vehicleOne = stringVehicleHashMap.get(firstVehicleDropdown.getValue());
        Vehicle vehicleTwo = stringVehicleHashMap.get(secondVehicleDropdown.getValue());

        //Check if any of them are null
        if (vehicleOne == null || vehicleTwo == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Error");
            alert.setContentText("Please select a vehicle in the drop-down menu");
            alert.showAndWait();

            return;
        }

        //Build the string to put in statistics
        StringBuilder info = new StringBuilder();

        //info header
        info.append("\n");
        info.append("     " + VEHICLE_HEADER_COMPARE);
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        //info listing ID's
        info.append(String.format("           " + VEHICLE_FORMAT_COMPARE, "ID", "|",
                vehicleOne.getVehicleID(), " ", vehicleTwo.getVehicleID()));
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        //info listing type
        info.append(String.format("         " + VEHICLE_FORMAT_COMPARE, "Type", "|",
                vehicleOne.getType(), " ", vehicleTwo.getType()));
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        //info listing name
        info.append(String.format("        " + VEHICLE_FORMAT_COMPARE, "Name", "|",
                vehicleOne.getName(), " ", vehicleTwo.getName()));
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        //info comparing mileage
        info.append(String.format("       " + VEHICLE_FORMAT_COMPARE, "Mileage", "|",
                vehicleOne.getMileage(),
                printEqualitySymbol(vehicleOne.getMileage(), vehicleTwo.getMileage()),
                vehicleTwo.getMileage()));
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        //info comparing horsepower
        info.append(String.format("    " + VEHICLE_FORMAT_COMPARE, "Horsepower", "|",
                vehicleOne.getHorsepower(),
                printEqualitySymbol(vehicleOne.getHorsepower(), vehicleTwo.getHorsepower()),
                vehicleTwo.getHorsepower()));
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        //info comparing manufacturing year
        info.append(String.format(VEHICLE_FORMAT_COMPARE, "Manufacturing Year", "|",
                vehicleOne.getManufacturingYear(),
                printEqualitySymbol(vehicleOne.getManufacturingYear(), vehicleTwo.getManufacturingYear()),
                vehicleTwo.getManufacturingYear()));
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        //info comparing price
        info.append(String.format("           " + VEHICLE_FORMAT_COMPARE, "Price", "|",
                vehicleOne.getPrice(),
                printEqualitySymbol(vehicleOne.getPrice(), vehicleTwo.getPrice()),
                vehicleTwo.getPrice()));
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        //set info as text in statistics
        statistics.setText(info.toString());
    }
}
