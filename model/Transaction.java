package bankingsystem.model;

import java.io.Serializable;

public class Transaction implements Serializable {

    private String type;
    private double amount;
    private int from;
    private int to;

    public Transaction(String type, double amount, int from, int to) {
        this.type = type;
        this.amount = amount;
        this.from = from;
        this.to = to;
    }

    public int getFrom() { return from; }
    public int getTo() { return to; }

    public String toString() {
        return type + " | Amount: " + amount + " | From: " + from + " | To: " + to;
    }
}