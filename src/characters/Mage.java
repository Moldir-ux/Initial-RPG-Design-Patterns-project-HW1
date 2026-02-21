package characters;
public class Mage extends Character {
    public Mage(String name) {
        super(name);
        health = 80;
        mana = 160;
        strength = 30;
        intelligence = 140;
    }

    @Override
    public void useSpecialAbility() {
        System.out.println("Special Ability: Arcane Storm!");
    }
}