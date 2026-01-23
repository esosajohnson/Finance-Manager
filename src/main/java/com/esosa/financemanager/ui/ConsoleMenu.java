package com.esosa.financemanager.ui;

import com.esosa.financemanager.models.Transaction;
import com.esosa.financemanager.services.TransactionManager;

import java.time.LocalDate;
import java.util.Scanner;

public class ConsoleMenu {
    private  final Scanner scanner = new Scanner(System.in);
    private  final TransactionManager manager;

    public ConsoleMenu(TransactionManager manager) {
        this.manager = manager;
    }

    public void start() {
        System.out.println("=== Welcome to Finance Manager ===");

        boolean running = true;

        while (running) {
            showMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> addTransaction();
                case "2" -> viewTransactions();
                case "3" -> viewBalance();
                case "4" -> {
                    System.out.println("Exiting... Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }

    private void showMenu() {
        System.out.println("\nWhat would you like to do?");
        System.out.println("1. Add a transaction");
        System.out.println("2. View all transactions");
        System.out.println("3. View balance");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    private void addTransaction() {
        try {
            System.out.print("Enter description: ");
            String description = scanner.nextLine();

            System.out.print("Enter amount (positive number): ");
            double amount = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter category (e.g. Food, Rent): ");
            String category = scanner.nextLine();

            System.out.print("Is this income? (yes/no): ");
            boolean isIncome = scanner.nextLine().trim().equalsIgnoreCase("yes");

            Transaction t = new Transaction(description, amount, LocalDate.now(), category, isIncome);
            manager.addTransaction(t);

            System.out.println("✅ Transaction added!");
        } catch (Exception e) {
            System.out.println("❌ Error: Invalid input. Please try again.");
        }
    }

    private void viewTransactions() {
        System.out.println("\n--- All Transactions ---");

        if (manager.getAll().isEmpty()) {
            System.out.println("No transactions recorded yet.");
            return;
        }

        for (Transaction t : manager.getAll()) {
            System.out.println(t);
        }
    }

    private void viewBalance() {
        double balance = manager.getBalance();
        System.out.println("\n💰 Current balance: £" + balance);
    }
}
