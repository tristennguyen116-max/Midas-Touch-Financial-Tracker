package com.pluralsight;

// This class represents ONE transaction (one row in the CSV file)
// Each object created from this class holds data for a single transaction
public class Transaction {

    // These are the variables (fields) that store transaction data
    // Stores the date of the transaction (example: 2026-04-30)
    String date;

    // Stores the time of the transaction (example: 14:30:00)
    String time;

    // Stores a short description of the transaction
    String description;

    // Stores the vendor or company name (example: Amazon, Starbucks)
    String vendor;

    // Stores the amount of money
    // Positive = deposit (money in), Negative = payment (money out)
    double amount;

    // Constructor - used when creating a new Transaction object
    // This runs automatically when you write: new Transaction(...)
    public Transaction(String date, String time, String description, String vendor, double amount) {

        // this.date refers to the class variable
        // date (without 'this') refers to the parameter passed in
        this.date = date;

        // Assign the given time to this object's time field
        this.time = time;

        // Assign the given description
        this.description = description;

        // Assign the given vendor name
        this.vendor = vendor;

        // Assign the given amount
        this.amount = amount;
    }

    // Returns true if money is coming in (deposit)
    public boolean isDeposit() {

        // If amount is greater than 0, it's a deposit
        return amount > 0;
    }

    // Returns true if money is going OUT (payment)
    public boolean isPayment() {

        // If amount is less than 0, it's a payment
        return amount < 0;
    }

    // Converts this transaction into a CSV format (a single line of text)
    public String toCSV() {

        // Combine all fields into one string separated by |
        // This format matches how data is saved in the file
        return date + "|" + time + "|" + description + "|" + vendor + "|" + amount;
    }

    // Controls how the transaction appears when printed (System.out.println)
    @Override
    public String toString() {

        // Format the output to be clean and readable
        // String.format(\"%.2f\", amount) ensures 2 decimal places (like money)
        return date + " " + time + " | "
                + description + " | "
                + vendor + " | $"
                + String.format("%.2f", amount);
    }
}



