import java.util.Scanner;
import java.util.Random;

public class GuessingGame {

    private Scanner input = new Scanner(System.in);
    private Random rand = new Random();

    private String playerName;
    private int secretNumber;
    private int attempts;
    private final int MAX_ATTEMPTS = 10;

    public static void main(String[] args) {
        GuessingGame game = new GuessingGame();
        game.startGame();
    }

    
    public void startGame() {
        System.out.println("========================================");
        System.out.println("    WELCOME TO THE GUESSING GAME!");
        System.out.println("========================================");

        System.out.print("Enter your name: ");
        playerName = input.nextLine();

        boolean again;

        do {
            playGame();
            displayStats();
            again = askPlayAgain();
        } while (again);

        System.out.println("\n========================================");
        System.out.println("Thanks for playing, " + playerName + "!");
        System.out.println("See you next time!");
        System.out.println("========================================");
    }

    
    public void displayWelcome() {
        System.out.println("\n========================================");
        System.out.println("    WELCOME TO THE GUESSING GAME!");
        System.out.println("========================================");

        System.out.println("Hello, " + playerName + "!\n");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts to guess it.");
        System.out.println("I'll give you a hint after each guess.\n");
        System.out.println("Let's begin!");
        System.out.println("========================================");
    }

   
    public void generateSecretNumber() {
        secretNumber = rand.nextInt(100) + 1;
    }

   
    public int getUserGuess() {
        int guess;

        while (true) {
            System.out.print("Enter your guess (1-100): ");

            if (input.hasNextInt()) {
                guess = input.nextInt();

                if (guess >= 1 && guess <= 100) {
                    return guess;
                } else {
                    System.out.println("Invalid! Please enter a number between 1 and 100.");
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                input.next();
            }
        }
    }

    
    public void giveHint(int guess) {
        if (guess < secretNumber) {
            System.out.println("Too low! Try a higher number.");
        } else if (guess > secretNumber) {
            System.out.println("Too high! Try a lower number.");
        }
    }

  
    public void playGame() {
        displayWelcome();
        generateSecretNumber();
        attempts = 0;

        boolean win = false;

        for (int i = 1; i <= MAX_ATTEMPTS; i++) {
            System.out.println("\n--- Attempt #" + i + " ---");
            int guess = getUserGuess();
            attempts++;

            if (guess == secretNumber) {
                System.out.println("\nCongratulations " + playerName + "!");
                System.out.println("You guessed the number " + secretNumber + " in " + attempts + " attempts!");
                win = true;
                break;
            } else {
                giveHint(guess);
            }
        }

        if (!win) {
            System.out.println("\nGAME OVER!");
            System.out.println("You've used all " + MAX_ATTEMPTS + " attempts.");
            System.out.println("The secret number was " + secretNumber + ".");
            System.out.println("Better luck next time, " + playerName + "!");
        }
    }

    
    public void displayStats() {
        System.out.println("\n========================================");
        System.out.println("            GAME STATISTICS");
        System.out.println("========================================");
        System.out.println("Player: " + playerName);
        System.out.println("Secret Number: " + secretNumber);
        System.out.println("Attempts Used: " + attempts);
        System.out.println("Rating: " + getRating());
        System.out.println("========================================");
    }


    public String getRating() {
        if (attempts == 1) return "Perfect!";
        if (attempts <= 3) return "Excellent!";
        if (attempts <= 6) return "Good job!";
        if (attempts <= 10) return "Nice try!";
        return "Better luck next time!";
    }

   
    public boolean askPlayAgain() {
        System.out.print("\nWould you like to play again, " + playerName + "? (Y/N): ");
        String choice = input.next();
        return choice.equalsIgnoreCase("Y");
    }
}