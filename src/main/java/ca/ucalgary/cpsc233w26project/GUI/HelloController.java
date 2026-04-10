package ca.ucalgary.cpsc233w26project.GUI;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ca.ucalgary.cpsc233w26project.*;
import ca.ucalgary.cpsc233w26project.vehicles.*;
import ca.ucalgary.cpsc233w26project.enums.*;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    protected void loadMenu() {

    }
}
