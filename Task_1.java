// Task-1 NumberGame
import java.util.Random;
import java.util.Scanner;

public class Task_1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        boolean playAgain = true;

        System.out.println("===== NUMBER GAME =====");

        while (playAgain) {

            int numberToGuess = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 7;
            boolean guessedCorrectly = false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {

                System.out.print("Enter your guess: ");
                int userGuess = sc.nextInt();

                attempts++;

                if (userGuess == numberToGuess) {

                    System.out.println("Congratulations! You guessed correctly.");
                    System.out.println("Attempts used: " + attempts);

                    score++;
                    guessedCorrectly = true;
                    break;

                } else if (userGuess < numberToGuess) {

                    System.out.println("Too Low!");

                } else {

                    System.out.println("Too High!");
                }

                System.out.println("Remaining Attempts: "
                        + (maxAttempts - attempts));
            }

            if (!guessedCorrectly) {
                System.out.println("You lost!");
                System.out.println("Correct number was: " + numberToGuess);
            }

            System.out.println("\nCurrent Score: " + score);

            System.out.print("Do you want to play again? (yes/no): ");
            String choice = sc.next();

            playAgain = choice.equalsIgnoreCase("yes");
        }

        System.out.println("\nFinal Score: " + score);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}