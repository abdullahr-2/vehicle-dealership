module CPSC233W26Project {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires javafx.graphics;

    exports CPSC233W26Project.GUI;
    opens CPSC233W26Project.GUI to javafx.fxml;
}