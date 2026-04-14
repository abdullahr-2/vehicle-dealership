package CPSC233W26Project.GUI;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import java.io.IOException;

/**
 * Used for generatively creating vehicle rows for info
 */
public class VehicleRowCreator {

    /**
     * Given a vehicleID and an array of String with the vehicle's info,
     * creates a row of labels with the info given.
     *
     * @param vehicleID the Vehicle ID
     * @param vehicleInfo the array of Strings associated with the vehicle
     * @return the newly created vehicle info row
     */
    public static Node createRow(int vehicleID, String[] vehicleInfo) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    VehicleRowCreator.class.getResource("VehicleRow.fxml")
            );

            Node row = loader.load();

            VehicleRowController controller = loader.getController();
            controller.setData(vehicleID, vehicleInfo);
            row.setOnMouseEntered(event -> row.setStyle("-fx-background-color: #e0e0e0;"));
            row.setOnMouseExited(event -> row.setStyle("-fx-background-color: transparent;"));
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
                    VehicleRowCreator.class.getResource("VehicleRow.fxml")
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
