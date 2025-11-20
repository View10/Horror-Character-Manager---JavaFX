package kevin.horror_character;

import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.Stage;
import javafx.util.converter.IntegerStringConverter;
import kevin.horror_character.model.*;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class Controller1 implements Initializable {
    @FXML private Label error;
    @FXML private TableView<HorrorCharacter> table;
    @FXML private TableColumn<HorrorCharacter, String> type;
    @FXML private TableColumn<HorrorCharacter, String> name;
    @FXML private TableColumn<HorrorCharacter, Integer> health;
    @FXML private TableColumn<HorrorCharacter, String> canTransform;
    @FXML private TableColumn<HorrorCharacter, String> vulnerabilities;

    @FXML
    protected void switchToAddScene(ActionEvent e) throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("view-2.fxml"));
        Scene scene = new Scene(root);

        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void deleteSelected() {
        HorrorCharacter selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Data.horrorCharacters.removeIf(h -> h == selected);
            table.getItems().remove(selected);
        }else{
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Something went wrong!");
            alert.setContentText("You must select an item before deleting!");
            alert.showAndWait();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        //setting up each column to get the values from the objects provided to the table
        name.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
        health.setCellValueFactory(cellData -> cellData.getValue().healthProperty().asObject());
        type.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getType()));
        canTransform.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCanTransform()));
        vulnerabilities.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getVulnerabilitiesHasString()));

        //Making the table editable
        table.setEditable(true);
        //Making it editable in real-time
        name.setCellFactory(TextFieldTableCell.forTableColumn());
        name.setOnEditCommit(event -> {
            event.getRowValue().setName(event.getNewValue());
        });

        health.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
        health.setOnEditCommit(event -> {
            event.getRowValue().setHealth(event.getNewValue());
        });

        //Allowing multiple column selections
        //table.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        table.setItems(Data.getData());
    }
}
