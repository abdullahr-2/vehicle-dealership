package CPSC233W26Project.GUI;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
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
    public void initialize() {
        searchByDropDown.getItems().addAll("ID", "Name");
        searchByDropDown.setOnAction(event -> {

        });
    }

    /**
     * Opens the About pop-up window when called
     */
    @FXML
    private void openAbout() {
        // Information string to display
        String aboutString = """
                Authors: blah blah
                Email: blah@ucalgary.ca
                This is a GUI application of a Vehicle Dealership
                """;

        // Create a new Information Alert popup window
        Alert alert = new Alert(Alert.AlertType.INFORMATION, aboutString);
        alert.setTitle("About");

        alert.show();
    }
}
