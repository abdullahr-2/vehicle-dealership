package CPSC233W26Project.GUI;

import CPSC233W26Project.enums.BodyStyle;
import CPSC233W26Project.enums.TransmissionType;
import CPSC233W26Project.enums.VehicleType;
import CPSC233W26Project.vehicles.Car;
import CPSC233W26Project.vehicles.Vehicle;
import CPSC233W26Project.vehicles.VehicleManager;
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

    // Car fields
    @FXML
    private Group carFieldsGroup;

    @FXML
    private ComboBox<String> bodyStyleDropdown;

    @FXML
    private TextField numOfDoorsField;

    @FXML
    private TextField seatCapacityField;

    @FXML
    private TextField trunkCapacityField;

    @FXML
    private ComboBox<String> transmissionDropdown;

    // Reference to current stage
    private Stage stage;

    private DealershipAppController dealershipAppController;

    private static final VehicleManager manager = VehicleManager.getInstance();

    /**
     * Sets the reference to the dealership app controller.
     *
     * @param controller the dealership app controller
     */
    public void setDealershipAppController(DealershipAppController controller) {
        this.dealershipAppController = controller;
    }

    /**
     * Initialize vehicle field dropdown values and set all unnecessary groups invisible
     */
    @FXML
    public void initialize() {
        carFieldsGroup.setManaged(false);
        carFieldsGroup.setVisible(false);

        String[] vehicleTypeOptions = { "Car", "Motorcycle", "Truck", "Plane" };
        vehicleTypeDropdown.getItems().addAll(vehicleTypeOptions);

        String[] bodyStyleOptions = { "Sedan", "Hatchback", "SUV", "Van", "Sport" };
        bodyStyleDropdown.getItems().addAll(bodyStyleOptions);

        String[] transmissionOptions = { "Manual", "Automatic" };
        transmissionDropdown.getItems().addAll(transmissionOptions);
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
        Vehicle vehicle = null;

        try {
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            int horsepower = Integer.parseInt(horsepowerField.getText());
            int mileage = Integer.parseInt(mileageField.getText());
            int manufacturingYear = Integer.parseInt(yearField.getText());
            VehicleType vehicleType = VehicleType.fromDataName(vehicleTypeDropdown.getValue().toUpperCase());

            if (price <= 0) {
                String errorMessage = "Price must be greater than 0!";

                Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                alert.setTitle("Error");

                alert.show();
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
                    BodyStyle bodyStyle = BodyStyle.fromDataName(bodyStyleDropdown.getValue().toUpperCase());
                    int numOfDoors = Integer.parseInt(numOfDoorsField.getText());
                    int seatCapacity = Integer.parseInt(seatCapacityField.getText());
                    int trunkCapacity = Integer.parseInt(trunkCapacityField.getText());
                    TransmissionType transmissionType = TransmissionType.fromDataName(transmissionDropdown.getValue().toUpperCase());

                    if (numOfDoors <= 0) {
                        String errorMessage = "Number of doors must be greater than 0!";

                        Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                        alert.setTitle("Error");

                        alert.show();
                        return;
                    }
                    if (seatCapacity <= 0) {
                        String errorMessage = "Seating capacity must be greater than 0!";

                        Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                        alert.setTitle("Error");

                        alert.show();
                        return;
                    }
                    if (trunkCapacity <= 0) {
                        String errorMessage = "Trunk capacity must be greater than 0!";

                        Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                        alert.setTitle("Error");

                        alert.show();
                        return;
                    }

                    vehicle = new Car(name, price, horsepower, mileage, manufacturingYear, bodyStyle, numOfDoors, seatCapacity, trunkCapacity, transmissionType);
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

            if (vehicle == null) {
                String errorMessage = "Vehicle could not be added!";

                Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                alert.setTitle("Error");

                alert.show();
                stage.close();
            }

            System.out.println("Vehicle created!");
            manager.addVehicle(vehicle);
            dealershipAppController.refreshVehiclesList();

            stage.close();

        } catch (Exception e) {
            String errorMessage = "Invalid input in a field!";

            Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
            alert.setTitle("Error");

            alert.show();
        }
    }

    /**
     * Shows the fields for specific vehicle types when a vehicle type is chosen
     */
    @FXML
    public void showTypeSpecificFields() {
        VehicleType selectedType = VehicleType.fromDataName(vehicleTypeDropdown.getValue().toUpperCase());

        switch (selectedType) {
            case CAR -> {
                carFieldsGroup.setManaged(true);
                carFieldsGroup.setVisible(true);
            }
            case MOTORCYCLE -> {
                System.out.println("Chosen" + selectedType);
            }
            case TRUCK -> {
                System.out.println("Chosen" + selectedType);
            }
            case PLANE -> {
                System.out.println("Chosen" + selectedType);
            }
        }
    }
}
