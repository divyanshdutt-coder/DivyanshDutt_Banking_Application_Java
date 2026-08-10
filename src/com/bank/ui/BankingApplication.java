package com.bank.ui;

import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.repository.AccountRepository;
import com.bank.service.BankService;

import java.util.List;
import java.util.Scanner;

public class BankingApplication {
    private final Scanner scanner = new Scanner(System.in);
    private final BankService bankService;

    public BankingApplication() {
        AccountRepository repository = new AccountRepository();
        this.bankService = new BankService(repository);
        seedDemoAccounts();
    }

    public void start() {
        boolean running = true;

        System.out.println("==============================================");
        System.out.println("        WELCOME TO SECURE STATE BANK");
        System.out.println("==============================================");

        while (running) {
            try {
                showMainMenu();
                int choice = readInt("Enter choice: ");

                switch (choice) {
                    case 1 -> createAccount();
                    case 2 -> login();
                  //  case 3 -> showDemoAccounts();
                    case 3 -> {
                        running = false;
                        System.out.println("Thank you for using Secure State Bank.");
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void showMainMenu() {
        System.out.println("\n------------- MAIN MENU -------------");
        System.out.println("1. Create Account");
        System.out.println("2. Login");
      //  System.out.println("3. Show Demo Accounts");
        System.out.println("3. Exit");
    }
    private void createAccount() {
        System.out.println("\n------------- CREATE ACCOUNT -------------");

        String name = readText("Customer name: ");
        String pin = readText("Create 4-digit PIN: ");
        String phone = readText("10-digit phone number: ");

        Account account = bankService.createAccount(name, phone, pin);

        System.out.println("\nAccount created successfully.");
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Customer Name : " + account.getCustomerName());
        System.out.println("Opening Balance: ₹" + format(account.getBalance()));
    }

    private void login() {
        System.out.println("\n------------- LOGIN -------------");

        String accountNumber = readText("Account number: ");
        String pin = readText("PIN: ");

        Account account = bankService.login(accountNumber, pin);

        if (account == null) {
            System.out.println("Invalid account number or PIN.");
            return;
        }

        System.out.println("Login successful. Welcome, " + account.getCustomerName() + "!");
        showAccountMenu(account);
    }

    private void showAccountMenu(Account account) {
        boolean loggedIn = true;

        while (loggedIn) {
            System.out.println("\n============= ACCOUNT MENU =============");
            System.out.println("Account: " + account.getAccountNumber());
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            //System.out.println("4. Transfer Money");
            System.out.println("4. Transaction History");
           // System.out.println("6. Account Details");
            System.out.println("5. Logout");

            try {
                int choice = readInt("Enter choice: ");

                switch (choice) {
                    case 1 -> checkBalance(account);
                    case 2 -> deposit(account);
                    case 3 -> withdraw(account);
                   // case 4 -> transfer(account);
                    case 4 -> showTransactions(account);
                   // case 6 -> showAccountDetails(account);
                    case 5 -> {
                        loggedIn = false;
                        System.out.println("Logged out successfully.");
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void checkBalance(Account account) {
        System.out.println("Current Balance: ₹" + format(account.getBalance()));
    }

    private void deposit(Account account) {
        double amount = readDouble("Enter deposit amount: ₹");
        bankService.deposit(account.getAccountNumber(), amount);
        System.out.println("Deposit successful.");
        checkBalance(account);
    }

    private void withdraw(Account account) {
        double amount = readDouble("Enter withdrawal amount: ₹");
        bankService.withdraw(account.getAccountNumber(), amount);
        System.out.println("Withdrawal successful.");
        checkBalance(account);
    }

    /*private void transfer(Account account) {
        String receiver = readText("Receiver account number: ");
        double amount = readDouble("Transfer amount: ₹");

        bankService.transfer(account.getAccountNumber(), receiver, amount);

        System.out.println("Transfer successful.");
        checkBalance(account);
    }*/

    private void showTransactions(Account account) {
        List<Transaction> transactions =
                bankService.getTransactions(account.getAccountNumber());

        System.out.println("\n---------------- TRANSACTION HISTORY ----------------");
        System.out.printf("%-8s %-20s %-20s %10s %12s  %s%n",
                "ID", "DATE/TIME", "TYPE", "AMOUNT", "BALANCE", "DESCRIPTION");
        System.out.println("--------------------------------------------------------------------------------");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }
/*
    private void showAccountDetails(Account account) {
        System.out.println("\n------------- ACCOUNT DETAILS -------------");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Customer Name  : " + account.getCustomerName());
        System.out.println("Phone          : " + account.getPhone());
        System.out.println("Balance        : ₹" + format(account.getBalance()));
    }*/

    private void showDemoAccounts() {
        System.out.println("\n------------- DEMO ACCOUNTS -------------");
        System.out.println("Account Number: 100001 | PIN: 1234");
        System.out.println("Account Number: 100002 | PIN: 4321");
    }

    private void seedDemoAccounts() {
        Account first = bankService.createAccount("Rahul Sharma", "9876543210", "1234");
        Account second = bankService.createAccount("Priya Verma", "9123456780", "4321");

        bankService.deposit(first.getAccountNumber(), 10000);
        bankService.deposit(second.getAccountNumber(), 10000);
    }

    private String readText(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private int readInt(String message) {
        while (true) {
            try {
                return Integer.parseInt(readText(message));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private double readDouble(String message) {
        while (true) {
            try {
                return Double.parseDouble(readText(message));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    private String format(double value) {
        return String.format("%.2f", value);
    }
}
