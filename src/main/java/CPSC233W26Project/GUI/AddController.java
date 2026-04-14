package CPSC233W26Project.GUI;

import CPSC233W26Project.enums.VehicleType;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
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

    private ComboBox<String> bodyStyleDropdown;

    private ComboBox<String> transmissionTypeDropdown;

    /**
     * Initialize vehicle field dropdown values
     */
    @FXML
    public void initialize() {
        String[] vehicleTypeOptions = { "Car", "Motorcycle", "Truck", "Plane" };
        vehicleTypeDropdown.getItems().addAll(vehicleTypeOptions);
        vehicleTypeDropdown.setOnAction(event -> {addSpecialFields(vehicleTypeDropdown.getValue());});
        resetSpecial();
        bodyStyleDropdown=new ComboBox<>();
        transmissionTypeDropdown=new ComboBox<>();
        bodyStyleDropdown.getItems().addAll("Sedan", "Hatchback", "SUV", "Van", "Sport");
        transmissionTypeDropdown.getItems().addAll("Manual", "Automatic");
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


    void addSpecialFields(String type) {
        switch (type) {
            case "Car"->{
                carSpecial();
            }
            case "Motorcycle"->{motorcycleSpecial();}
            case "Truck"->{truckSpecial();}
            case "Plane"->{planeSpecial();}
            default -> {resetSpecial();}
        }
    }


    @FXML
    private HBox hbox;
    @FXML
    private Label specialLabelOne;
    @FXML
    private Label specialLabelTwo;
    @FXML
    private Label specialLabelThree;
    @FXML
    private Label specialLabelFour;
    @FXML
    private Label specialLabelFive;

    private void resetSpecial(){
        specialLabelOne.setVisible(false);
        specialLabelTwo.setVisible(false);
        specialLabelThree.setVisible(false);
        specialLabelFour.setVisible(false);
        specialLabelFive.setVisible(false);
    }

    private void carSpecial(){
        setFiveSpecial();
        specialLabelOne.setText("Body Style");
        specialLabelTwo.setText("Number of Doors");
        specialLabelThree.setText("Seating Capacity");
        specialLabelFour.setText("Trunk Capacity");
        specialLabelFive.setText("Transmission Type");
        hbox.getChildren().add(bodyStyleDropdown);
    }

    void setFourSpecial(){
        specialLabelOne.setVisible(true);
        specialLabelTwo.setVisible(true);
        specialLabelThree.setVisible(true);
        specialLabelFour.setVisible(true);
        specialLabelFive.setVisible(false);
    }

    void setFiveSpecial(){
        setFourSpecial();
        specialLabelFive.setVisible(true);
    }

    private void motorcycleSpecial(){
        setFourSpecial();
        specialLabelOne.setText("Handle Bar Style");
        specialLabelTwo.setText("Seat Height");
        specialLabelThree.setText("Wheel Base");
        specialLabelFour.setText("Fairing Type");
    }

    private void planeSpecial(){
        setFiveSpecial();
        specialLabelOne.setText("Wingspan");
        specialLabelTwo.setText("Cruising altitude");
        specialLabelThree.setText("Number of engines");
        specialLabelFour.setText("Passenger Capacity");
        specialLabelFive.setText("Landing Gear Configuration");
    }

    private void truckSpecial(){
        setFiveSpecial();
        specialLabelOne.setText("Cargo bed size");
        specialLabelTwo.setText("Towing capacity");
        specialLabelThree.setText("Payload Capacity");
        specialLabelFour.setText("Axle configuration");
    }


}
