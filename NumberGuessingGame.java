import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int numberToGuess = random.nextInt(100) + 1; // 1 to 100
        int attempts = 0;
        int guess;

        System.out.println("=== Number Guessing Game ===");
        System.out.println("Guess a number between 1 and 100!");

        while (true) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess < numberToGuess) {
                System.out.println("Too low! Try again.");
            } 
            else if (guess > numberToGuess) {
                System.out.println("Too high! Try again.");
            } 
            else {
                System.out.println("Correct! You guessed the number.");
                System.out.println("Total attempts: " + attempts);
                break;
            }
        }

        sc.close();
    }
}