import characters.Character;
import equipment.*;
import factories.chrFactory;
import factories.mageFactory;
import factories.warriorFactory;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== RPG Character Creation System ===\n");

        chrFactory WFactory = new warriorFactory();
        Character warrior = WFactory.createCharacter("Arthas");

        warrior.displayStats();
        warrior.useSpecialAbility();

        equipmentFactory medievalFactory = new MedievalFactory();
        Weapon w1 = medievalFactory.createWeapon();
        Armor a1 = medievalFactory.createArmor();

        System.out.println("Equipped Weapon: " + w1.getName() + " | Damage: " + w1.getDamage());
        System.out.println("Equipped Armor: " + a1.getName() + " | Defense: " + a1.getDefense());

        System.out.println("\n----------------------\n");

        chrFactory MFactory = new mageFactory();
        Character mage = MFactory.createCharacter("Merlin");

        mage.displayStats();
        mage.useSpecialAbility();

        equipmentFactory magicFactory = new MagicFactory();
        Weapon w2 = magicFactory.createWeapon();
        Armor a2 = magicFactory.createArmor();

        System.out.println("Equipped Weapon: " + w2.getName() + " | Damage: " + w2.getDamage());
        System.out.println("Equipped Armor: " + a2.getName() + " | Defense: " + a2.getDefense());
    }
}