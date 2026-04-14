package CPSC233W26Project.GUI;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class DealershipApplication extends Application {
    @Override
    public void start(Stage primaryStage) throws IOException {
        getParameters().getRaw();

        FXMLLoader fxmlLoader = new FXMLLoader(DealershipApplication.class.getResource("DealershipApp.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1280, 720);
        primaryStage.setTitle("Vehicle Dealership");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
