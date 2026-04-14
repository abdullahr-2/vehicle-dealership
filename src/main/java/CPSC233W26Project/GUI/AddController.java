package CPSC233W26Project.GUI;

import CPSC233W26Project.enums.VehicleType;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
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

    @FXML
    private ComboBox<String> vehicleTypeDropdown;

    // Reference to current stage
    private Stage stage;

    /**
     * Initialize vehicle field dropdown values
     */
    @FXML
    public void initialize() {
        String[] vehicleTypeOptions = { "Car", "Motorcycle", "Truck", "Plane" };
        vehicleTypeDropdown.getItems().addAll(vehicleTypeOptions);
    }

    /**
     * Sets the reference for the current add stage.
     *
     * @param stage the add stage
     */
    public void setStage(Stage stage) {
        this.stage = stage;
    }


    /**
     * Handles the add vehicle logic
     */
    @FXML
    public void handleAddVehicle() {
        try {
            String name = nameField.getText();
            int price = Integer.parseInt(priceField.getText());
            int horsepower = Integer.parseInt(horsepowerField.getText());
            int mileage = Integer.parseInt(mileageField.getText());
            int manufacturingYear = Integer.parseInt(yearField.getText());
            VehicleType vehicleType = VehicleType.fromDataName(vehicleTypeDropdown.getValue().toUpperCase());

            if (price <= 0) {
                String errorMessage = "Price must be greater than 0!";

                Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                alert.setTitle("Error");

                alert.show();
//                priceField.setStyle("-fx-text-fill: red;");
                return;
            }
            if (horsepower <= 0) {
                String errorMessage = "Horsepower must be greater than 0!";

                Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                alert.setTitle("Error");

                alert.show();
                return;
            }
            if (mileage <= 0) {
                String errorMessage = "Mileage must be greater than 0!";

                Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                alert.setTitle("Error");

                alert.show();
                return;
            }
            if (manufacturingYear <= 0) {
                String errorMessage = "Manufacturing year must be greater than 0!";

                Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                alert.setTitle("Error");

                alert.show();
                return;
            }

            switch (vehicleType) {
                case VehicleType.CAR -> {
                    System.out.println("Creating car");
                }
                case VehicleType.MOTORCYCLE -> {
                    System.out.println("Creating motorcycle");
                }
                case VehicleType.TRUCK -> {
                    System.out.println("Creating truck");
                }
                case VehicleType.PLANE -> {
                    System.out.println("Creating plane");
                }
            }

            stage.close();

        } catch (Exception e) {
            String errorMessage = "Invalid input in a field!";

            Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
            alert.setTitle("Error");

            alert.show();
        }
    }



}
