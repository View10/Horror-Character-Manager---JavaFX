package kevin.horror_character.model;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

import java.util.ArrayList;

/**
 * This class represents a Shared.Vampire as a Horror Character
 *
 * @see HorrorCharacter
 * @see Vulnerability
 * @see Transformable
 * @author Kevin Lourenço
 * @version 1.0
 */
public class Vampire extends HorrorCharacter implements Transformable{

    /**
     * Constructor 1
     * Doesn't take any parameters
     */
    public Vampire(){
        this.name = new SimpleStringProperty("Vlad");
        this.health = new SimpleIntegerProperty(100);
        this.isTransformed = false;
        this.vulnerabilities = new ArrayList<>() {{
                add(Vulnerability.HOLY_WATER);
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
    public Vampire(String name, int health, boolean isTransformed, ArrayList<Vulnerability> vulnerabilities){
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
        System.out.println(name + " bit you and is sucking your blood!");
    }

    /**
     * Prints how the character fled
     */
    @Override
    public void flee() {
        System.out.println(name + " turned into a bat and flew away...");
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
            ts = "Bat Form";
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
            System.out.println(name + " transformed into a humanoid form.");
            isTransformed = false;
        }else {
            System.out.println(name + " transformed into a bat.");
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
