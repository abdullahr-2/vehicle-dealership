package CPSC233W26Project.GUI;

import CPSC233W26Project.vehicles.Vehicle;
import CPSC233W26Project.vehicles.VehicleManager;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;

import java.util.ArrayList;

import static CPSC233W26Project.shell.Menu.*;

public class CompareStatisticsController {

    private static final VehicleManager manager = VehicleManager.getInstance();

    @FXML
    private ComboBox<Vehicle> firstVehicleDropdown;

    @FXML
    private ComboBox<Vehicle> secondVehicleDropdown;

    @FXML
    private TextArea statistics;

    @FXML
    public void initialize() {
        ArrayList<Vehicle> vehicles = manager.getVehiclesList();

        for (Vehicle vehicle : vehicles) {
            firstVehicleDropdown.getItems().add(vehicle);
            secondVehicleDropdown.getItems().add(vehicle);
        }

        statistics.setText("");
    }

    @FXML
    private void showStatisticsAndCompare() {
        Vehicle vehicleOne = firstVehicleDropdown.getValue();
        Vehicle vehicleTwo = secondVehicleDropdown.getValue();

        if (vehicleOne == null || vehicleTwo == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Error");
            alert.setContentText("Please select a vehicle in the drop-down menu");
            alert.showAndWait();

            return;
        }



        StringBuilder info = new StringBuilder();

        info.append("\n");
        info.append("     " + VEHICLE_HEADER_COMPARE);
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        info.append(String.format("           " + VEHICLE_FORMAT_COMPARE, "ID", "|",
                vehicleOne.getVehicleID(), " ", vehicleTwo.getVehicleID()));
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        info.append(String.format("         " + VEHICLE_FORMAT_COMPARE, "Type", "|",
                vehicleOne.getType(), " ", vehicleTwo.getType()));
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        info.append(String.format("        " + VEHICLE_FORMAT_COMPARE, "Name", "|",
                vehicleOne.getName(), " ", vehicleTwo.getName()));
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        info.append(String.format("       " + VEHICLE_FORMAT_COMPARE, "Mileage", "|",
                vehicleOne.getMileage(),
                printEqualitySymbol(vehicleOne.getMileage(), vehicleTwo.getMileage()),
                vehicleTwo.getMileage()));
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        info.append(String.format("    " + VEHICLE_FORMAT_COMPARE, "Horsepower", "|",
                vehicleOne.getHorsepower(),
                printEqualitySymbol(vehicleOne.getHorsepower(), vehicleTwo.getHorsepower()),
                vehicleTwo.getHorsepower()));
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        info.append(String.format(VEHICLE_FORMAT_COMPARE, "Manufacturing Year", "|",
                vehicleOne.getManufacturingYear(),
                printEqualitySymbol(vehicleOne.getManufacturingYear(), vehicleTwo.getManufacturingYear()),
                vehicleTwo.getManufacturingYear()));
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        info.append(String.format("           " + VEHICLE_FORMAT_COMPARE, "Price", "|",
                vehicleOne.getPrice(),
                printEqualitySymbol(vehicleOne.getPrice(), vehicleTwo.getPrice()),
                vehicleTwo.getPrice()));
        info.append(VEHICLE_SEP_COMPARE).append("\n");

        statistics.setText(info.toString());
    }
}
