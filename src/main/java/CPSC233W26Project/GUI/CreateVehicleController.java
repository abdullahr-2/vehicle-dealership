package CPSC233W26Project.GUI;

import CPSC233W26Project.enums.*;
import CPSC233W26Project.vehicles.*;

import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.*;
import javafx.stage.Stage;

/**
 * Controller class for the Add Vehicle window.
 * <p>
 * Handles creation of Vehicles. Users must input into fields,
 * and it constructs a vehicle with the corresponding input
 */
public class CreateVehicleController {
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

    @FXML
    private Label vehicleTypeLabel;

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

    // Motorcycle fields
    @FXML
    private Group motorcycleFieldsGroup;

    @FXML
    private ComboBox<String> handleBarDropdown;

    @FXML
    private TextField seatHeightField;

    @FXML
    private TextField wheelbaseField;

    @FXML
    private ComboBox<String> fairingDropdown;

    // Truck fields
    @FXML
    private Group truckFieldsGroup;

    @FXML
    private ComboBox<String> bedSizeDropdown;

    @FXML
    private TextField towingCapField;

    @FXML
    private TextField payloadCapField;

    @FXML
    private ComboBox<String> axleConfigDropdown;

    // Plane fields
    @FXML
    private Group planeFieldsGroup;

    @FXML
    private TextField wingspanField;

    @FXML
    private TextField altitudeField;

    @FXML
    private TextField numOfEnginesField;

    @FXML
    private TextField passengerCapField;

    @FXML
    private ComboBox<String> landingGearConfigDropdown;

    @FXML
    private Button addVehicleButton;

    @FXML
    private Button editVehicleButton;

    // Reference to current stage
    private Stage stage;

    private DealershipAppController dealershipAppController;

    private Vehicle currentVehicle;

    // Constants for the dropdown options
    private static final String[] VEHICLE_TYPE_OPTIONS = { "Car", "Motorcycle", "Truck", "Plane" };
    private static final String[] BODY_STYLE_OPTIONS = { "Sedan", "Hatchback", "SUV", "Van", "Sport" };
    private static final String[] TRANSMISSION_OPTIONS = { "Manual", "Automatic" };
    private static final String[] HANDLE_BAR_STYLE_OPTIONS = { "Apes", "Mini_Apes", "Drag", "Motocross" };
    private static final String[] FAIRING_OPTIONS = { "Full", "Half", "Quarter", "Belly" };
    private static final String[] BED_SIZE_OPTIONS = { "Short", "Standard", "Long"};
    private static final String[] AXLE_CONFIG_OPTIONS = { "Four By Two", "Six By Two", "Six By Four", "Eight By Four" };
    private static final String[] LANDING_GEAR_CONFIG_OPTIONS = { "Tricycle", "Tailwheel", "Tandem", "Bicycle" };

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

        motorcycleFieldsGroup.setManaged(false);
        motorcycleFieldsGroup.setVisible(false);

        truckFieldsGroup.setManaged(false);
        truckFieldsGroup.setVisible(false);

        planeFieldsGroup.setManaged(false);
        planeFieldsGroup.setVisible(false);

        // Add the dropdown options
        vehicleTypeDropdown.getItems().addAll(VEHICLE_TYPE_OPTIONS);
        bodyStyleDropdown.getItems().addAll(BODY_STYLE_OPTIONS);
        transmissionDropdown.getItems().addAll(TRANSMISSION_OPTIONS);
        handleBarDropdown.getItems().addAll(HANDLE_BAR_STYLE_OPTIONS);
        fairingDropdown.getItems().addAll(FAIRING_OPTIONS);
        bedSizeDropdown.getItems().addAll(BED_SIZE_OPTIONS);
        axleConfigDropdown.getItems().addAll(AXLE_CONFIG_OPTIONS);
        landingGearConfigDropdown.getItems().addAll(LANDING_GEAR_CONFIG_OPTIONS);

        editVehicleButton.setOnAction(actionEvent -> {
            handleEditVehicle(currentVehicle);
        });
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
                    BodyStyle bodyStyle = BodyStyle.fromDataName(bodyStyleDropdown.getValue().strip().toUpperCase());
                    int numOfDoors = Integer.parseInt(numOfDoorsField.getText().strip());
                    int seatCapacity = Integer.parseInt(seatCapacityField.getText().strip());
                    int trunkCapacity = Integer.parseInt(trunkCapacityField.getText().strip());
                    TransmissionType transmissionType = TransmissionType.fromDataName(transmissionDropdown.getValue().strip().toUpperCase());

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
                    HandleBarStyle handleBarStyle = HandleBarStyle.fromDataName(handleBarDropdown.getValue().strip().toUpperCase());
                    int seatHeight = Integer.parseInt(seatHeightField.getText().strip());
                    int wheelbase = Integer.parseInt(wheelbaseField.getText().strip());
                    Fairing fairingType = Fairing.fromDataName(fairingDropdown.getValue().strip().toUpperCase());

                    if (seatHeight <= 0) {
                        String errorMessage = "Seat height must be greater than 0!";

                        Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                        alert.setTitle("Error");

                        alert.show();
                        return;
                    }
                    if (wheelbase <= 0) {
                        String errorMessage = "Wheelbase must be greater than 0!";

                        Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                        alert.setTitle("Error");

                        alert.show();
                        return;
                    }

                    vehicle = new Motorcycle(name, price, horsepower,mileage,manufacturingYear, handleBarStyle, seatHeight, wheelbase, fairingType);
                }
                case VehicleType.TRUCK -> {
                    BedSize cargoBedSize = BedSize.fromDataName(bedSizeDropdown.getValue().strip().toUpperCase());
                    int towingCapacity = Integer.parseInt(towingCapField.getText().strip());
                    int payloadCapacity = Integer.parseInt(payloadCapField.getText().strip());
                    AxleConfiguration axleConfiguration = AxleConfiguration.fromDataName(axleConfigDropdown.getValue().replace(" ", "").toUpperCase());

                    if (towingCapacity <= 0) {
                        String errorMessage = "Towing capacity must be greater than 0!";

                        Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                        alert.setTitle("Error");

                        alert.show();
                        return;
                    }
                    if (payloadCapacity <= 0) {
                        String errorMessage = "Payload capacity must be greater than 0!";

                        Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                        alert.setTitle("Error");

                        alert.show();
                        return;
                    }

                    vehicle = new Truck(name, price, horsepower, mileage, manufacturingYear, cargoBedSize, towingCapacity, payloadCapacity, axleConfiguration);
                }
                case VehicleType.PLANE -> {
                    int wingspan = Integer.parseInt(wingspanField.getText().strip());
                    int cruisingAltitude = Integer.parseInt(altitudeField.getText().strip());
                    int numOfEngines = Integer.parseInt(numOfEnginesField.getText().strip());
                    int passengerCapacity = Integer.parseInt(passengerCapField.getText().strip());
                    LandingGearConfig landingGearConfig = LandingGearConfig.fromDataName(landingGearConfigDropdown.getValue().strip().toUpperCase());

                    if (wingspan <= 0) {
                        String errorMessage = "Wingspan must be greater than 0!";

                        Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                        alert.setTitle("Error");

                        alert.show();
                        return;
                    }
                    if (cruisingAltitude <= 0) {
                        String errorMessage = "Cruising Altitude must be greater than 0!";

                        Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                        alert.setTitle("Error");

                        alert.show();
                        return;
                    }
                    if (numOfEngines <= 0) {
                        String errorMessage = "Number of engines must be greater than 0!";

                        Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                        alert.setTitle("Error");

                        alert.show();
                        return;
                    }
                    if (passengerCapacity <= 0) {
                        String errorMessage = "Passenger capacity must be greater than 0!";

                        Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                        alert.setTitle("Error");

                        alert.show();
                        return;
                    }

                    vehicle = new Plane(name, price, horsepower, mileage, manufacturingYear, wingspan, cruisingAltitude, numOfEngines, passengerCapacity, landingGearConfig);
                }
            }

            if (vehicle == null) {
                String errorMessage = "Vehicle could not be added!";

                Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
                alert.setTitle("Error");

                alert.show();
                stage.close();
            }

            // Add vehicle to system and reset the list being shown
            manager.addVehicle(vehicle);
            dealershipAppController.applyCurrentFilter();

            stage.close();

        } catch (Exception e) {
            String errorMessage = """
                    Invalid input.
                    1. Inputted a non-number in a number field
                    2. Inputted a decimal in a whole number field
                    3. Did not choose a dropdown option
                    """;

            Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
            alert.setTitle("Error");

            alert.show();
        }
    }

    /**
     * Changes the view format to edit mode.
     *
     * @param vehicle the Vehicle being edited
     */
    public void openEditVehicleFormat(Vehicle vehicle) {
        this.currentVehicle = vehicle;

        addVehicleButton.setVisible(false);
        addVehicleButton.setManaged(false);

        editVehicleButton.setVisible(true);
        editVehicleButton.setManaged(true);

        vehicleTypeDropdown.setVisible(false);
        vehicleTypeDropdown.setManaged(false);

        vehicleTypeLabel.setVisible(false);
        vehicleTypeLabel.setManaged(false);

        // Set field text to vehicle's current info,
        // so user knows what the original info is before editing
        nameField.setText(vehicle.getName());
        priceField.setText(String.valueOf(vehicle.getPrice()));
        horsepowerField.setText(String.valueOf(vehicle.getHorsepower()));
        mileageField.setText(String.valueOf(vehicle.getMileage()));
        yearField.setText(String.valueOf(vehicle.getManufacturingYear()));
    }

    /**
     * Handles logic when editing a Vehicle's info.
     *
     * @param vehicle the Vehicle being edited
     */
    @FXML
    public void handleEditVehicle(Vehicle vehicle) {
        try {
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            int horsepower = Integer.parseInt(horsepowerField.getText());
            int mileage = Integer.parseInt(mileageField.getText());
            int manufacturingYear = Integer.parseInt(yearField.getText());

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

            manager.editVehicleName(vehicle, name);
            manager.editVehiclePrice(vehicle, price);
            manager.editVehicleHorsepower(vehicle, horsepower);
            manager.editVehicleMileage(vehicle, mileage);
            manager.editVehicleManufacturingYear(vehicle, manufacturingYear);

            dealershipAppController.applyCurrentFilter();
            stage.close();
        } catch (Exception e) {
            String errorMessage = """
                    Invalid input.
                    1. Inputted a non-number in a number field
                    2. Inputted a decimal in a whole number field
                    3. Did not choose a dropdown option
                    """;

            Alert alert = new Alert(Alert.AlertType.WARNING, errorMessage);
            alert.setTitle("Error");

            alert.show();
        }
    }

    /**
     * Handles logic when a vehicle type option is chosen in the dropdown
     */
    @FXML
    public void handleTypeChosen() {
        VehicleType selectedType = VehicleType.fromDataName(vehicleTypeDropdown.getValue().toUpperCase());

        showTypeSpecificFields(selectedType);
    }

    /**
     * Shows the fields for specific vehicle types when a vehicle type is chosen
     *
     * @param selectedType the selected VehicleType
     */
    private void showTypeSpecificFields(VehicleType selectedType) {
        switch (selectedType) {
            case CAR -> {
                motorcycleFieldsGroup.setManaged(false);
                motorcycleFieldsGroup.setVisible(false);

                truckFieldsGroup.setManaged(false);
                truckFieldsGroup.setVisible(false);

                planeFieldsGroup.setManaged(false);
                planeFieldsGroup.setVisible(false);

                carFieldsGroup.setManaged(true);
                carFieldsGroup.setVisible(true);
            }
            case MOTORCYCLE -> {
                carFieldsGroup.setManaged(false);
                carFieldsGroup.setVisible(false);

                truckFieldsGroup.setManaged(false);
                truckFieldsGroup.setVisible(false);

                planeFieldsGroup.setManaged(false);
                planeFieldsGroup.setVisible(false);

                motorcycleFieldsGroup.setManaged(true);
                motorcycleFieldsGroup.setVisible(true);
            }
            case TRUCK -> {
                carFieldsGroup.setManaged(false);
                carFieldsGroup.setVisible(false);

                motorcycleFieldsGroup.setManaged(false);
                motorcycleFieldsGroup.setVisible(false);

                planeFieldsGroup.setManaged(false);
                planeFieldsGroup.setVisible(false);

                truckFieldsGroup.setManaged(true);
                truckFieldsGroup.setVisible(true);
            }
            case PLANE -> {
                carFieldsGroup.setManaged(false);
                carFieldsGroup.setVisible(false);

                motorcycleFieldsGroup.setManaged(false);
                motorcycleFieldsGroup.setVisible(false);

                truckFieldsGroup.setManaged(false);
                truckFieldsGroup.setVisible(false);

                planeFieldsGroup.setManaged(true);
                planeFieldsGroup.setVisible(true);
            }
        }
    }
}
