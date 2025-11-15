package bankingsystem.model;

public class Account {

    private static int counter = 1000;
    private int accountNumber;
    private String holderName;
    private double balance;

    public Account(String holderName, double balance) {
        this.accountNumber = counter++;
        this.holderName = holderName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void deposit(double amt) {
        balance += amt;
    }

    public boolean withdraw(double amt) {
        if (amt > balance) return false;
        balance -= amt;
        return true;
    }
}