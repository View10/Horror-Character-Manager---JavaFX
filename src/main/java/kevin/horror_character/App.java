package kevin.horror_character;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application{
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("view-1.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 810, 316);
        stage.setTitle("Horror Character Manager");
        stage.setScene(scene);
        stage.show();
    }
}
