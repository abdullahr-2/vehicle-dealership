package CPSC233W26Project.GUI;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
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
 * This is the main entry point for the dealership GUI application.
 * This can be run with a valid CSV file as an argument, which loads the file into the system.
 * Or, it can be run without a file and just have a fresh load,
 */
public class DealershipApplication extends Application {

    /**
     * Launches the JavaFX application.
     *
     * @param args command line arguments passed to the program
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Runs the main application GUI.
     *
     * @param primaryStage the main application stage
     * @throws IOException if the FXML file cannot be loaded
     */
    @Override
    public void start(Stage primaryStage) throws IOException {
        primaryStage.setTitle("Vehicle Dealership");

        List<String> args = getParameters().getRaw();

        FXMLLoader fxmlLoader = new FXMLLoader(DealershipApplication.class.getResource("DealershipApp.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1280, 750);

        DealershipAppController controller = fxmlLoader.getController();

        controller.initData(args);

        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
