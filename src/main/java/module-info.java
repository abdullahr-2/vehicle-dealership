module ca.ucalgary.cpsc233w26project {
    requires javafx.controls;
    requires javafx.fxml;

    exports ca.ucalgary.cpsc233w26project.GUI;
    opens ca.ucalgary.cpsc233w26project.GUI to javafx.fxml;
}