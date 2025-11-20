package kevin.horror_character.model;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

import java.util.ArrayList;

/**
 * This class represents a Shared.Skeleton as a Horror Character
 *
 * @see HorrorCharacter
 * @see Vulnerability
 * @author Kevin Lourenço
 * @version 1.0
 */
public class Skeleton extends HorrorCharacter{

    /**
     * Constructor 1
     * Doesn't take any parameters
     */
    public Skeleton(){
        this.name = new SimpleStringProperty("Larry");
        this.health = new SimpleIntegerProperty(100);
        this.isTransformed = false;
        this.vulnerabilities = new ArrayList<>() {{
                add(Vulnerability.SUNLIGHT);
                add(Vulnerability.HOLY_WATER);
                add(Vulnerability.FIRE);
        }};
    }

    /**
     * Constructor 2
     * @param name - Name of the character
     * @param health - Number of Health points of the character
     * @param isTransformed - Transformation status of the character
     * @param vulnerabilities - List of the characters vulnerabilities
     */
    public Skeleton(String name, int health, boolean isTransformed, ArrayList<Vulnerability> vulnerabilities){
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
        System.out.println(name + " threw a rock at you!");
    }

    /**
     * Prints how the character fled
     */
    @Override
    public void flee() {
        System.out.println(name + " ran away...");
    }

    /**
     * @return Returns a list of the characters vulnerabilities
     */
    @Override
    public ArrayList<Vulnerability> getVulnerabilities() {
        return vulnerabilities;
    }
}
