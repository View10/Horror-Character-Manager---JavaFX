package kevin.horror_character;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import kevin.horror_character.model.Vulnerability;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class Controller2 implements Initializable {
    Alert alert = new Alert(Alert.AlertType.ERROR);

    @FXML ComboBox<String> type;
    @FXML TextField name;
    @FXML TextField health;
    @FXML ComboBox<String> vul1;
    @FXML ComboBox<String> vul2;
    @FXML ComboBox<String> vul3;
    @FXML ComboBox<String> vul4;
    @FXML Button add;
    @FXML Button cancel;

    @FXML
    protected void switchToMainScene(ActionEvent e) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("view-1.fxml"));
        Scene scene = new Scene(root);

        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void addHorrorCharacter(){
        boolean canTransform = true;
        ArrayList<Vulnerability> v = getVulnerabilities();
        int hp = 0;
        try {
            hp = Integer.parseInt(health.getText());
        } catch (NumberFormatException e) {
            alert.setTitle("Invalid Input");
            alert.setHeaderText("Invalid input for health!");
            alert.setContentText("\"" + health.getText() + "\" is not a number");
            alert.showAndWait();
        }

        if (!type.getSelectionModel().getSelectedItem().equals("Werewolf") && !type.getSelectionModel().getSelectedItem().equals("Vampire")){
            canTransform = false;
        }

        if (!v.isEmpty()){
            Data.addHorrorCharacter(type.getSelectionModel().getSelectedItem(), name.getText(), hp, canTransform, v);
            cancel.fire();
        }else {
            alert.setTitle("OP Horror Character");
            alert.setHeaderText("This Horror Character is too OP!");
            alert.setContentText("You must select at least one vulnerability!");
            alert.showAndWait();
        }
    }

    private ArrayList<Vulnerability> getVulnerabilities(){
        ArrayList<ComboBox<String>> cbx = new ArrayList<>() {{
            add(vul1);
            add(vul2);
            add(vul3);
            add(vul4);
        }};
        ArrayList<Vulnerability> v = new ArrayList<>();

        for (ComboBox<String> c : cbx){
            if (!c.getSelectionModel().getSelectedItem().equals("None")){
                switch (c.getSelectionModel().getSelectedItem()){
                    case "Fire":
                        v.add(Vulnerability.FIRE);
                        break;
                    case "Sunlight":
                        v.add(Vulnerability.SUNLIGHT);
                        break;
                    case "Silver":
                        v.add(Vulnerability.SILVER);
                        break;
                    case "Holy Water":
                        v.add(Vulnerability.HOLY_WATER);
                        break;
                }
            }
        }

        return v;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        type.getItems().addAll("Skeleton", "Vampire", "Zombie", "Werewolf");
        vul1.getItems().addAll("None", "Fire", "Sunlight", "Silver", "Holy Water");
        vul2.getItems().addAll("None", "Fire", "Sunlight", "Silver", "Holy Water");
        vul3.getItems().addAll("None", "Fire", "Sunlight", "Silver", "Holy Water");
        vul4.getItems().addAll("None", "Fire", "Sunlight", "Silver", "Holy Water");
    }
}
