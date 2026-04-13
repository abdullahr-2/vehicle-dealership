package dealership.GUI;

import dealership.vehicles.VehicleManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class HelloController {

    @FXML
    private Button addVehicleButton;

    @FXML
    private Button editVehicle;

    //Has HBox inside for each vehicle.
    @FXML
    private VBox infoTable;

    @FXML
    private Button removeVehicle;

    @FXML
    private TextField searchBar;

    @FXML
    private ChoiceBox<String> searchByDropDown;

    @FXML
    private Font x3;

    @FXML
    private Color x4;


    @FXML
    public void initialize() {
        searchByDropDown.getItems().addAll("ID", "Name");
        searchByDropDown.setOnAction(event -> {

        });
    }

    @FXML
    GridPane grid;

    private static final VehicleManager manager = VehicleManager.getInstance();

    @FXML
    private void createTable() {
        manager.getVehiclesList();
        grid.getChildren().clear();

    }
}
