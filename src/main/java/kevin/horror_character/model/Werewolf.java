package kevin.horror_character.model;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

import java.util.ArrayList;

/**
 * This class represents a Shared.Werewolf as a Horror Character
 *
 * @see HorrorCharacter
 * @see Vulnerability
 * @see Transformable
 * @author Kevin Lourenço
 * @version 1.0
 */
public class Werewolf extends HorrorCharacter implements Transformable{

    /**
     * Constructor 1
     * Doesn't take any parameters
     */
    public Werewolf(){
        this.name = new SimpleStringProperty("Van");
        this.health = new SimpleIntegerProperty(120);
        this.isTransformed = true;
        this.vulnerabilities = new ArrayList<>() {{
                add(Vulnerability.SUNLIGHT);
                add(Vulnerability.SILVER);
        }};
    }

    /**
     * Constructor 2
     * @param name - Name of the character
     * @param health - Number of Health points of the character
     * @param isTransformed - Transformation status of the character
     * @param vulnerabilities - List of the characters vulnerabilities
     */
    public Werewolf(String name, int health, boolean isTransformed, ArrayList<Vulnerability> vulnerabilities){
        this.name = new SimpleStringProperty(name);
        this.health = new SimpleIntegerProperty(health);
        this.isTransformed = isTransformed;
        this.vulnerabilities = vulnerabilities;
    }

    /**
     * Prints the attack made by the character
     */
    @Override
    public void attack() {
        System.out.println(name + " slashed you!");
    }

    /**
     * Prints how the character fled
     */
    @Override
    public void flee() {
        System.out.println(name + " jumped away...");
    }

    /**
     * @return Returns a list of the characters vulnerabilities
     */
    @Override
    public ArrayList<Vulnerability> getVulnerabilities() {
        return vulnerabilities;
    }

    /**
     * Changes the characters transformation status from boolean to String
     * @return Returns a String of the current transformation status
     */
    public String isTransformed(){
        String ts = "";

        if (isTransformed){
            ts = "Shared.Werewolf Form";
        }else {
            ts = "Human Form";
        }

        return ts;
    }

    /**
     * Changes the characters transformation status
     */
    @Override
    public void transform() {
        if (isTransformed){
            System.out.println(name + " transformed into a human.");
            isTransformed = false;
        }else {
            System.out.println(name + " transformed into a werewolf.");
            isTransformed = true;
        }
    }

    /**
     * @return Returns a String with the characters information
     */
    @Override
    public String toString() {
        String info = super.toString() + "\n" +
                "Transformation Status: " + isTransformed();

        return info;
    }
}
