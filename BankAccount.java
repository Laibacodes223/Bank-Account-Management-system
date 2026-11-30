/**
 * Represents a customer's bank account.
 * Stores account details and manages balance operations.
 * Author: Laiba
 * Date: 29 November 2026
 */
public class BankAccount {

    private String holderName;
    private int accountId;
    private double balance;

    /**
     * Initializes an account with basic details.
     * @param name customer's name
     * @param id account identification number
     * @param initialBalance starting money
     */
    public BankAccount(String name, int id, double initialBalance) {
        holderName = name;
        accountId = id;
        balance = initialBalance;
    }

    /**
     * Deposits money into the account.
     * @param amount amount to add
     */
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    /**
     * Removes money from the account.
     * @param amount amount to withdraw
     */
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Withdrawal not allowed.");
        }
    }

    /**
     * Returns the current balance.
     * @return current account balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Prints the account information.
     */
    public void showDetails() {
        System.out.println("Account Holder: " + holderName);
        System.out.println("Account ID: " + accountId);
        System.out.println("Current Balance: " + balance);
    }
}
