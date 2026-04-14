package CPSC233W26Project.GUI;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * Controller for vehicle info rows
 */
public class VehicleRowController {
    @FXML
    private Label idLabel;
    @FXML
    private Label typeLabel;
    @FXML
    private Label nameLabel;
    @FXML
    private Label priceLabel;
    @FXML
    private Label horsepowerLabel;
    @FXML
    private Label mileageLabel;
    @FXML
    private Label yearLabel;
    @FXML
    private Label specialLabel;

    public void setData(int id, String[] vehicleInfo) {
        idLabel.setText(String.valueOf(id));
        typeLabel.setText(vehicleInfo[0]);
        nameLabel.setText(vehicleInfo[1]);
        priceLabel.setText(vehicleInfo[2]);
        horsepowerLabel.setText(vehicleInfo[3]);
        mileageLabel.setText(vehicleInfo[4]);
        yearLabel.setText(vehicleInfo[5]);
        specialLabel.setText("Hover to see");
    }

    /**
     * Change the text labels for info header
     */
    public void setHeader() {
        idLabel.setText("ID");
        idLabel.setStyle("-fx-font-weight: bold;");
        typeLabel.setText("Type");
        typeLabel.setStyle("-fx-font-weight: bold;");
        nameLabel.setText("Name");
        nameLabel.setStyle("-fx-font-weight: bold;");
        priceLabel.setText("Price");
        priceLabel.setStyle("-fx-font-weight: bold;");
        horsepowerLabel.setText("Horsepower");
        horsepowerLabel.setStyle("-fx-font-weight: bold;");
        mileageLabel.setText("Mileage");
        mileageLabel.setStyle("-fx-font-weight: bold;");
        yearLabel.setText("Year");
        yearLabel.setStyle("-fx-font-weight: bold;");
        specialLabel.setText("Special");
        specialLabel.setStyle("-fx-font-weight: bold;");
    }
}
