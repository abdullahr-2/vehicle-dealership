package dealership.GUI;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import dealership.*;
import dealership.vehicles.*;
import dealership.enums.*;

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
