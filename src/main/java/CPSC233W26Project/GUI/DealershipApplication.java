package CPSC233W26Project.GUI;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class DealershipApplication extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        List<String> args = getParameters().getRaw();
        FXMLLoader fxmlLoader = new FXMLLoader(DealershipApplication.class.getResource("DealershipApp.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1280, 750);
        primaryStage.setTitle("Vehicle Dealership");
        DealershipAppController controller = fxmlLoader.getController();
        controller.initData(args);
        primaryStage.setScene(scene);
        primaryStage.show();
    }


}
