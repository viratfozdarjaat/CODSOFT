package NumberGame;

import java.util.Scanner;
import java.util.Random;


public class NumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        int roundsWon = 0;

        System.out.println("===== Welcome to Number Game =====");

        boolean playAgain = true;

        while (playAgain) {

            int numberToGuess = random.nextInt(100) + 1;
            int maxAttempts = 5;
            boolean guessedCorrectly = false;

            System.out.println("\nGuess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {

                System.out.print("Enter your guess: ");
                int userGuess = sc.nextInt();

                if (userGuess == numberToGuess) {
                    System.out.println("Correct! You guessed the number.");

                    int score = (maxAttempts - attempt + 1) * 10;
                    totalScore += score;

                    roundsWon++;
                    guessedCorrectly = true;

                    System.out.println("You earned " + score + " points.");
                    break;

                } else if (userGuess < numberToGuess) {
                    System.out.println("Too low!");

                } else {
                    System.out.println("Too high!");
                }

                System.out.println("Attempts left: " + (maxAttempts - attempt));
            }

            if (!guessedCorrectly) {
                System.out.println("You lost! The number was: " + numberToGuess);
            }

            System.out.println("\n===== Score Board =====");
            System.out.println("Rounds Won: " + roundsWon);
            System.out.println("Total Score: " + totalScore);

            System.out.print("\nDo you want to play again? (yes/no): ");
            String choice = sc.next();

            playAgain = choice.equalsIgnoreCase("yes");
        }

        System.out.println("\nThanks for playing Number Game!");
        sc.close();
    }
}