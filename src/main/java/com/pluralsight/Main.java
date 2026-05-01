package com.pluralsight;

// Importing LocalDateTime lets us work with current date and time
import java.time.LocalDateTime;
// Importing List allows us to store multiple transactions in a list
import java.util.List;
// Scanner is used to read user input from the keyboard
import java.util.Scanner;

// Main class that controls the entire program
public class Main {

    // Create one Scanner object to reuse for all user input
    static Scanner scanner = new Scanner(System.in);

    // This is the starting point of the program
    public static void main(String[] args) {

        // Ensure the data file exists before doing anything
        FileManager.ensureFileExists();

        // Create a Ledger object to hold all transactions
        Ledger ledger = new Ledger();

        // Create a Reports object and give it access to the ledger
        Reports reports = new Reports(ledger);

        // This boolean controls whether the program keeps running
        boolean running = true;

        // Main loop: keeps showing menu until user exits
        while (running) {
            System.out.println("\n=== Midas' Touch Financial Tracker ===");
            System.out.println("1) Add Deposits");
            System.out.println("2) Make Payments to Vendors/Expenses");
            System.out.println("3) Ledger");
            System.out.println("0) Exit");

            // Ask user for menu choice
            String choice = promptBox("Select Option");

            // Switch checks what the user selected
            switch (choice) {
                case "1":
                    // Add a deposit (money coming in)
                    addTransaction(true, ledger);
                    break;
                case "2":
                    // Add a payment (money going out)
                    addTransaction(false, ledger);
                    break;
                case "3":
                    // Show ledger menu
                    showLedger(ledger, reports);
                    break;
                case "0":
                    // Stop the program loop
                    running = false;
                    break;
                default:
                    // "If user types something invalid"
                    System.out.println("Invalid Option.");
            }
        }
    }

    // Displays a textbox-style prompt and returns user input
    public static String promptBox(String label) {
        System.out.println("+----------------------------+");
        System.out.println("| " + label);
        System.out.println("+----------------------------+");
        System.out.print("> ");

        // Read what the user types and return it
        return scanner.nextLine();
    }

    // Handles both deposits and payments
    public static void addTransaction(boolean isDeposit, Ledger ledger) {

        // Ask user for transaction description
        String desc = promptBox("Enter Deposits/Income Description");

        // Ask user for vendor name
        String vendor = promptBox("Enter Vendor");

        double amount = 0;

        try {
            // Convert user input (String) into a number (double)
            amount = Double.parseDouble(promptBox("Enter Amount"));
        } catch (Exception e) {
            // If conversion fails (user typed letters), show error
            System.out.println("Invalid Amount. Please Try Again.");
            return;
        }

        // If it's a payment, make the amount negative
        if (!isDeposit) {
            amount = -Math.abs(amount);
        }

        // Get current date and time
        LocalDateTime now = LocalDateTime.now();

        // Create a new Transaction object with all details
        Transaction t = new Transaction(
                now.toLocalDate().toString(),     // "Current date"
                now.toLocalTime().withNano(0).toString(), // "Current time (no nanoseconds)"
                desc,      // "Description"
                vendor,    // "Vendor"
                amount     // "Amount"
        );

        // Save transaction to file
        FileManager.saveTransaction(t);

        // Reload ledger data so it includes the new transaction
        ledger.refresh();

        System.out.println("Transaction Saved!");
    }

    // Shows the ledger menu and lets user view transactions
    public static void showLedger(Ledger ledger, Reports reports) {

        boolean inLedger = true;

        // Loop until user chooses to go back
        while (inLedger) {
            System.out.println("\n--- Ledger ---");
            System.out.println("1) All");
            System.out.println("2) Deposits");
            System.out.println("3) Payments");
            System.out.println("4) Reports");
            System.out.println("0) Home");

            String choice = promptBox("Choose Option");

            switch (choice) {
                case "1":
                    // Show all transactions
                    display(ledger.getAll());
                    break;
                case "2":
                    // Show only deposits
                    display(ledger.getDeposits());
                    break;
                case "3":
                    // Show only payments
                    display(ledger.getPayments());
                    break;
                case "4":
                    // Go to reports menu
                    showReports(reports);
                    break;
                case "0":
                    // Exit ledger menu
                    inLedger = false;
                    break;
            }
        }
    }

    // Shows reporting options (date filters and search)
    public static void showReports(Reports reports) {

        boolean running = true;

        // Loop until user goes back
        while (running) {
            System.out.println("\n--- Reports ---");
            System.out.println("1) Month To Date");
            System.out.println("2) Previous Month");
            System.out.println("3) Year To Date");
            System.out.println("4) Previous Year");
            System.out.println("5) Search by Vendor");
            System.out.println("0) Back");

            String choice = promptBox("Choose Report");

            switch (choice) {
                case "1":
                    // Show transactions from current month
                    display(reports.monthToDate());
                    break;
                case "2":
                    // Show transactions from last month
                    display(reports.previousMonth());
                    break;
                case "3":
                    // Show transactions from this year
                    display(reports.yearToDate());
                    break;
                case "4":
                    // Show transactions from last year
                    display(reports.previousYear());
                    break;
                case "5":
                    // Search transactions by vendor name
                    String vendor = promptBox("Enter Vendor Name");
                    display(reports.searchByVendor(vendor));
                    break;
                case "0":
                    // Exit reports menu
                    running = false;
                    break;
            }
        }
    }

    // Displays a list of transactions on screen
    public static void display(List<Transaction> list) {

        System.out.println("\n--- Results ---");

        // If list is empty, notify user
        if (list.isEmpty()) {
            System.out.println("No Transactions Found.");
        }

        // Loop through each transaction and print it
        for (Transaction t : list) {
            System.out.println(t);
        }

        System.out.println("-------------------");
    }
}


