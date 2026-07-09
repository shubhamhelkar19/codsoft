import java.util.Random;
import java.util.Scanner;
 
/**
 * Number Guessing Game
 * ---------------------
 * - Computer picks a random number in a given range.
 * - User guesses; gets feedback (too high / too low / correct).
 * - Limited attempts per round.
 * - Multiple rounds supported.
 * - Score tracked across rounds.
 */
public class NumberGuessingGame {
 
    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();
 
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   WELCOME TO THE NUMBER GUESSING GAME");
        System.out.println("========================================");
 
        int low = getIntInput("Enter the lower bound of the range: ");
        int high = getIntInput("Enter the upper bound of the range: ");
        while (high <= low) {
            System.out.println("Upper bound must be greater than lower bound.");
            low = getIntInput("Enter the lower bound of the range: ");
            high = getIntInput("Enter the upper bound of the range: ");
        }
 
        int maxAttempts = getIntInput("Enter max attempts allowed per round: ");
 
        int roundNum = 1;
        int totalScore = 0;
        int roundsWon = 0;
        int roundsPlayed = 0;
 
        while (true) {
            RoundResult result = playRound(low, high, maxAttempts, roundNum);
            roundsPlayed++;
 
            if (result.won) {
                roundsWon++;
                // Fewer attempts = higher score. Max possible = maxAttempts * 10.
                int roundScore = Math.max(0, (maxAttempts - result.attempts + 1) * 10);
                totalScore += roundScore;
                System.out.println("Score for this round: " + roundScore);
            } else {
                System.out.println("Score for this round: 0");
            }
 
            System.out.println("Total score so far: " + totalScore +
                    " | Rounds won: " + roundsWon + "/" + roundsPlayed);
 
            System.out.print("\nPlay another round? (y/n): ");
            String again = scanner.nextLine().trim().toLowerCase();
            if (!again.equals("y")) {
                break;
            }
            roundNum++;
        }
 
        System.out.println("\n========================================");
        System.out.println("           FINAL RESULTS");
        System.out.println("========================================");
        System.out.println("Rounds played: " + roundsPlayed);
        System.out.println("Rounds won:    " + roundsWon);
        System.out.println("Total score:   " + totalScore);
        System.out.println("Thanks for playing!");
    }
 
    /** Plays a single round. Returns whether the user won and how many attempts were used. */
    private static RoundResult playRound(int low, int high, int maxAttempts, int roundNum) {
        int secret = low + random.nextInt(high - low + 1);
        int attempts = 0;
 
        System.out.println("\n--- Round " + roundNum + " ---");
        System.out.println("I'm thinking of a number between " + low + " and " + high + ".");
        System.out.println("You have " + maxAttempts + " attempts. Good luck!\n");
 
        while (attempts < maxAttempts) {
            int remaining = maxAttempts - attempts;
            int guess = getIntInput("Attempt " + (attempts + 1) + "/" + maxAttempts + " - Enter your guess: ");
            attempts++;
 
            if (guess == secret) {
                System.out.println("🎉 Correct! The number was " + secret +
                        ". You got it in " + attempts + " attempt(s).");
                return new RoundResult(true, attempts);
            } else if (guess < secret) {
                System.out.println(remaining > 1
                        ? "Too low! (" + (remaining - 1) + " attempts left after this)"
                        : "Too low!");
            } else {
                System.out.println(remaining > 1
                        ? "Too high! (" + (remaining - 1) + " attempts left after this)"
                        : "Too high!");
            }
        }
 
        System.out.println("\n💥 Out of attempts! The number was " + secret + ".");
        return new RoundResult(false, attempts);
    }
 
    /** Keeps asking until the user types a valid integer. */
    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                return Integer.parseInt(raw);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
 
    /** Simple holder for a round's outcome. */
    private static class RoundResult {
        final boolean won;
        final int attempts;
 
        RoundResult(boolean won, int attempts) {
            this.won = won;
            this.attempts = attempts;
        }
    }
}
 
 
 
 
