public class Warrior extends GameCharacter implements Defendable {
    private int armorRating;

    public Warrior(String name, int hp, int attackPower, int armorRating) {
        super(name, hp, attackPower);
        this.armorRating = armorRating;
    }

    @Override
    public void attack() {
        System.out.println(getName() + " strikes with a Greatsword for " + getAttackPower() + " damage!");
    }

    @Override
    public String describeClass() {
        return "Class: Warrior | Specialty: Defense | Armor: " + armorRating;
    }

    @Override
    public void block() {
        System.out.println(getName() + " braces for impact, using " + armorRating + " armor to block!");
    }

    @Override
    public int getDefenseRating() {
        return armorRating;
    }

    // Subclass-specific Setter
    public void setArmorRating(int armorRating) { this.armorRating = armorRating; }
}