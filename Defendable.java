/**
 * Interface defining defensive capabilities.
 * Implemented by classes capable of blocking physical attacks.
 */
public interface Defendable {
    void block();
    int getDefenseRating();
}