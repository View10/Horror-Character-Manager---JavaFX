package kevin.horror_character.model;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * The HorrorCharacter class represents a Horror Character/Monster
 *
 * @author Kevin Lourenço
 * @version 1.0
 */
public abstract class HorrorCharacter {
    protected SimpleStringProperty name;
    protected SimpleIntegerProperty health;
    ArrayList<Vulnerability> vulnerabilities;
    boolean isTransformed;

    //Getters and Setters
    public String getName() {
        return name.get();
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public SimpleStringProperty nameProperty(){
        return name;
    }

    public int getHealth() {
        return health.get();
    }

    public void setHealth(int health) {
        this.health.set(health);
    }

    public SimpleIntegerProperty healthProperty(){
        return health;
    }

    /**
     * Allows the Horror Character to attack
     */
    public abstract void attack();

    /**
     * Allows the Horror Character to flee
     */
    public abstract void flee();

    /**
     * Returns a list of all the Horror Characters vulnerabilities
     *
     * @return An array with the Horror Character vulnerabilities
     */
    public abstract ArrayList<Vulnerability> getVulnerabilities();

    public String getCanTransform(){
        if (this instanceof Transformable){
            return "Yes";
        }else {
            return "No";
        }
    }

    public String getType(){
        return this.getClass().getSimpleName();
    }

    public String getVulnerabilitiesHasString(){
        String vs = "";

        for (int i = 0; i < vulnerabilities.size(); i++){
            if (i == vulnerabilities.size()-1){
                vs += vulnerabilities.get(i);
            }else {
                vs += vulnerabilities.get(i) + ", ";
            }
        }

        return vs;
    }

    /**
     * Returns information of the Horror Character
     *
     * @return Horror Character information
     */
    @Override
    public String toString() {
        String info = "Name: " + name + "\n" +
                "Health Points: " + health + "\n" +
                "Vulnerabilities: " + vulnerabilities + "\n";

        return info;
    }
}
