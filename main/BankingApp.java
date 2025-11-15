package bankingsystem.main;

import bankingsystem.service.AuthService;
import bankingsystem.service.BankService;
import java.util.Scanner;

public class BankingApp {

    static BankService bank = new BankService();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AuthService auth = new AuthService();

        while (true) {

            System.out.println("===== Welcome to XYZ Bank =====");
            System.out.println("1. Login");
            System.out.println("2. Signup");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter username: ");
                    String user = sc.nextLine();

                    System.out.print("Enter password: ");
                    String pass = sc.nextLine();

                    if (auth.login(user, pass)) {
                        System.out.println("Login Successful!\n");
                        showBankMenu(sc);
                    } else {
                        System.out.println("Invalid credentials!\n");
                    }
                    break;

                case 2:
                    System.out.print("Choose username: ");
                    String newUser = sc.nextLine();

                    System.out.print("Choose password: ");
                    String newPass = sc.nextLine();

                    if (auth.signup(newUser, newPass)) {
                        System.out.println("Signup successful!\n");
                    } else {
                        System.out.println("Username already exists!\n");
                    }
                    break;

                case 3:
                    System.out.println("Thank you for using the bank!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void showBankMenu(Scanner sc) {

        while (true) {

            System.out.println("=== BANKING SYSTEM ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. View Transactions");
            System.out.println("6. Logout");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1: bank.createAccount(sc); break;
                case 2: bank.deposit(sc); break;
                case 3: bank.withdraw(sc); break;
                case 4: bank.transfer(sc); break;
                case 5: bank.viewTransactions(sc); break;
                case 6: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}