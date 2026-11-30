/**
 * Manages the bank account and its basic services.
 * Author: Laiba
 * Date: 29 November 2026
 */
public class Bank {

    private BankAccount account;

    /**
     * Creates a bank with one customer account.
     * @param name customer name
     * @param accountNo account number
     * @param balance initial balance
     */
    public Bank(String name, int accountNo, double balance) {
        account = new BankAccount(name, accountNo, balance);
    }

    /**
     * Adds money to the customer's account.
     * @param amount deposit amount
     */
    public void addMoney(double amount) {
        account.deposit(amount);
    }

    /**
     * Withdraws money from the customer's account.
     * @param amount withdrawal amount
     */
    public void takeMoney(double amount) {
        account.withdraw(amount);
    }

    /**
     * Shows the account information.
     */
    public void printAccount() {
        account.showDetails();
    }

    /**
     * Displays the current account balance.
     */
    public void printBalance() {
        System.out.println("Balance: Rs. " + account.getBalance());
    }
}