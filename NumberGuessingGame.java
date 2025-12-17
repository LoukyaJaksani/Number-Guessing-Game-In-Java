import java.util.*;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Random rand = new Random();

        int target = rand.nextInt(100) + 1;// 1 to 100

        int guess = 0;
        int attempts = 0;

        System.out.println("Welcome to Number Guessing game!");
        System.out.println("Guess Number between  1 and 100");

        while (guess != target) {
            System.out.println("Enter your guess");
            guess = sc.nextInt();
            attempts++;

            if (guess < target) {
                System.out.println("Too low");
            } else if (guess > target) {
                System.out.println("Too high");
            } else {
                System.out.println("Correct guessed : " + attempts + "attempts.");
            }
        }

        sc.close();

    }
}
