import java.util.*;

public class numbergame1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int score = 0;
        String playAgain = "yes";

        while (playAgain.equalsIgnoreCase("yes")) {
            int number = rand.nextInt(100) + 1; // number 1–100
            int attempts = 5; // attempts per round
            boolean guessed = false;

            System.out.println("\nGuess a number between 1 and 100. You have " + attempts + " tries.");

            while (attempts > 0) {
                System.out.print("Enter guess: ");
                int guess = sc.nextInt();

                if (guess == number) {
                    System.out.println("Correct! You win this round.");
                    score++;
                    guessed = true;
                    break;
                } else if (guess < number) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }

                attempts--;
                System.out.println("Attempts left: " + attempts);
            }

            if (!guessed) {
                System.out.println("Out of attempts! The number was " + number);
            }

            System.out.print("Play again? (yes/no): ");
            playAgain = sc.next();
        }

        System.out.println("\n Game Over! Your score: " + score);
        sc.close();
    }
}
