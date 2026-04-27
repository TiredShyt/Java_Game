import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 1. Create party members
        ArrayList<GameCharacter> party = new ArrayList<>();
        party.add(new Warrior("Thorin", 150, 20, 40));
        party.add(new Mage("Jaina", 80, 35, 120));
        party.add(new Archer("Legolas", 100, 25, 50));

        // 2. Polymorphic loop
        System.out.println("--- THE ADVENTURING PARTY ---");
        for (GameCharacter member : party) {
            System.out.println(member.describeClass());
            member.attack();
            member.rest();
            System.out.println();
        }

        // 3. Interface-specific actions using instanceof
        System.out.println("--- SPECIAL ACTIONS ---");
        for (GameCharacter member : party) {
            if (member instanceof CasterAbility) {
                CasterAbility caster = (CasterAbility) member;
                caster.castSpell("Fireball");
            } 
            
            if (member instanceof Defendable) {
                Defendable defender = (Defendable) member;
                defender.block();
            }
        }

        // 4. Party Summary
        System.out.println("\n--- FINAL SUMMARY ---");
        int totalHP = 0;
        int casterCount = 0;
        int meleeCount = 0;

        for (GameCharacter member : party) {
            totalHP += member.getHp();
            if (member instanceof CasterAbility) {
                casterCount++;
            } else {
                meleeCount++;
            }
        }
        
        System.out.println("Total Party Members: " + party.size());
        System.out.println("Combined Party HP: " + totalHP);
        System.out.println("Casters: " + casterCount + " | Melee/Ranged: " + meleeCount);
        System.out.println("Status: Ready for adventure!");
    }
}