package project;

import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== CALCULATOR MENU =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            if (choice == 5) {
                System.out.println("Exiting Calculator... Thank you!");
                break;
            }

            System.out.print("Enter first number: ");
            double a = sc.nextDouble();

            System.out.print("Enter second number: ");
            double b = sc.nextDouble();

            switch (choice) {

                case 1:
                    System.out.println("Result (Addition): " + (a + b));
                    break;

                case 2:
                    System.out.println("Result (Subtraction): " + (a - b));
                    break;

                case 3:
                    System.out.println("Result (Multiplication): " + (a * b));
                    break;

                case 4:
                    if (b != 0)
                        System.out.println("Result (Division): " + (a / b));
                    else
                        System.out.println("Error: Cannot divide by zero!");
                    break;

                default:
                    System.out.println("Invalid Choice! Please select 1-5.");
            }
        }

        sc.close();
    }
}