package org.example;
import java.util.Scanner;

public class Age_calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age: ");

        if (input.hasNextInt()) {
            int age = input.nextInt();
            int yearsLeft = 100 - age;
            System.out.println("You have " + yearsLeft + " years until you are 100 years old.");
        } else {
            System.out.println("That's not a valid number. Please try again.");
            input.next();  // clear the bad input
            System.out.print("Enter your age: ");
            if (input.hasNextInt()) {
                int age = input.nextInt();
                int yearsLeft = 100 - age;
                System.out.println("You have " + yearsLeft + " years until you are 100 years old.");
            } else {
                System.out.println("Error: Invalid input.");
            }
        }

        input.close();
    }
}