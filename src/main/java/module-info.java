module dealership {
    requires javafx.controls;
    requires javafx.fxml;

    exports dealership.GUI;
    opens dealership.GUI to javafx.fxml;
}