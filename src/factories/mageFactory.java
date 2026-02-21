package factories;
import characters.Character;
import characters.Mage;

public class mageFactory extends chrFactory {

    @Override
    public Character createCharacter(String name) {
        return new Mage(name);
    }
}