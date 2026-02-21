package factories;
import characters.Archer;
import characters.Character;

public class archerFactory extends chrFactory {

    @Override
    public Character createCharacter(String name) {
        return new Archer(name);
    }
}