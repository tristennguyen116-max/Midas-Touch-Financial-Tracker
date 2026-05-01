package com.pluralsight;

// Import ArrayList (used to create dynamic lists that can grow/shrink)
import java.util.ArrayList;
// Import Comparator (used to define custom sorting rules)
import java.util.Comparator;
// Import Collections (provides sorting and other utility methods)
import java.util.Collections;
// Import List interface (used to store multiple Transaction objects)
import java.util.List;
// This class is responsible for managing, filtering, and sorting transactions
public class Ledger {

    // This list holds all transactions currently loaded from the file
    List<Transaction> transactions;

    // Constructor: runs when a new Ledger object is created
    public Ledger() {

        // Load all transactions from the file into the list
        transactions = FileManager.readTransactions();
    }

    // Refresh data from file (useful after adding new transactions)
    public void refresh() {
        // Reload transactions from file to update the list
        transactions = FileManager.readTransactions();
    }

    // Returns all transactions sorted from newest to oldest
    public List<Transaction> getAll() {

        // Create a copy of the transactions list so we don't modify the original
        List<Transaction> sorted = new ArrayList<>(transactions);

        // Sort the copied list using a custom comparison rule
        Collections.sort(sorted, new Comparator<Transaction>() {

            // This method defines HOW two transactions should be compared
            public int compare(Transaction t1, Transaction t2) {

                // Combine date + time into one string for comparison
                // We compare t2 to t1 so the newest appears first
                return (t2.date + t2.time).compareTo(t1.date + t1.time);
            }
        });

        // Return the sorted list
        return sorted;
    }

    // Returns only deposit transactions (money coming in)
    public List<Transaction> getDeposits() {

        // Create an empty list to store deposits
        List<Transaction> list = new ArrayList<>();

        // Loop through all transactions (already sorted)
        for (Transaction t : getAll()) {

            // Check if this transaction is a deposit
            if (t.isDeposit()) {

                // If yes, add it to the list
                list.add(t);
            }
        }

        // Return only deposit transactions
        return list;
    }

    // Returns ONLY payment transactions (money going out)
    public List<Transaction> getPayments() {

        // Create an empty list to store payments
        List<Transaction> list = new ArrayList<>();

        // Loop through all transactions (already sorted)
        for (Transaction t : getAll()) {

            // Check if this transaction is a payment
            if (t.isPayment()) {

                // If yes, add it to the list
                list.add(t);
            }
        }

        // Return only payment transactions
        return list;
    }
}