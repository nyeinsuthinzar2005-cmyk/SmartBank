
package smallbank;

import java.util.ArrayList;

public class BankAccount {

    // Private attributes 
    private String name;
    private int accountID;
    private int pin;
    private double balance;

    private ArrayList<String> history = new ArrayList<>();

    // Constructor
    public BankAccount(String name, int accountID,
                       int pin, double balance) {

        this.name = name;
        this.accountID = accountID;
        this.pin = pin;
        this.balance = balance;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for account ID
    public int getAccountID() {
        return accountID;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Verify PIN
    public boolean verifyPIN(int enteredPIN) {
        return pin == enteredPIN;
    }

    // Show balance
    public void showBalance() {
        System.out.printf("Current balance: $%.2f%n", balance);
    }

    // Deposit money
    public void deposit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid deposit amount.");
        }
        else if (!Double.isFinite(balance + amount)) {
            System.out.println("Amount is too large.");
        }
        else {
            balance += amount;

            history.add(String.format("Deposited: $%.2f", amount));

            System.out.println("Deposit successful!");
            showBalance();
        }
    }

    // Withdraw money
    public void withdraw(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        }
        else if (amount > balance) {
            System.out.println("Insufficient funds.");
        }
        else {
            balance -= amount;

            history.add(String.format("Withdrawn: $%.2f", amount));

            System.out.println("Withdrawal successful!");
            showBalance();
        }
    }

    // Show transaction history
    public void showHistory() {

        System.out.println("\n--- Transaction History ---");

        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        }
        else {
            for (String transaction : history) {
                System.out.println(transaction);
            }
        }
    }
}
