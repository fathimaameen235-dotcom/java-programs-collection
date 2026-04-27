package project;

import java.util.Scanner;

class Account {
    int accNo;
    String name;
    double balance;

    Account(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }
}

public class BankManagementSystem {
    static Scanner sc = new Scanner(System.in);
    static Account account;

    public static void createAccount() {
        System.out.print("Enter Account No: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double bal = sc.nextDouble();

        account = new Account(accNo, name, bal);
        System.out.println("Account Created Successfully!");
    }

    public static void deposit() {
        if (account == null) {
            System.out.println("Please create account first!");
            return;
        }

        System.out.print("Enter amount to deposit: ");
        double amt = sc.nextDouble();

        if (amt > 0) {
            account.balance += amt;
            System.out.println("Deposited Successfully!");
        } else {
            System.out.println("Invalid amount");
        }
    }

    public static void withdraw() {
        if (account == null) {
            System.out.println("Please create account first!");
            return;
        }

        System.out.print("Enter amount to withdraw: ");
        double amt = sc.nextDouble();

        if (amt <= account.balance && amt > 0) {
            account.balance -= amt;
            System.out.println("Withdraw Successful!");
        } else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }

    public static void checkBalance() {
        if (account == null) {
            System.out.println("Please create account first!");
            return;
        }

        System.out.println("Account Holder: " + account.name);
        System.out.println("Balance: " + account.balance);
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> checkBalance();
                case 5 -> {
                    System.out.println("Thank you for using Bank System!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid Choice! Try again.");
            }
        }
    }
}