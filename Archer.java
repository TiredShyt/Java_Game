public class Archer extends GameCharacter {
    private int arrowCount;

    public Archer(String name, int hp, int attackPower, int arrowCount) {
        super(name, hp, attackPower);
        this.arrowCount = arrowCount;
    }

    @Override
    public void attack() {
        if (arrowCount > 0) {
            arrowCount--;
            System.out.println(getName() + " fires a precision shot! Damage: " + getAttackPower() + " | Arrows: " + arrowCount);
        } else {
            System.out.println(getName() + " is out of arrows and stabs with a dagger!");
        }
    }

    @Override
    public String describeClass() {
        return "Class: Archer | Specialty: Ranged | Arrows: " + arrowCount;
    }

    // Subclass-specific Getter and Setter
    public int getArrowCount() { return arrowCount; }
    public void setArrowCount(int arrowCount) { this.arrowCount = arrowCount; }
}