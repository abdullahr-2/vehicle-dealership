package CPSC233W26Project.GUI;

import CPSC233W26Project.vehicles.Vehicle;
import CPSC233W26Project.vehicles.VehicleManager;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;

import java.util.ArrayList;

public class CompareStatisticsController {

    private static final VehicleManager manager = VehicleManager.getInstance();

    @FXML
    private ComboBox<String> FirstVehicle;

    @FXML
    private ComboBox<String> SecondVehicle;

    @FXML
    private TextArea statistics;

    @FXML
    public void initialize() {
        ArrayList<Vehicle> vehicles = manager.getVehiclesList();

        for (Vehicle vehicle : vehicles) {
            FirstVehicle.getItems().add(String.format("%s(%d)", vehicle.getName(), vehicle.getVehicleID()));
            SecondVehicle.getItems().add(String.format("%s(%d)", vehicle.getName(), vehicle.getVehicleID()));
        }
    }
}
