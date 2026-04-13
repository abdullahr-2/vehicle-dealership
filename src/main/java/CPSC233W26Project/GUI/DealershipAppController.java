package CPSC233W26Project.GUI;

import CPSC233W26Project.vehicles.VehicleManager;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class DealershipAppController {

    @FXML
    private Button addVehicleButton;

    @FXML
    private Button editVehicle;

    @FXML
    private VBox infoTable;

    @FXML
    private Button removeVehicle;

    @FXML
    private TextField searchBar;

    @FXML
    private ComboBox<String> searchDropdown;

    @FXML
    public void initialize() {
        String[] searchOptions = { "All Vehicles", "Car", "Motorcycle", "Truck", "Plane", "Specific" };
        searchDropdown.getItems().addAll(searchOptions);

        // Set search bar invisible at the start
        searchBar.setManaged(false);
        searchBar.setVisible(false);
    }

    @FXML
    public void handleAddVehicle() {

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
