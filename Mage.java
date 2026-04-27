public class Mage extends GameCharacter implements CasterAbility {
    private int mana;

    public Mage(String name, int hp, int attackPower, int mana) {
        super(name, hp, attackPower);
        this.mana = mana;
    }

    @Override
    public void attack() {
        System.out.println(getName() + " casts Magic Missile for " + getAttackPower() + " arcane damage!");
    }

    @Override
    public String describeClass() {
        return "Class: Mage | Specialty: Spells | Mana: " + mana;
    }

    @Override
    public void castSpell(String spellName) {
        if (mana >= 25) {
            mana -= 25;
            System.out.println(getName() + " invokes " + spellName + "! (25 Mana consumed)");
        } else {
            System.out.println(getName() + " doesn't have enough mana for " + spellName + "!");
        }
    }

    @Override
    public int getMana() {
        return mana;
    }

    // Subclass-specific Setter (Getter is handled by the interface)
    public void setMana(int mana) { this.mana = mana; }
}