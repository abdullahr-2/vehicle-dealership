package CPSC233W26Project.GUI;

import CPSC233W26Project.enums.*;
import CPSC233W26Project.util.*;
import CPSC233W26Project.vehicles.*;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.ArrayList;

public class DealershipAppController {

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

    @FXML
    GridPane grid;

    private static final VehicleManager manager = VehicleManager.getInstance();


    /**
     * Used to create table to display information. Everytime there is a change this function should be run.
     * This is a basis. It can also be changed gfrom table to grid or whatever works. This sis just to hav eit working right now.
     */
    //Definitely Not finished. Will have individual labels still. This is just to work as a basis. Can be edited.
    @FXML
    private void createTable() {
        ArrayList<Vehicle> list = manager.getVehiclesList();
        StringBuilder sb = new StringBuilder();
        grid.getChildren().clear();

        for(Vehicle vehicle:list){
            sb.append(vehicle.toString());
            sb.append("\n");
        }
        Label label = new Label(sb.toString());
        grid.add(label, 0, 0);
    }

    /**
     * Menu open file action. 
     */
    @FXML
    private void openFileAction(){
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text File", "*.txt"));
        File file = fileChooser.showOpenDialog(null);
        Reader.readFile(file,manager);
        createTable();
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
