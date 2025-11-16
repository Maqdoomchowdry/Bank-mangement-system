package models;

import java.util.Date;

public class Transaction {
    private int id;
    private int accountNumber;
    private String type; // deposit / withdraw / transfer
    private double amount;
    private Date date;

    public Transaction(int id, int accountNumber, String type, double amount, Date date) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    public Transaction(int accountNumber, String type, double amount, Date date) {
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public Date getDate() {
        return date;
    }
}
