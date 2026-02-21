package factories;
import characters.Character;
import characters.Warrior;

public class warriorFactory extends chrFactory {

    @Override
    public Character createCharacter(String name) {
        return new Warrior(name);
    }
}