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
import javafx.scene.input.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/*
 * April 15, 2026
 *
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 *
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 *
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

/**
 * CPSC 233 Project GUI file.
 * <p>
 * Manages the main Dealership App Controller.
 * Users can add, edit, and delete vehicles. From these vehicles, specific outputs such as average, ranking,
 * and comparisons can be displayed as statistics.
 * <p>
 * Users can choose to save any inputted data as a CSV file, and they can also load valid pre-existing CSV files.
 */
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
    private VBox statisticsGroup;

    private static final VehicleManager manager = VehicleManager.getInstance();

    // Filter chosen in the search dropdown options
    private String currentFilter = "ALL VEHICLES";

    private static final String[] SEARCH_OPTIONS = { "All Vehicles", "Car", "Motorcycle", "Truck", "Plane", "Specific" };

    private File openedFile;

    /**
     * Given args, handles how those args are processes.
     * If the args are valid (a single file is passed), the data associated with that arg
     * will be loaded into the system.
     *
     * @param args Files to load
     */
    public void initData(List<String> args){
        if (args == null || args.isEmpty()) {
            statusLabel.setText("No file provided. No data loaded!");
            return;
        }

        if (args.size() != 1) {
            statusLabel.setText("Too many arguments provided. No data loaded!");
            return;
        }

        File file = new File(args.getFirst());
        if(!file.exists() || !file.isFile()) {
            statusLabel.setText("World file not found: " + args.getFirst());
            return;
        }

        openFile(file, true);
    }

    /**
     * Set initial settings for the main dealership controller.
     */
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
            if (!manager.getVehiclesList().isEmpty()) {
                setStatisticsGroupVisible(true);
            }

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
     * Helper function that sets statistics group visible or not.
     *
     * @param visible is true if setting visible, false otherwise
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
                searchBarVisibility(false);

                filtered.addAll(allVehicles);
            }
            case "CAR" -> {
                // Make search bar invisible
                searchBarVisibility(false);

                for (Vehicle vehicle : allVehicles) {
                    if (vehicle instanceof Car) {
                        filtered.add(vehicle);
                    }
                }
            }
            case "MOTORCYCLE" -> {
                // Make search bar invisible
                searchBarVisibility(false);

                for (Vehicle vehicle : allVehicles) {
                    if (vehicle instanceof Motorcycle) {
                        filtered.add(vehicle);
                    }
                }
            }
            case "TRUCK" -> {
                // Make search bar invisible
                searchBarVisibility(false);

                for (Vehicle vehicle : allVehicles) {
                    if (vehicle instanceof Truck) {
                        filtered.add(vehicle);
                    }
                }
            }
            case "PLANE" -> {
                // Make search bar invisible
                searchBarVisibility(false);

                for (Vehicle vehicle : allVehicles) {
                    if (vehicle instanceof Plane) {
                        filtered.add(vehicle);
                    }
                }
            }
            case "SPECIFIC" -> {
                // Make search bar visible
                searchBarVisibility(true);

                Vehicle foundVehicle = handleSpecificSearch(allVehicles);

                if (foundVehicle != null) {
                    filtered.add(foundVehicle);
                }
            }
        }

        refreshVehiclesList(filtered);
    }

    /**
     * Helper function to set visibility of search bar.
     *
     * @param visible is true if setting search bar visible, false otherwise
     */
    private void searchBarVisibility(boolean visible) {
        searchBar.setVisible(visible);
        searchBar.setManaged(visible);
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

    /**
     * Displays the counts of total and all vehicle types in the details text area.
     */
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
     * Displays the average mileage in the details text area.
     */
    @FXML
    private void displayAverageMileage() {
        double averageMileage = manager.getAverageMileage();

        detailsTextArea.setText(String.format("Average Mileage: %.0f", averageMileage));
    }

    /**
     * Displays the average price in the details text area.
     */
    @FXML
    private void displayAveragePrice() {
        double averagePrice = manager.getAveragePrice();

        detailsTextArea.setText(String.format("Average Price: $%.2f", averagePrice));
    }

    /**
     * Displays the price-to-performance ratio of every registered vehicle in the details text area.
     */
    @FXML
    private void displayPriceToPerformanceRatios() {
        ArrayList<Vehicle> allVehicles = manager.getVehiclesList();

        StringBuilder displayString = new StringBuilder("Price-to-Performance ratios: \n");

        for (Vehicle vehicle : allVehicles) {
            String name = vehicle.getName();
            int id = vehicle.getVehicleID();
            double priceToPerformance = manager.getPriceToHorsepowerRatio(vehicle);

            String line = String.format("%s(%d): %.2f %n", name, id, priceToPerformance);

            displayString.append(line);
        }

        detailsTextArea.setText(String.valueOf(displayString));
    }

    /**
     * Displays the top three most EXPENSIVE vehicles in the details text area.
     */
    @FXML
    private void displayTop3Expensive() {
        ArrayList<Integer> top3IDs = manager.getIDTopOrBottomPrice(3, true);

        StringBuilder displayString = new StringBuilder("Top 3 most expensive vehicles: \n");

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
     * Displays the top three CHEAPEST vehicles in the details text area.
     */
    @FXML
    private void displayTop3Cheapest() {
        ArrayList<Integer> top3IDs = manager.getIDTopOrBottomPrice(3, false);

        StringBuilder displayString = new StringBuilder("Top 3 cheapest vehicles: \n");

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
     * Displays the top 3 NEWEST vehicles in the details text area.
     */
    @FXML
    private void displayTop3Newest() {
        ArrayList<Integer> top3IDs = manager.getIDTopOrBottomManufacturingYear(3, true);

        StringBuilder displayString = new StringBuilder("Top 3 newest vehicles: \n");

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
     * Displays the top 3 OLDEST vehicles in the details text area.
     */
    @FXML
    private void displayTop3Oldest() {
        ArrayList<Integer> top3IDs = manager.getIDTopOrBottomManufacturingYear(3, false);

        StringBuilder displayString = new StringBuilder("Top 3 oldest vehicles: \n");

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
     * Displays the top 3 vehicles with the HIGHEST horsepower in the details text area.
     */
    @FXML
    private void displayTop3Horsepowers() {
        ArrayList<Integer> top3IDs = manager.getIDTopOrBottomHorsepower(3, true);

        StringBuilder displayString = new StringBuilder("Top 3 horsepower vehicles: \n");

        if (top3IDs.isEmpty()) {
            return;
        }

        // Counter for listing the top 3
        int counter = 0;
        for (int id : top3IDs) {
            Vehicle vehicle = manager.getVehicle(id);
            String name = vehicle.getName();
            int horsepower = vehicle.getHorsepower();

            String line = String.format("%d. %s(%d): %d %n", ++counter, name, id, horsepower);

            displayString.append(line);
        }

        detailsTextArea.setText(String.valueOf(displayString));
    }

    /**
     * Displays the top 3 vehicles with the LOWEST horsepower in the details text area.
     */
    @FXML
    private void displayBottom3Horsepowers() {
        ArrayList<Integer> top3IDs = manager.getIDTopOrBottomHorsepower(3, false);

        StringBuilder displayString = new StringBuilder("Bottom 3 horsepower vehicles: \n");

        if (top3IDs.isEmpty()) {
            return;
        }

        // Counter for listing the top 3
        int counter = 0;
        for (int id : top3IDs) {
            Vehicle vehicle = manager.getVehicle(id);
            String name = vehicle.getName();
            int horsepower = vehicle.getHorsepower();

            String line = String.format("%d. %s(%d): %d %n", ++counter, name, id, horsepower);

            displayString.append(line);
        }

        detailsTextArea.setText(String.valueOf(displayString));
    }

    /**
     * Displays the top 3 vehicles with the HIGHEST mileages in the details text area.
     */
    @FXML
    private void displayTop3Mileages() {
        ArrayList<Integer> top3IDs = manager.getIDTopOrBottomMileage(3, true);

        StringBuilder displayString = new StringBuilder("Top 3 mileage vehicles: \n");

        if (top3IDs.isEmpty()) {
            return;
        }

        // Counter for listing the top 3
        int counter = 0;
        for (int id : top3IDs) {
            Vehicle vehicle = manager.getVehicle(id);
            String name = vehicle.getName();
            int mileage = vehicle.getMileage();

            String line = String.format("%d. %s(%d): %d %n", ++counter, name, id, mileage);

            displayString.append(line);
        }

        detailsTextArea.setText(String.valueOf(displayString));
    }

    /**
     * Displays the top 3 vehicles with the LOWEST mileages in the details text area.
     */
    @FXML
    private void displayBottom3Mileages() {
        ArrayList<Integer> top3IDs = manager.getIDTopOrBottomMileage(3, false);

        StringBuilder displayString = new StringBuilder("Bottom 3 mileage vehicles: \n");

        if (top3IDs.isEmpty()) {
            return;
        }

        // Counter for listing the top 3
        int counter = 0;
        for (int id : top3IDs) {
            Vehicle vehicle = manager.getVehicle(id);
            String name = vehicle.getName();
            int mileage = vehicle.getMileage();

            String line = String.format("%d. %s(%d): %d %n", ++counter, name, id, mileage);

            displayString.append(line);
        }

        detailsTextArea.setText(String.valueOf(displayString));
    }

    /**
     * Opens the compare statistics window.
     */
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
     * Opens the About pop-up window when called.
     */
    @FXML
    private void openAbout() {
        // Information string to display
        String aboutString = """
                Authors: Gabriel Zenteno | Abdullah Rashid | Kian Natividad
                Email: gabriel.garciazenten@ucalgary.ca | abdullah.rashid1@ucalgary.ca | kian.natividad@ucalgary.ca
                This is a GUI application of our Vehicle Dealership program.
                """;

        // Create a new Information Alert popup window
        Alert alert = new Alert(Alert.AlertType.INFORMATION, aboutString);
        alert.setTitle("About");

        alert.show();
    }

    /**
     * Exits the entire application when called.
     */
    @FXML
    private void handleQuit() {
        Platform.exit();
    }

    /**
     * Handles the file choosing process.
     *
     * @param overrideData true if current data should be overridden, false otherwise
     */
    private void openFileDialog(boolean overrideData) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text File", "*.txt"));
        File selectedFile = fileChooser.showOpenDialog(null);
        openFile(selectedFile, overrideData);
    }

    /**
     * Handles the loading of a file given a file argument.
     *
     * @param file the File being loaded
     * @param overrideData true if current data should be overridden, false otherwise
     */
    private void openFile(File file, boolean overrideData){
        if (file != null) {
            Reader.readFile(file, manager);

            refreshVehiclesList(manager.getVehiclesList());
            setStatisticsGroupVisible(true);

            statusLabel.setText("File opened: " + file);

            // Opened file should not change if only adding new data and not overriding current data
            if (overrideData) {
                openedFile = file;
            }
        } else {
            statusLabel.setText("No file chosen!");
        }
    }

    /**
     * Runs the file loading process when invoked.
     * <p>
     * Deletes all current data in the system and overrides with file data.
     */
    @FXML
    private void openFileAction() {
        boolean overrideData = true;

        try {
            // Clears all vehicles in list not add, but open one file
            manager.resetData();
            openFileDialog(overrideData);
        } catch(Exception e) {
            statusLabel.setText("Error: Could not open file!");
        }
    }

    /**
     * Runs the file loading process when invoked.
     * <p>
     * Does not delete current data in the system, file data is added to current data instead.
     */
    @FXML
    private void addFromMenuAction() {
        boolean overrideData = false;

        try {
            openFileDialog(overrideData);
        } catch (Exception e) {
            statusLabel.setText("Error: Could not open file!");
        }
    }

    /**
     * Saves all current data to the currently opened file when invoked.
     */
    @FXML
    private void saveMenuAction(){
        if (openedFile != null) {
            try {
                if (!manager.getVehiclesList().isEmpty()) {
                    Writer.saveFile(openedFile, manager);
                    statusLabel.setText("File saved to " + openedFile.getAbsoluteFile());
                } else {
                    statusLabel.setText("There are no vehicles to save!");
                }

            } catch (Exception e) {
                statusLabel.setText("Failed to save file!");
            }
        } else {
            saveAsMenuAction(); // Automatically run 'Save as' if current file is null
        }
    }

    /**
     * Saves all current data to a chosen file when invoked.
     */
    @FXML
    private void saveAsMenuAction(){
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save As");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text File", "*.txt"));
        File selectedFile = fileChooser.showSaveDialog(null);

        if (selectedFile != null) {
            try {
                if (!manager.getVehiclesList().isEmpty()) {
                    Writer.saveFile(selectedFile, manager);
                    statusLabel.setText("File saved to " + selectedFile);
                } else {
                    statusLabel.setText("There are no vehicles to save!");
                }
            }catch (Exception e){
                statusLabel.setText("Error: Could not save file");
            }
        } else {
            statusLabel.setText("Save cancelled.");
        }
    }

    /**
     * Handles the event when a file is dropped onto the application.
     * This method retrieves the file from the Dragboard and attempts to load it.
     * <p>
     * Function was copied from CPSC 233 W26 Assignment 3.
     *
     * @param event the DragEvent triggered when a file is dropped
     */
    @FXML
    private void loadDrag(DragEvent event) {
        // Retrieve the dragboard which contains the data being dragged
        Dragboard db = event.getDragboard();

        // Check if dragboard contains files
        if (!db.hasFiles()) {
            return;
        }

        // Get the first file from the list of dragged files, and load it
        File draggedFile = db.getFiles().getFirst();
        openFile(draggedFile, true);
    }

    /**
     * Handles the drag-over event, allowing files to be dragged into the application.
     * This method enables the transfer mode so the drop can occur.
     * <p>
     * Function was copied from CPSC 233 W26 Assignment 3.
     *
     * @param event the DragEvent triggered when a file is dragged over the component
     */
    @FXML
    private void allowDrag(DragEvent event) {
        event.acceptTransferModes(TransferMode.LINK);
    }
}
