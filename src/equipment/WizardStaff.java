package equipment;

public class WizardStaff implements Weapon {

    @Override
    public String getName() {
        return "Wizard Staff";
    }

    @Override
    public int getDamage() {
        return 15;
    }
}