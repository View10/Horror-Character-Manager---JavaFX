package kevin.horror_character;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import kevin.horror_character.model.*;

import java.util.ArrayList;

public class Data {
    public static ArrayList<HorrorCharacter> horrorCharacters = new ArrayList<HorrorCharacter>() {{
        add(new Skeleton());
        add(new Werewolf());
        add(new Zombie());
        add(new Vampire());
    }};

    public static ArrayList<HorrorCharacter> getHorrorCharacters() {
        return horrorCharacters;
    }

    public static void setHorrorCharacters(ArrayList<HorrorCharacter> horrorCharacters) {
        Data.horrorCharacters = horrorCharacters;
    }

    public static void addHorrorCharacter(String type, String name, int health, boolean canTransform, ArrayList<Vulnerability> vulnerabilities){
        switch (type){
            case "Zombie":
                Data.horrorCharacters.add(new Zombie(name, health, canTransform, vulnerabilities));
                break;
            case "Vampire":
                Data.horrorCharacters.add(new Vampire(name, health, canTransform, vulnerabilities));
                break;
            case "Werewolf":
                Data.horrorCharacters.add(new Werewolf(name, health, canTransform, vulnerabilities));
                break;
            case "Skeleton":
                Data.horrorCharacters.add(new Skeleton(name, health, canTransform, vulnerabilities));
                break;
        }
    }

    public static ObservableList<HorrorCharacter> getData(){
        return FXCollections.observableArrayList(Data.horrorCharacters);
    }
}
