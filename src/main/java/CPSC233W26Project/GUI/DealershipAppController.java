package CPSC233W26Project.GUI;

import CPSC233W26Project.util.Reader;
import CPSC233W26Project.vehicles.Vehicle;
import CPSC233W26Project.vehicles.VehicleManager;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class DealershipAppController {

    @FXML
    private Button addVehicleButton;

    @FXML
    private Button editVehicleButton;

    @FXML
    private Button removeVehicleButton;

    @FXML
    private TextField searchBar;

    @FXML
    private ComboBox<String> searchDropdown;

    @FXML
    private VBox infoTable;

    private static final VehicleManager manager = VehicleManager.getInstance();

    @FXML
    public void initialize() {
        refreshVehiclesList();

        String[] searchOptions = { "All Vehicles", "Car", "Motorcycle", "Truck", "Plane", "Specific" };
        searchDropdown.getItems().addAll(searchOptions);

        // Set search bar invisible at the start
        searchBar.setManaged(false);
        searchBar.setVisible(false);
    }

    /**
     * Clears the current vehicle lists and creates a new list with all available vehicle info
     */
    public void refreshVehiclesList() {
        // Clear old rows
        infoTable.getChildren().clear();

        // Re-add header row
        infoTable.getChildren().add(VehicleRowCreator.createHeader());

        // Add all vehicles
        for (Vehicle vehicle : manager.getVehiclesList()) {
            infoTable.getChildren().add(VehicleRowCreator.createRow(vehicle.getVehicleID(), vehicle.exportFields()));
        }
    }

    @FXML
    public void openAddWindow() {
        try {
            FXMLLoader loader = new FXMLLoader(AddController.class.getResource("AddView.fxml"));

            Parent root = loader.load();

            // Find AddController and set the entity type to the selected
            AddController controller = loader.getController();

            Stage stage = new Stage();

            controller.setStage(stage); // Sends a reference of the current stage to the controller;
            controller.setDealershipAppController(this); // Pass reference of this controller to the add controller

            stage.setTitle("Add Vehicle");
            stage.setScene(new Scene(root));

            stage.initModality(Modality.APPLICATION_MODAL); // User cannot click on other windows until add view is closed
            stage.showAndWait(); // Window stays open until user closes

        } catch (IOException e) {
            return;
        }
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

    /**
     * Exits the entire application when called
     */
    @FXML
    private void handleQuit() {
        Platform.exit();
    }


    @FXML
    private void openFileAction(){
        try{
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Open File");
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text File", "*.txt"));
            File file = fileChooser.showOpenDialog(null);
            Reader.readFile(file,manager);
            showInfo();
        }catch(Exception e){
            return;
        }

    }

    private void showInfo(){
        for(Vehicle vehicle: manager.getVehiclesList()){
            Node node=VehicleRowCreator.createRow(vehicle.getVehicleID(),vehicle.exportFields());
            infoTable.getChildren().add(node);
        }
    }



}
