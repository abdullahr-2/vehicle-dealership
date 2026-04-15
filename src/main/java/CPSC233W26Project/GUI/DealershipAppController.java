package CPSC233W26Project.GUI;

import CPSC233W26Project.enums.VehicleType;
import CPSC233W26Project.util.*;
import CPSC233W26Project.vehicles.*;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DealershipAppController {

    @FXML
    private Button addVehicleButton;

    @FXML
    private RadioButton editVehicleRadio;

    @FXML
    private RadioButton removeVehicleRadio;

    @FXML
    private TextField searchBar;

    @FXML
    private ComboBox<String> searchDropdown;

    @FXML
    private VBox infoTable;

    @FXML
    private Label statusLabel;

    // Statistics
    @FXML
    private TextArea detailsTextArea;

    @FXML
    private Group statisticsGroup;

    private static final VehicleManager manager = VehicleManager.getInstance();

    // Filter chosen in the search dropdown options
    private String currentFilter = "ALL VEHICLES";

    private static final String[] SEARCH_OPTIONS = { "All Vehicles", "Car", "Motorcycle", "Truck", "Plane", "Specific" };

    private File openedFile;

    public void initData(List<String> args){
        if(args.size() == 1){
            try{
                File file = new File(args.getFirst());
                openFile(file);
            }catch(Exception e){
                statusLabel.setText("Invalid file in arguments");
            }
        }
    }

    @FXML
    public void initialize() {
        refreshVehiclesList(manager.getVehiclesList());

        searchDropdown.getItems().addAll(SEARCH_OPTIONS);

        // Set unnecessary nodes as invisible at the start, and make sure they don't occupy space when invisible
        setStatisticsGroupVisible(false);

        searchBar.setManaged(false);
        searchBar.setVisible(false);

        // Always make sure the current filter is applied when 'Specific' is selected
        searchBar.setOnAction(event -> {
            if (currentFilter.equals("SPECIFIC")) {
                applyCurrentFilter();
            }
        });
    }

    /**
     * Clears the current vehicle lists and creates a new list with the passed vehicles list
     */
    public void refreshVehiclesList(ArrayList<Vehicle> vehiclesList) {
        // Clear old rows
        infoTable.getChildren().clear();

        // Re-add header row
        infoTable.getChildren().add(VehicleRowUI.createHeader());

        // Add all vehicles
        for (Vehicle vehicle : vehiclesList) {
            Node createdRow = VehicleRowUI.createRow(vehicle, this);
            if (createdRow != null) {
                infoTable.getChildren().add(createdRow);
            }
        }
    }

    /**
     * Opens the add vehicle window
     */
    @FXML
    public void openAddWindow() {
        try {
            FXMLLoader loader = new FXMLLoader(CreateVehicleController.class.getResource("CreateVehicleView.fxml"));

            Parent root = loader.load();

            // Find AddController and set the entity type to the selected
            CreateVehicleController controller = loader.getController();

            Stage stage = new Stage();

            controller.setStage(stage); // Sends a reference of the current stage to the controller;
            controller.setDealershipAppController(this); // Pass reference of this controller to the add controller

            stage.setTitle("Add Vehicle");
            stage.setScene(new Scene(root));

            stage.initModality(Modality.APPLICATION_MODAL); // User cannot click on other windows until add view is closed
            stage.showAndWait(); // Window stays open until user closes

            // Upon success in adding, make statistics buttons visible
            setStatisticsGroupVisible(true);

            // Clear details field after adding
            detailsTextArea.clear();
        } catch (IOException e) {
            return;
        }
    }

    /**
     * Opens the edit vehicle window.
     *
     * @param vehicle the Vehicle being edited
     */
    public void openEditWindow(Vehicle vehicle) {
        try {
            FXMLLoader loader = new FXMLLoader(CreateVehicleController.class.getResource("CreateVehicleView.fxml"));

            Parent root = loader.load();

            // Find AddController and set the entity type to the selected
            CreateVehicleController controller = loader.getController();

            Stage stage = new Stage();

            controller.setStage(stage); // Sends a reference of the current stage to the controller;
            controller.setDealershipAppController(this); // Pass reference of this controller to the add controller

            stage.setTitle("Edit Vehicle");
            stage.setScene(new Scene(root));

            controller.openEditVehicleFormat(vehicle);

            stage.initModality(Modality.APPLICATION_MODAL); // User cannot click on other windows until add view is closed
            stage.showAndWait(); // Window stays open until user closes

            // Clear details field after editing
            detailsTextArea.clear();
        } catch (IOException e) {
            return;
        }
    }

    /**
     * Helper function that sets statistics group visible or not
     * @param visible is visible true or false
     */
    private void setStatisticsGroupVisible(boolean visible) {
        statisticsGroup.setVisible(visible);
        statisticsGroup.setManaged(visible);
    }

    /**
     * Handles behaviour when a row is clicked while a radio button (edit or remove) is selected.
     * <p>
     * Changes/deletes vehicles in the system and refreshes the current list.
     *
     * @param vehicle the Vehicle that the row click is affecting
     */
    public void handleRowClick(Vehicle vehicle) {
        if (editVehicleRadio.isSelected()) {
            openEditWindow(vehicle);
        }

        if (removeVehicleRadio.isSelected()) {
            manager.deleteVehicle(vehicle.getVehicleID());
        }

        applyCurrentFilter();
    }

    /**
     * Changes the text in the details area.
     *
     * @param text the text being put in the details area
     */
    public void setDetailsArea(String text) {
        detailsTextArea.setText(text);
    }

    /**
     * Handles behaviour when a search dropdown option is chosen.
     */
    @FXML
    public void handleSearchDropdown() {
        String selected = searchDropdown.getValue();

        if (selected == null) {
            return;
        }

        currentFilter = selected.toUpperCase();

        // Reset list of vehicles being shown
        applyCurrentFilter();
    }

    /**
     * When a filter is chosen in the search dropdown, this will apply that filter
     * and only show the vehicles that fit the filter.
     */
    public void applyCurrentFilter() {
        ArrayList<Vehicle> allVehicles = manager.getVehiclesList();
        ArrayList<Vehicle> filtered = new ArrayList<>();

        switch (currentFilter) {
            case "ALL VEHICLES" -> {
                // Make search bar invisible
                searchBar.setVisible(false);
                searchBar.setManaged(false);

                filtered.addAll(allVehicles);
            }
            case "CAR" -> {
                // Make search bar invisible
                searchBar.setVisible(false);
                searchBar.setManaged(false);

                for (Vehicle vehicle : allVehicles) {
                    if (vehicle instanceof Car) {
                        filtered.add(vehicle);
                    }
                }
            }
            case "MOTORCYCLE" -> {
                // Make search bar invisible
                searchBar.setVisible(false);
                searchBar.setManaged(false);

                for (Vehicle vehicle : allVehicles) {
                    if (vehicle instanceof Motorcycle) {
                        filtered.add(vehicle);
                    }
                }
            }
            case "TRUCK" -> {
                // Make search bar invisible
                searchBar.setVisible(false);
                searchBar.setManaged(false);

                for (Vehicle vehicle : allVehicles) {
                    if (vehicle instanceof Truck) {
                        filtered.add(vehicle);
                    }
                }
            }
            case "PLANE" -> {
                // Make search bar invisible
                searchBar.setVisible(false);
                searchBar.setManaged(false);

                for (Vehicle vehicle : allVehicles) {
                    if (vehicle instanceof Plane) {
                        filtered.add(vehicle);
                    }
                }
            }
            case "SPECIFIC" -> {
                // Make search bar visible
                searchBar.setVisible(true);
                searchBar.setManaged(true);

                Vehicle foundVehicle = handleSpecificSearch(allVehicles);

                if (foundVehicle != null) {
                    filtered.add(foundVehicle);
                }
            }
        }

        refreshVehiclesList(filtered);
    }

    /**
     * Handles the vehicle search when a specific search input is inputted.
     *
     * @param allVehicles the list of all currently registered vehicles
     */
    private Vehicle handleSpecificSearch(ArrayList<Vehicle> allVehicles) {
        String input = searchBar.getText();

        if (input == null) {
            return null;
        }

        // Removes leading/trailing space
        input = input.trim();

        // Validate format
        if (!input.contains(":")) {
            return null;
        }

        // Splits only into 2 parts, in case the name has colon in it
        String[] parts = input.split(":", 2);

        if (parts.length != 2) {
            return null;
        }

        String idPart = parts[0].trim();
        String namePart = parts[1].trim();

        // Validate ID
        int id;
        try {
            id = Integer.parseInt(idPart);
        } catch (NumberFormatException e) {
            return null;
        }

        // Find vehicle
        for (Vehicle vehicle : allVehicles) {
            if (vehicle.getVehicleID() == id && vehicle.getName().trim().equalsIgnoreCase(namePart.trim())) {
                return vehicle;
            }
        }

        return null;
    }

    // **---------- STATISTICS BUTTONS ----------**

    @FXML
    private void displayVehicleCount() {
        String displayFormat = """
                Total: %d
                Car: %d
                Motorcycle: %d
                Truck: %d
                Plane: %d
                """;

        int totalCount = manager.getVehicleCount();
        int carCount = manager.getVehicleCountByType(VehicleType.CAR);
        int motorcycleCount = manager.getVehicleCountByType(VehicleType.MOTORCYCLE);
        int truckCount = manager.getVehicleCountByType(VehicleType.TRUCK);
        int planeCount = manager.getVehicleCountByType(VehicleType.PLANE);

        String result = String.format(displayFormat, totalCount, carCount, motorcycleCount, truckCount, planeCount);

        detailsTextArea.setText(result);
    }

    /**
     * Displays the average mileage in the details text area
     */
    @FXML
    private void displayAverageMileage() {
        double averageMileage = manager.getAverageMileage();

        detailsTextArea.setText(String.format("Average Mileage: %.0f", averageMileage));
    }

    /**
     * Displays the average price in the details text area
     */
    @FXML
    private void displayAveragePrice() {
        double averagePrice = manager.getAveragePrice();

        detailsTextArea.setText(String.format("Average Price: $%.2f", averagePrice));
    }

    /**
     * Displays the top three most expensive vehicles in the details text area
     */
    @FXML
    private void displayTop3Expensive() {
        ArrayList<Integer> top3IDs = manager.getIDTopOrBottomPrice(3, true);

        StringBuilder displayString = new StringBuilder();

        if (top3IDs.isEmpty()) {
            return;
        }

        // Counter for listing the top 3
        int counter = 0;
        for (int id : top3IDs) {
            Vehicle vehicle = manager.getVehicle(id);
            String name = vehicle.getName();
            double price = vehicle.getPrice();

            String line = String.format("%d. %s(%d): $%.2f %n", ++counter, name, id, price);

            displayString.append(line);
        }

        detailsTextArea.setText(String.valueOf(displayString));
    }

    /**
     * Displays the top three cheapest vehicles in the details text area
     */
    @FXML
    private void displayTop3Cheapest() {
        ArrayList<Integer> top3IDs = manager.getIDTopOrBottomPrice(3, false);

        StringBuilder displayString = new StringBuilder();

        if (top3IDs.isEmpty()) {
            return;
        }

        // Counter for listing the top 3
        int counter = 0;
        for (int id : top3IDs) {
            Vehicle vehicle = manager.getVehicle(id);
            String name = vehicle.getName();
            double price = vehicle.getPrice();

            String line = String.format("%d. %s(%d): $%.2f %n", ++counter, name, id, price);

            displayString.append(line);
        }

        detailsTextArea.setText(String.valueOf(displayString));
    }

    /**
     * Displays the top 3 newest vehicles in the details text area
     */
    @FXML
    private void displayTop3Newest() {
        ArrayList<Integer> top3IDs = manager.getIDTopOrBottomManufacturingYear(3, true);

        StringBuilder displayString = new StringBuilder();

        if (top3IDs.isEmpty()) {
            return;
        }

        // Counter for listing the top 3
        int counter = 0;
        for (int id : top3IDs) {
            Vehicle vehicle = manager.getVehicle(id);
            String name = vehicle.getName();
            int manufacturingYear = vehicle.getManufacturingYear();

            String line = String.format("%d. %s(%d): %d %n", ++counter, name, id, manufacturingYear);

            displayString.append(line);
        }

        detailsTextArea.setText(String.valueOf(displayString));
    }

    /**
     * Displays the top 3 oldest vehicles in the details text area
     */
    @FXML
    private void displayTop3Oldest() {
        ArrayList<Integer> top3IDs = manager.getIDTopOrBottomManufacturingYear(3, false);

        StringBuilder displayString = new StringBuilder();

        if (top3IDs.isEmpty()) {
            return;
        }

        // Counter for listing the top 3
        int counter = 0;
        for (int id : top3IDs) {
            Vehicle vehicle = manager.getVehicle(id);
            String name = vehicle.getName();
            int manufacturingYear = vehicle.getManufacturingYear();

            String line = String.format("%d. %s(%d): %d %n", ++counter, name, id, manufacturingYear);

            displayString.append(line);
        }

        detailsTextArea.setText(String.valueOf(displayString));
    }

    @FXML
    private void compareStatistics() {
        // Load the compareStatistics window
        try {
            FXMLLoader loader = new FXMLLoader(CompareStatisticsController.class.getResource("CompareStatistics.fxml"));
            Stage stage = new Stage();

            stage.setTitle("Compare Statistics");
            stage.setScene(new Scene(loader.load()));

            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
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
    private void openFileAction() {
        try{
            //Clears all vehicles in list not add, but open one file
            manager.resetData();
            openFileDialog();
        }catch(Exception e){
            statusLabel.setText("Error: Could not open file");
        }

    }

    @FXML
    private void addFromMenuAction() {
        try {
            openFileDialog();
        } catch (Exception e) {
            statusLabel.setText("Error: Could not open file");
        }
    }

    private void openFileDialog() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text File", "*.txt"));
        File file = fileChooser.showOpenDialog(null);
        openFile(file);
    }


    private void openFile(File file){
        Reader.readFile(file, manager);
        refreshVehiclesList(manager.getVehiclesList());
        setStatisticsGroupVisible(true);
        statusLabel.setText("File Opened");
        openedFile = file;
    }


    @FXML
    private void saveMenuAction(){
        try {
            if (openedFile != null) {
                if (!manager.getVehiclesList().isEmpty()) {
                    Writer.saveFile(openedFile, manager);
                    statusLabel.setText("File Saved to " + openedFile);
                } else {
                    statusLabel.setText("There are no Vehicles to Save");
                }
            } else {
                statusLabel.setText("No file opened to save");
            }
        }catch (Exception e) {
            statusLabel.setText("Error saving file");
        }
    }


    @FXML
    private void saveAsMenuAction(){
        try {
            if (!manager.getVehiclesList().isEmpty()) {
                FileChooser fileChooser = new FileChooser();
                fileChooser.setTitle("Save As");
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text File", "*.txt"));
                File file = fileChooser.showSaveDialog(null);
                Writer.saveFile(file, manager);
                statusLabel.setText("File Saved to " + file);
            } else {
                statusLabel.setText("There are no Vehicles to Save");
            }
        }catch (Exception e){
            statusLabel.setText("Error: Could not save file");
        }
    }


}
