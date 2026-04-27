/**
 * Interface defining magical capabilities.
 * Implemented by classes that use mana to cast spells.
 */
public interface CasterAbility {
    void castSpell(String spellName);
    int getMana();
}