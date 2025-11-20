package kevin.horror_character.model;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

import java.util.ArrayList;

/**
 * This class represents a Shared.Zombie as a Horror Character
 *
 * @see HorrorCharacter
 * @see Vulnerability
 * @author Kevin Lourenço
 * @version 1.0
 */
public class Zombie extends HorrorCharacter{

    /**
     * Constructor 1
     * Doesn't take any parameters
     */
    public Zombie(){
        this.name = new SimpleStringProperty("Kevin");
        this.health = new SimpleIntegerProperty(150);
        this.isTransformed = false;
        this.vulnerabilities = new ArrayList<>() {{
                add(Vulnerability.SUNLIGHT);
        }};
    }

    /**
     * Constructor 2
     * @param name - Name of the character
     * @param health - Number of Health points of the character
     * @param isTransformed - Transformation status of the character
     * @param vulnerabilities - List of the characters vulnerabilities
     */
    public Zombie(String name, int health, boolean isTransformed, ArrayList<Vulnerability> vulnerabilities){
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
        System.out.println(name + " bit you");
    }

    /**
     * Prints how the character fled
     */
    @Override
    public void flee() {
        System.out.println(name + " turned and slowly crawled away...");
    }

    /**
     * @return Returns a list of the characters vulnerabilities
     */
    @Override
    public ArrayList<Vulnerability> getVulnerabilities() {
        return vulnerabilities;
    }
}
