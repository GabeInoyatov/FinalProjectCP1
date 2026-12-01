import java.util.Scanner;
public class FinalProjectCP1 {

    public static void main(String[]args){
        intro();
        Character player = chooseCharacter();

        System.out.println("Your Pokemon is: "+player.name+"("+player.hp+" HP");
    }

    public static void intro(){
        System.out.println("Welcome to our Pokemon Battle game!");
        System.out.println("You will be fighting another programmed Pokemon.\nYour job is to defeat the Pokemon before it defeats you!\nGood Luck!");
    }
    public static Character chooseCharacter() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose your Pokemon:");
        System.out.println("1. Pikachu  (150 HP)");
        System.out.println("2. Bulbasaur  (90 HP)");
        System.out.println("3.Charmander  (110 HP)");
        System.out.println("4.Squirtle  (130 HP)");
        System.out.print("Enter a number (1-4): ");

        int choice = scanner.nextInt();
        if (choice == 1) {
            return new Character("Pikachu", 240, new String[]{"Thunderbolt", "Quick Attack","Iron Tail","Electro Ball"}, new int[]{90, 40, 100, 70});
        } else if (choice == 2) {
            return new Character("Bulbasaur", 230, new String[]{"Vine Whip", "Razor Leaf", "Solar Beam"}, new int[]{45, 55,120});
        } else if (choice == 3) {
            return new Character("Charmander ", 270, new String[]{"Ember", "Scratch", "Flamethrower"}, new int[]{40, 40,90});
        } else {
            return new Character("Squirtle ", 210, new String[]{"Water Gun", "Bubble","Hydro Pump"}, new int[]{40, 40, 110});
        }
    }
}
class Character {
    String name;
    int hp;
    String[] attackNames;
    int[] attackDamage;

    public Character(String name, int hp, String[] attackNames, int[] attackDamage) {
        this.name = name;
        this.hp = hp;
        this.attackNames = attackNames;
        this.attackDamage = attackDamage;
    }
}