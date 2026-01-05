package com.game;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int lowerBound = 1;
        int upperBound = 100;
        int maxAttempts = 5;

        int randomNumber = random.nextInt(upperBound) + lowerBound;
        int attempts = 0;
        boolean isGuessed = false;

        System.out.println("Welcome to Number Guessing Game!");
        System.out.println("Guess a number between 1 and 100");
        System.out.println("You have " + maxAttempts + " attempts.\n");

        while (attempts < maxAttempts) {

            System.out.print("Enter your guess: ");

            // Handle invalid input
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next(); // clear invalid input
                continue;
            }

            int userGuess = sc.nextInt();
            attempts++;

            if (userGuess == randomNumber) {
                System.out.println("🎉 Congratulations! You guessed the number in "
                        + attempts + " attempts.");
                isGuessed = true;
                break;
            } else if (userGuess > randomNumber) {
                System.out.println("⬆ Too high!");
            } else {
                System.out.println("⬇ Too low!");
            }

            System.out.println("Attempts left: " + (maxAttempts - attempts) + "\n");
        }

        if (!isGuessed) {
            System.out.println("😢 Game Over! The correct number was: " + randomNumber);
        }

        sc.close();
    }
}
