package equipment;

public class LeatherArmor implements Armor {

    @Override
    public String getName() {
        return "Leather Armor";
    }

    @Override
    public int getDefense() {
        return 20;
    }
}