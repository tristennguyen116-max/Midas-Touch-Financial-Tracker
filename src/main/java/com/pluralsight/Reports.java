package com.pluralsight;

// "Import LocalDate from the java.time package"
// "LocalDate is used to work with dates (year, month, day) WITHOUT time"
// "Example: 2026-04-30"
import java.time.LocalDate;

// Import ArrayList (a resizable list that can grow and shrink)
// It is commonly used to store multiple objects like transactions
import java.util.ArrayList;

// Import List interface (a general way to refer to a list)
// We usually declare variables as List but create them as ArrayList
// This gives flexibility to change implementations later
import java.util.List;

// This class is responsible for filtering transactions into reports (by date or vendor)
public class Reports {

    // This variable holds a reference to the Ledger so we can access all transactions
    Ledger ledger;

    // Constructor: runs when a Reports object is created
    public Reports(Ledger ledger) {
        // Store the Ledger that was passed in so we can use its data
        this.ledger = ledger;
    }

    // Returns transactions from the current month (Month To Date)
    public List<Transaction> monthToDate() {

        // Create an empty list to store matching transactions
        List<Transaction> list = new ArrayList<>();

        // Get the current month number (1 = Jan, 2 = Feb, etc.)
        int currentMonth = LocalDate.now().getMonthValue();

        // Loop through all transactions (already sorted)
        for (Transaction t : ledger.getAll()) {

            // Convert the transaction's date string into a LocalDate object
            int month = LocalDate.parse(t.date).getMonthValue();

            // Check if this transaction is in the current month
            if (month == currentMonth) {

                // If yes, add it to the list
                list.add(t);
            }
        }

        // Return all matching transactions
        return list;
    }

    // Returns transactions from the previous month
    public List<Transaction> previousMonth() {

        // Create an empty list
        List<Transaction> list = new ArrayList<>();

        // Get last month's number (current date minus 1 month)
        int lastMonth = LocalDate.now().minusMonths(1).getMonthValue();

        // Loop through all transactions
        for (Transaction t : ledger.getAll()) {

            // Convert transaction date string to LocalDate and get its month
            int month = LocalDate.parse(t.date).getMonthValue();

            // Check if it matches last month
            if (month == lastMonth) {

                // Add it to the list
                list.add(t);
            }
        }

        return list;
    }

    // Returns transactions from the current year (Year To Date)
    public List<Transaction> yearToDate() {

        // Create an empty list
        List<Transaction> list = new ArrayList<>();

        // Get the current year (e.g., 2026)
        int year = LocalDate.now().getYear();

        // Loop through all transactions
        for (Transaction t : ledger.getAll()) {

            // Convert transaction date string to LocalDate and get its year
            int tYear = LocalDate.parse(t.date).getYear();

            // Check if transaction is from this year
            if (tYear == year) {

                // Add it to the list
                list.add(t);
            }
        }

        return list;
    }

    // Returns transactions from the previous year
    public List<Transaction> previousYear() {

        // Create an empty list
        List<Transaction> list = new ArrayList<>();

        // Get last year (current date minus 1 year)
        int lastYear = LocalDate.now().minusYears(1).getYear();

        // Loop through all transactions
        for (Transaction t : ledger.getAll()) {

            // Get the year of each transaction
            int tYear = LocalDate.parse(t.date).getYear();

            // Check if it matches last year
            if (tYear == lastYear) {

                // Add it to the list
                list.add(t);
            }
        }

        return list;
    }

    // Search for transactions by vendor name
    public List<Transaction> searchByVendor(String vendor) {

        // Create an empty list to store results
        List<Transaction> list = new ArrayList<>();

        // Loop through all transactions
        for (Transaction t : ledger.getAll()) {

            // Convert both strings to lowercase to make the search case-insensitive
            // contains() checks if the vendor name includes the search text
            if (t.vendor.toLowerCase().contains(vendor.toLowerCase())) {

                // If it matches, add it to the list
                list.add(t);
            }
        }

        return list;
    }
}
