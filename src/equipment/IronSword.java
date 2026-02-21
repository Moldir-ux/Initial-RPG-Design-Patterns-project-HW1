package equipment;

public class IronSword implements Weapon {

    @Override
    public String getName() {
        return "Iron Sword";
    }

    @Override
    public int getDamage() {
        return 25;
    }
}