import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("      WELCOME TO NUMBER GUESSING GAME   ");
        System.out.println("========================================");

        boolean playAgain = true;

        while (playAgain) {
            playGame();
            System.out.print("\nWould you like to play again? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");
        }

        System.out.println("\nThanks for playing! Goodbye!");
        scanner.close();
    }

    static void playGame() {
        int minRange = 1;
        int maxRange = 100;
        int maxAttempts = 7;

        int secretNumber = random.nextInt(maxRange - minRange + 1) + minRange;
        int attemptsLeft = maxAttempts;
        boolean hasWon = false;

        System.out.println("\n------------------------------------------");
        System.out.println("I have picked a number between " + minRange + " and " + maxRange + ".");
        System.out.println("You have " + maxAttempts + " attempts to guess it!");
        System.out.println("------------------------------------------");

        while (attemptsLeft > 0) {
            System.out.print("\nAttempts left: " + attemptsLeft + " | Enter your guess: ");

            int guess;
            try {
                guess = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
                continue;
            }

            if (guess < minRange || guess > maxRange) {
                System.out.println("Please enter a number between " + minRange + " and " + maxRange + ".");
                continue;
            }

            attemptsLeft--;

            if (guess == secretNumber) {
                hasWon = true;
                break;
            } else if (guess < secretNumber) {
                System.out.println("Too LOW! Try a higher number.");
            } else {
                System.out.println("Too HIGH! Try a lower number.");
            }

            if (attemptsLeft == 0) {
                break;
            }
        }

        if (hasWon) {
            int usedAttempts = maxAttempts - attemptsLeft;
            System.out.println("\n==========================================");
            System.out.println("  CONGRATULATIONS! You guessed it right!");
            System.out.println("  The number was: " + secretNumber);
            System.out.println("  You used " + usedAttempts + " out of " + maxAttempts + " attempts.");
            System.out.println("==========================================");
        } else {
            System.out.println("\n==========================================");
            System.out.println("  GAME OVER! You've used all attempts.");
            System.out.println("  The secret number was: " + secretNumber);
            System.out.println("==========================================");
        }
    }
}
