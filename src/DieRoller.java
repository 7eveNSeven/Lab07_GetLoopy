import java.util.Random;
import java.util.Scanner;

public class DieRoller {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean keepPlaying = true;

        while (keepPlaying) {
            System.out.println("Roll   Die1   Die2   Die3   Sum");
            System.out.println("--------------------------------");

            int rollCount = 1;
            while (true) {
                int die1 = random.nextInt(6) + 1;
                int die2 = random.nextInt(6) + 1;
                int die3 = random.nextInt(6) + 1;
                int sum = die1 + die2 + die3;

                System.out.printf("%-6d %-6d %-6d %-6d %-6d%n", rollCount, die1, die2, die3, sum);

                if (die1 == die2 && die2 == die3) {
                    System.out.println("You rolled a triple!");
                    break;
                }
                rollCount++;
            }

            System.out.print("Roll again? (y/n): ");
            String answer = scanner.nextLine();
            if (!answer.equalsIgnoreCase("y")) {
                keepPlaying = false;
            }
        }
        System.out.println("Goodbye!");
    }
}

}
