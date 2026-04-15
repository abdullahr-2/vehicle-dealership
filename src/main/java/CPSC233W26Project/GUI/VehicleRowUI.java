package CPSC233W26Project.GUI;

import CPSC233W26Project.vehicles.Vehicle;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import java.io.IOException;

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
 * Used for generatively creating vehicle rows for info and changing the vehicle row UI.
 */
public class VehicleRowUI {

    /**
     * Given a vehicleID and an array of String with the vehicle's info,
     * creates a row of labels with the info given.
     * <p>
     * Also handles hove logic.
     *
     * @param vehicle the vehicle having its info stored in the row
     * @param appController reference to the main app controller
     * @return the newly created vehicle info row
     */
    public static Node createRow(Vehicle vehicle, DealershipAppController appController) {
        try {
            if (vehicle == null) {
                return null;
            }

            FXMLLoader loader = new FXMLLoader(
                    VehicleRowUI.class.getResource("VehicleRow.fxml")
            );

            Node row = loader.load();

            VehicleRowController rowController = loader.getController();
            rowController.setData(vehicle);

            if (appController != null) {
                row.setOnMouseEntered(mouseEvent -> {
                    row.setStyle("-fx-background-color: #e0e0e0;");

                    String details = rowController.getSpecialInfo(vehicle);
                    appController.setDetailsArea(details);
                });

                row.setOnMouseExited(mouseEvent -> {
                    row.setStyle("-fx-background-color: transparent;");
                });

                row.setOnMouseClicked(mouseEvent -> {
                    appController.handleRowClick(vehicle);
                });
            }

            return row;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Creates the vehicle info header
     *
     * @return the info header node
     */
    public static Node createHeader() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    VehicleRowUI.class.getResource("VehicleRow.fxml")
            );

            Node row = loader.load();

            VehicleRowController controller = loader.getController();
            controller.setHeader();

            return row;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
