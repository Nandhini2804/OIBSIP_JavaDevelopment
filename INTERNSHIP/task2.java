import java.util.Random;
import java.util.Scanner;

public class task2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int totalScore = 0;
        char playAgain;

        System.out.println("🎯 Welcome to Number Guessing Game 🎯");

        do {
            int numberToGuess = rand.nextInt(100) + 1; // 1 to 100
            int attempts = 0;
            int maxAttempts = 5;
            boolean isGuessed = false;

            System.out.println("\nSelect a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int userGuess = sc.nextInt();
                attempts++;

                if (userGuess == numberToGuess) {
                    System.out.println("🎉 Correct! You guessed the number.");
                    int points = (maxAttempts - attempts + 1) * 10;
                    System.out.println("Points earned: " + points);
                    totalScore += points;
                    isGuessed = true;
                    break;
                } else if (userGuess < numberToGuess) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }
            }

            if (!isGuessed) {
                System.out.println("❌ You've used all attempts.");
                System.out.println("The correct number was: " + numberToGuess);
            }

            System.out.println("Total Score: " + totalScore);
            System.out.print("Do you want to play again? (y/n): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'y' || playAgain == 'Y');

        System.out.println("\nThanks for playing! 🎮");
        sc.close();
    }
}
