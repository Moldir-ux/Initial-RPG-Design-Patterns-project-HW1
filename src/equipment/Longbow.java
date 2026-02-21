package equipment;

public class Longbow implements Weapon {

    @Override
    public String getName() {
        return "Longbow";
    }

    @Override
    public int getDamage() {
        return 30;
    }
}