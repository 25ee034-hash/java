
import java.util.Scanner;
public class WordGuess {
    static void displayWelcome() {
        System.out.println("Welcome to Guessing Word Game");
        System.out.println("Guess the secret word");
        System.out.println("You have 3 attempts");
    }
    static void showHints(int attempt) {
        if (attempt == 1) {
            System.out.println("Hint 1: I am a programming language.");
        }
        else if (attempt == 2) {
            System.out.println("Hint 2: I am named after a type of coffee.");
        }
        else if (attempt == 3) {
            System.out.println("Hint 3: My logo is a coffee cup.");
        }
    }
    static boolean checkWord(String guess) {
        if (guess.equalsIgnoreCase("Java")) {
            System.out.println("Correct! You won.");
            return true;
        }
        else {
            System.out.println("Wrong guess! Try again.");
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean correct = false;

        displayWelcome();

        for (int i = 1; i <= 3; i++) {
            showHints(i);
            System.out.println("Attempt: " + i);
            System.out.println("Enter your guess:");

            String guess = sc.nextLine();

            if (checkWord(guess)) {
                correct = true;
                break;
            }
        }
        if (!correct) {
            System.out.println("Game Over! The word was Java.");
        }

        sc.close();
    }
}
