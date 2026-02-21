package equipment;

public class MagicFactory implements equipmentFactory {

    @Override
    public Weapon createWeapon() {
        return new WizardStaff();
    }

    @Override
    public Armor createArmor() {
        return new EnchantedRobe();
    }
}