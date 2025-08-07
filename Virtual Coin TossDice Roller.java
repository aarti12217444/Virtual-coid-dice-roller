import java.util.Random;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("🎮 Welcome to the Virtual Coin Toss & Dice Roller!");
        System.out.print("Choose an option (coin/dice): ");
        String choice = scanner.nextLine().toLowerCase();

        switch (choice) {
            case "coin":
                int coin = random.nextInt(2); // 0 or 1
                if (coin == 0) {
                    System.out.println("🪙 Result: Heads");
                } else {
                    System.out.println("🪙 Result: Tails");
                }
                break;

            case "dice":
                int dice = random.nextInt(6) + 1; // 1 to 6
                System.out.println("🎲 Dice rolled: " + dice);
                break;

            default:
                System.out.println("Invalid option. Please type 'coin' or 'dice'.");
        }
    }
}
