package Model;

import java.time.LocalDateTime;

public class Transaction {

    // Fields
    private int transactionId;
    private String type;
    private double amount;
    private String date;

    // Constructor
    public Transaction(int transactionId, String type, double amount, String date) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.date = LocalDateTime.now().toString();
    }

    // Methods
    public String getTransactionDetails() {return type;}
    public void displayTransaction() {
        System.out.println("----Transaction Details----");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Transaction Type: " + type);
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Transaction Time: " + date);
    }
}