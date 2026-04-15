// FinSafe Transaction Validator

import java.util.ArrayList;
import java.util.Scanner;

class InsufficientFundsException extends Exception {
    private double shortfall;

    public InsufficientFundsException(double shortfall) {
        super("Insufficient funds. You are short by $" + String.format("%.2f", shortfall));
        this.shortfall = shortfall;
    }

    public double getShortfall() {
        return shortfall;
    }
}

class Account {
    private String accountHolder;
    private double balance;
    private ArrayList<String> transactionHistory;

    public Account(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
    }

    public void deposit(double amount) throws IllegalArgumentException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
        transactionHistory.add(String.format("CREDIT  +$%.2f  |  Balance: $%.2f", amount, balance));
        if (transactionHistory.size() > 5) {
            transactionHistory.remove(0);
        }
    }

    public void withdraw(double amount) throws IllegalArgumentException, InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            throw new InsufficientFundsException(amount - balance);
        }
        balance -= amount;
        transactionHistory.add(String.format("DEBIT   -$%.2f  |  Balance: $%.2f", amount, balance));
        if (transactionHistory.size() > 5) {
            transactionHistory.remove(0);
        }
    }

    public void printMiniStatement() {
        System.out.println("\n========== MINI STATEMENT ==========");
        System.out.println("Account Holder : " + accountHolder);
        System.out.printf("Current Balance: $%.2f%n", balance);
        System.out.println("-------- Last 5 Transactions --------");
        if (transactionHistory.isEmpty()) {
            System.out.println("  No transactions yet.");
        } else {
            for (int i = transactionHistory.size() - 1; i >= 0; i--) {
                System.out.println("  " + transactionHistory.get(i));
            }
        }
        System.out.println("=====================================\n");
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }
}

public class FinSafe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("       Welcome to FinSafe Digital Wallet  ");
        System.out.println("==========================================");
        System.out.print("Enter Account Holder Name : ");
        String name = scanner.nextLine();
        System.out.print("Enter Initial Balance ($) : ");
        double initialBalance = Double.parseDouble(scanner.nextLine());

        Account account = new Account(name, initialBalance);
        System.out.println("\nAccount created successfully! Welcome, " + name + ".\n");

        boolean running = true;
        while (running) {
            System.out.println("------ Main Menu ------");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. View Mini Statement");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter deposit amount: $");
                    try {
                        double amount = Double.parseDouble(scanner.nextLine());
                        account.deposit(amount);
                        System.out.printf("Deposit successful. New balance: $%.2f%n%n", account.getBalance());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage() + "\n");
                    }
                    break;

                case "2":
                    System.out.print("Enter withdrawal amount: $");
                    try {
                        double amount = Double.parseDouble(scanner.nextLine());
                        account.withdraw(amount);
                        System.out.printf("Withdrawal successful. New balance: $%.2f%n%n", account.getBalance());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage() + "\n");
                    } catch (InsufficientFundsException e) {
                        System.out.println("Transaction Failed: " + e.getMessage() + "\n");
                    }
                    break;

                case "3":
                    account.printMiniStatement();
                    break;

                case "4":
                    System.out.println("\nThank you for using FinSafe. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1-4.\n");
            }
        }
        scanner.close();
    }
}
