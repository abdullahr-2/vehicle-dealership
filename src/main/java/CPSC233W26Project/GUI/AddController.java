package CPSC233W26Project.GUI;

import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Controller class for the Add Vehicle window.
 * <p>
 * Handles creation of Vehicles. Users must input into fields,
 * and it constructs a vehicle with the corresponding input
 */
public class AddController {
    @FXML
    private Group carFieldsGroup;

    @FXML
    private TextField horsepowerField;

    @FXML
    private TextField mileageField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField priceField;

    @FXML
    private TextField yearField;

    // Reference to current stage
    private Stage stage;

    /**
     * Initialize vehicle field dropdown values
     */
    @FXML
    public void initialize() {
        // Fill in dropdowns
    }

    /**
     * Sets the reference for the current add stage.
     *
     * @param stage the add stage
     */
    public void setStage(Stage stage) {
        this.stage = stage;
    }
}
