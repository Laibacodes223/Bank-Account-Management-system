
/**
 * Stores information about a bank transaction.
 * This class records the transaction type and amount.
 * Author: Laiba
 * Date: 29 November 2026
 */
public class Transaction {

    private String transactionType;
    private double amount;

    /**
     * Creates a transaction record.
     * @param type transaction name
     * @param value transaction amount
     */
    public Transaction(String type, double value) {
        transactionType = type;
        amount = value;
    }

    /**
     * Displays transaction information.
     */
    public void displayTransaction() {
        System.out.println(transactionType + ": Rs. " + amount);
    }
}