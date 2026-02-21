package equipment;

public class EnchantedRobe implements Armor {

    @Override
    public String getName() {
        return "Enchanted Robe";
    }

    @Override
    public int getDefense() {
        return 10;
    }
}