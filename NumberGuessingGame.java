import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;

        System.out.println("===================================");
        System.out.println("   NUMBER GUESSING GAME");
        System.out.println("===================================");

        System.out.print("Enter number of rounds you want to play: ");
        int rounds = sc.nextInt();

        for (int round = 1; round <= rounds; round++) {

            int number = random.nextInt(100) + 1; // 1–100
            int maxAttempts = 7;
            int attempts = 0;
            boolean guessed = false;

            System.out.println("\n----- Round " + round + " -----");
            System.out.println("Guess the number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {

                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == number) {
                    System.out.println("🎉 Correct Guess!");

                    int roundScore = (maxAttempts - attempts + 1) * 10;
                    totalScore += roundScore;

                    System.out.println("You guessed in " + attempts + " attempts.");
                    System.out.println("Score for this round: " + roundScore);

                    guessed = true;
                    break;

                } else if (guess < number) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }

                System.out.println("Attempts left: " + (maxAttempts - attempts));
            }

            if (!guessed) {
                System.out.println("❌ Out of attempts! The number was: " + number);
            }
        }

        System.out.println("\n===================================");
        System.out.println(" GAME OVER");
        System.out.println(" Total Score: " + totalScore);
        System.out.println("===================================");

        sc.close();
    }
}