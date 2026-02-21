package characters;
public class Archer extends Character {
    public Archer(String name) {
        super(name);
        health = 100;
        mana = 70;
        strength = 95;
        intelligence = 80;
    }

    @Override
    public void useSpecialAbility() {
        System.out.println("Special Ability: Phantom Arrow!");
    }
}