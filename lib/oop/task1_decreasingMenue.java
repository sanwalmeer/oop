package lib.oop;

import java.util.Scanner;

public class task1_decreasingMenue {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n----- MENU -----");
            System.out.println("1. Enter number and print decreasing sequence");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter a number: ");
                    double number = scanner.nextDouble();
                    System.out.println("Decreasing sequence:");
                    for (double i = number; i > 0; i -= 0.5) {
                        System.out.print(i + " ");
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 2);
        scanner.close();
    }
}
