import java.util.Random;
import java.util.Scanner;

public class DieRollar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rnd = new Random(); // Used to generate random die values [cite: 119]
        boolean keepPlaying = true;

        while (keepPlaying) {
            int rollCount = 0;
            int die1 = -1;
            int die2 = -2;
            int die3 = -3;

            // Header row for the table [cite: 126, 127]
            System.out.println("Roll\tDie1\tDie2\tDie3\tSum");
            System.out.println("----------------------------------------------------------");

            // Loop until we get a triple [cite: 120]
            while (!(die1 == die2 && die2 == die3)) {
                rollCount++;
                die1 = rnd.nextInt(6) + 1;
                die2 = rnd.nextInt(6) + 1;
                die3 = rnd.nextInt(6) + 1;
                int sum = die1 + die2 + die3;

                // Neatly display each row using printf [cite: 122, 123, 124, 125]
                System.out.printf("%d\t%d\t%d\t%d\t%d\n", rollCount, die1, die2, die3, sum);
            }

            // Prompt user to continue [cite: 129]
            System.out.print("\nYou got a triple! Do you want to play again? (Y/N): ");
            String response = scanner.nextLine().trim().toUpperCase();

            if (response.equals("N")) {
                keepPlaying = false;
            }
            System.out.println();
        }

        System.out.println("Thanks for playing!");
        scanner.close();
    }
}