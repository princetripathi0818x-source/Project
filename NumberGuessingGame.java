import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numberToGuess = rand.nextInt(100) + 1; // Random number between 1-100
        int guess = 0;
        int attempts = 0;
        int maxAttempts = 7;

        System.out.println("Welcome to Number Guessing Game!");
        System.out.println("Guess a number between 1 and 100");
        System.out.println("You have " + maxAttempts + " attempts.\n");

        while (attempts < maxAttempts) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++;
            int diff = Math.abs(numberToGuess - guess);

            if (diff == 0) {
                System.out.println("Correct! You guessed it in " + attempts + " attempts.");
                break;
            } else if (diff <= 2) {
                System.out.println("Very close! Try again.");
            } else if (diff <= 5) {
                System.out.println("Close! Try again.");
            } else if (diff <= 10) {
                System.out.println("Not too far, try again.");
            } else {
                System.out.println("Too far! Try again.");
            }

            System.out.println("Attempts left: " + (maxAttempts - attempts) + "\n");
        }
        if (guess != numberToGuess){
            System.out.println("You've used all attempts.");
            System.out.println("The correct number was: " + numberToGuess);
        }

        sc.close();
    }

}
