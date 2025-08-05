import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args) {
        int totalRounds = 0;
        int totalScore = 0;
        boolean playAgain = true;

        System.out.println(" Welcome to the Number Guessing Game!");

        while (playAgain) {
            totalRounds++;
            int score = playRound();
            totalScore += score;

            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = sc.next().toLowerCase();
            playAgain = response.equals("yes");
        }

        System.out.println("\n Game Over!");
        System.out.println("Rounds Played: " + totalRounds);
        System.out.println("Total Score: " + totalScore);
        if (totalRounds > 0) {
            System.out.println("Average Score: " + (totalScore / totalRounds));
        }
        System.out.println("Thanks for playing!");
    }

    public static int playRound() {
        int numberToGuess = rand.nextInt(100) + 1; // 1 to 100
        int maxAttempts = 5;
        int attempts = 0;
        int score = 0;

        System.out.println("\n A number between 1 and 100 has been chosen. Try to guess it!");
        System.out.println("You have " + maxAttempts + " attempts.");

        while (attempts < maxAttempts) {
            System.out.print("Enter your guess: ");
            int guess;

            if (!sc.hasNextInt()) {
                System.out.println(" Invalid input! Please enter a number.");
                sc.next(); // skip invalid input
                continue;
            }

            guess = sc.nextInt();
            attempts++;

            if (guess == numberToGuess) {
                System.out.println(" Correct! You guessed it in " + attempts + " attempts.");
                score = (maxAttempts - attempts + 1) * 10;
                break;
            } else {
                int difference = Math.abs(guess - numberToGuess);
                if (guess < numberToGuess) {
                    if (difference > 10) {
                        System.out.println(" Very low!");
                    } else {
                        System.out.println(" A bit low.");
                    }
                } else {
                    if (difference > 10) {
                        System.out.println(" Very high!");
                    } else {
                        System.out.println(" A bit high.");
                    }
                }
            }
        }

        if (score == 0) {
            System.out.println(" You've used all attempts!");
            System.out.println("The correct number was: " + numberToGuess);
        }

        System.out.println(" Round Score: " + score);
        return score;
    }
}
