
package smallbank;

import java.util.Scanner;

public class minibank {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Create an array of five bank accounts
        BankAccount[] accounts = {
            new BankAccount("Alice", 1001, 1234, 500),
            new BankAccount("Bob", 1002, 2345, 1000),
            new BankAccount("Charlie", 1003, 3456, 750),
            new BankAccount("David", 1004, 4567, 2000),
            new BankAccount("Emma", 1005, 5678, 300)
        };

        boolean isRunning = true;

        while (isRunning) {

            System.out.println("\n************************");
            System.out.println("   Welcome to MiniBank");
            System.out.println("************************");
            System.out.println("1. Login");
            System.out.println("2. Exit");

            System.out.print("Enter your choice: ");
            int choice = readInt();

            switch (choice) {

                case 1:
                    BankAccount currentAccount = login(accounts);

                    if (currentAccount != null) {
                        bankingMenu(currentAccount);
                    }
                    else {
                        System.out.println("Invalid account ID or PIN.");
                    }
                    break;

                case 2:
                    isRunning = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        System.out.println("Thank you for using MiniBank!");
        scanner.close();
    }

    // Login method
    static BankAccount login(BankAccount[] accounts) {

        System.out.print("Enter account ID: ");
        int enteredID = readInt();

        System.out.print("Enter PIN: ");
        int enteredPIN = readInt();

        // Search through all five accounts
        for (BankAccount account : accounts) {

            if (account.getAccountID() == enteredID
                    && account.verifyPIN(enteredPIN)) {

                System.out.println("\nLogin successful!");
                return account;
            }
        }

        // No matching account found
        return null;
    }

    // Banking menu
    static void bankingMenu(BankAccount account) {

        boolean isLoggedIn = true;

        while (isLoggedIn) {

            System.out.println("\n************************");
            System.out.println("Welcome, " + account.getName());
            System.out.println("Account ID: " + account.getAccountID());
            System.out.println("************************");

            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Logout");

            System.out.print("Enter your choice: ");
            int choice = readInt();

            switch (choice) {

                case 1:
                    account.showBalance();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = readDouble();

                    account.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = readDouble();

                    account.withdraw(withdrawAmount);
                    break;

                case 4:
                    account.showHistory();
                    break;

                case 5:
                    isLoggedIn = false;
                    System.out.println("Logged out successfully!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Validate integer input
    static int readInt() {

        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter an integer: ");
            scanner.next();
        }

        return scanner.nextInt();
    }

    // Validate decimal input
    static double readDouble() {

        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Enter a number: ");
            scanner.next();
        }

        return scanner.nextDouble();
    }
}
