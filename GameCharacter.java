/**
 * The abstract base class for all RPG characters.
 * Demonstrates abstraction, encapsulation, and constructor validation.
 */
public abstract class GameCharacter {
    private String name;
    private int hp;
    private int attackPower;

    public GameCharacter(String name, int hp, int attackPower) {
        // Validation: Ensure name isn't blank
        if (name == null || name.trim().isEmpty()) {
            this.name = "Unknown Adventurer";
        } else {
            this.name = name;
        }
        
        // Validation: Ensure stats are strictly positive/non-negative
        this.hp = Math.max(1, hp); 
        this.attackPower = Math.max(0, attackPower); 
    }

    /**
     * Concrete method shared by all subclasses.
     */
    public void rest() {
        this.hp += 15;
        System.out.println(name + " rests and recovers 15 HP. Current HP: " + hp);
    }

    // Abstract methods to be implemented by subclasses
    public abstract void attack();
    public abstract String describeClass();

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }
    public int getAttackPower() { return attackPower; }
    public void setAttackPower(int attackPower) { this.attackPower = attackPower; }
}