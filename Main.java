package Number_Gusser;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

class Number {
    private int target;
    private int guessed;
    private int remaining;
    private int repeated_attempts=0;
    ArrayList<Integer> arr = new ArrayList<>();

    Number(int target, int remaining) {
        this.target = target;
        this.remaining = remaining;
    }
    public void setGuessed(int guessed) {
        this.guessed = guessed;
    }
    boolean checkCondition() {
        if (arr.contains(guessed)) {
            if(repeated_attempts<2) {
                System.out.println("⚠️ Warning: You have entered " + guessed + " already!");
                repeated_attempts++;
                return true;
            } else {
                System.out.println("💀 Game Over! You have entered the same number more than 3 times.");
                return false;
            }
        }
        arr.add(guessed);
        if (remaining>=0) {
            if (guessed > target) {
                System.out.println("❌ Your Guess Is Greater!!");
                System.out.println("📉 Remaining Guesses: " + remaining);
            } else if (guessed < target) {
                System.out.println("❌ Your Guess Is Lesser!!");
                System.out.println("📉 Remaining Guesses: " + remaining);
            } else if (guessed == target) {
                System.out.println("╔════════════════════════════════════════════════════╗");
                System.out.println("║                CONGRATULATIONS!                    ║");
                System.out.println("╠════════════════════════════════════════════════════╣");
                System.out.println("║ You guessed the right number!                      ║");
                System.out.println("║  Guesses left: " + remaining + "                                   ║");
                System.out.println("╚════════════════════════════════════════════════════╝");
                return false;
            }
        }else{
            System.out.println("\n💀 Game Over! The number was: " + target);
            return false;

        }
        remaining--;
        return true;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int attempts = 9;
        int secretNumber = random.nextInt(1000) + 1;
        Number num = new Number(secretNumber, attempts);
        boolean isPlaying = true;
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║             WELCOME TO NUMBER GUESSER              ║");
        System.out.println("╠════════════════════════════════════════════════════╣");
        System.out.println("║ Guess the number between 1 and 1000.               ║");
        System.out.println("║ You have " + attempts + " attempts. Good luck!                    ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        while (isPlaying && attempts > 0) {
            System.out.println();
            System.out.print("\n➡️ Enter A Value You Guess: ");
            int userGuess = scanner.nextInt();
            num.setGuessed(userGuess);
            isPlaying = num.checkCondition();
        }
        if (attempts == 0 && isPlaying) {
            System.out.println("\n💀 Game Over! The number was: " + secretNumber);
        }
    }
}