package bankingsystem.service;

import bankingsystem.model.Account;
import bankingsystem.model.Transaction;

import java.util.ArrayList;
import java.util.Scanner;

public class BankService {

    private ArrayList<Account> accounts = new ArrayList<>();
    private ArrayList<Transaction> transactions = new ArrayList<>();

    public void createAccount(Scanner sc) {
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        Account acc = new Account(name, 0);
        accounts.add(acc);

        System.out.println("Account created! No: " + acc.getAccountNumber());
    }

    private Account find(int no) {
        for (Account a : accounts)
            if (a.getAccountNumber() == no)
                return a;
        return null;
    }

    public void deposit(Scanner sc) {
        System.out.print("Enter acc number: ");
        int no = sc.nextInt();
        sc.nextLine();

        Account a = find(no);
        if (a == null) { System.out.println("Not found"); return; }

        System.out.print("Amount: ");
        double amt = sc.nextDouble();
        sc.nextLine();

        a.deposit(amt);
        transactions.add(new Transaction("DEPOSIT", amt, no, 0));
        System.out.println("Deposited.");
    }

    public void withdraw(Scanner sc) {
        System.out.print("Enter acc number: ");
        int no = sc.nextInt();
        sc.nextLine();

        Account a = find(no);
        if (a == null) { System.out.println("Not found"); return; }

        System.out.print("Amount: ");
        double amt = sc.nextDouble();
        sc.nextLine();

        if (a.withdraw(amt)) {
            transactions.add(new Transaction("WITHDRAW", amt, no, 0));
            System.out.println("Withdrawn.");
        } else System.out.println("Insufficient balance.");
    }

    public void transfer(Scanner sc) {
        System.out.print("Sender: ");
        int s = sc.nextInt();

        System.out.print("Receiver: ");
        int r = sc.nextInt();
        sc.nextLine();

        Account A = find(s);
        Account B = find(r);

        if (A == null || B == null) {
            System.out.println("Invalid accounts.");
            return;
        }

        System.out.print("Amount: ");
        double amt = sc.nextDouble();
        sc.nextLine();

        if (A.withdraw(amt)) {
            B.deposit(amt);

            transactions.add(new Transaction("TRANSFER_OUT", amt, s, r));
            transactions.add(new Transaction("TRANSFER_IN", amt, s, r));

            System.out.println("Transfer done.");
        } else System.out.println("Insufficient balance.");
    }

    public void viewTransactions(Scanner sc) {
        System.out.print("Acc number: ");
        int no = sc.nextInt();
        sc.nextLine();

        boolean f = false;

        for (Transaction t : transactions) {
            if (t.getFrom() == no || t.getTo() == no) {
                System.out.println(t);
                f = true;
            }
        }

        if (!f) System.out.println("No transactions.");
    }
}