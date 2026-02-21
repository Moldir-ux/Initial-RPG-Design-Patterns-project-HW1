package characters;
public class Warrior extends Character {
    public Warrior(String name) {
        super(name);
        health = 150;
        mana = 40;
        strength = 120;
        intelligence = 50;
    }

    @Override
    public void useSpecialAbility() {
        System.out.println("Special Ability: Titan Smash!");
    }
}