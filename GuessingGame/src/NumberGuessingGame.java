import java.util.*;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int score = 0;

        while (true) {
            int number = rand.nextInt(100) + 1;
            int attempts = 5;
            System.out.println("\nGuess the number between 1-100. You have " + attempts + " attempts.");

            while (attempts > 0) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();

                if (guess == number) {
                    System.out.println("🎉 Correct guess!");
                    score++;
                    break;
                } else if (guess > number) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("Too low!");
                }
                attempts--;
            }

            System.out.println("The correct number was: " + number);
            System.out.println("Your score: " + score);

            System.out.print("Play again? (yes/no): ");
            String choice = sc.next();
            if (choice.equalsIgnoreCase("no"))
                break;
        }
    }
}

    

