package equipment;

public class MedievalFactory implements equipmentFactory {

    @Override
    public Weapon createWeapon() {
        return new IronSword();
    }

    @Override
    public Armor createArmor() {
        return new PlateArmor();
    }
}