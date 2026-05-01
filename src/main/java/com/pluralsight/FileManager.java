package com.pluralsight;

// Import all classes from java.io (for file handling like reading/writing files)
import java.io.*;
// Import ArrayList (a resizable list implementation)
import java.util.ArrayList;
// Import List interface (used to store multiple transactions)
import java.util.List;

 // Class Overview:
 // FileManager is a utility class that handles saving and loading
 // Transaction data from a file called transactions.csv
 // It is designed so that: You do NOT create objects of this class
 // You only use its static methods
public class FileManager {

     // Constant Varible:
     // This is the name of the file where all transactions are stored."
     // private → only usable inside this class
     // static → belongs to the class itself
     // final → cannot be changed (constant)
    private static final String FILE_NAME = "transactions.csv";

     // Private Constructor: This prevents anyone from creating a new FileManager()
     // The class is only meant to be used as a tool (utility class), not as an object that holds data.
    private FileManager() {
        // intentionally empty
    }

     // Method: ensureFileExists()
     // Purpose: Makes sure the file exists before we try reading or writing it, if the file does NOT exist, it creates it.
    public static void ensureFileExists() {
        try {
            // Create a reference to the file name in memory
            File file = new File(FILE_NAME);

            // Check if the file does not exist yet
            if (!file.exists()) {

                 // If missing, create a new empty file
                file.createNewFile();
            }

        } catch (IOException e) {
             // If something goes wrong (like no permission to create file), show an error message instead of crashing
            System.out.println("Error creating file: " + e.getMessage());
        }
    }
     // Method: readTransactions()
     // Purpose: Reads all lines from transactions.csv and converts each line into a Transaction object
     // Returns: A list of Transaction objects
    public static List<Transaction> readTransactions() {

        // Make sure the file exists before trying to read it
        ensureFileExists();

        // Create an empty list to store transactions we read from file
        List<Transaction> list = new ArrayList<>();

        // Try: Automatically closes the file after reading is done
        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            // Read the file one line at a time until there are no more line
            while ((line = reader.readLine()) != null) {

                // Skip header row if it exists (like: date|type|amount...)
                if (line.toLowerCase().startsWith("date|")) {
                    continue;
                }
                 // Split the line into parts using | as separator
                 // Example: 2024-01-01|Food|Lunch|Expense|12.50
                 // Results:
                 // parts[0] = 2024-01-01
                 // parts[1] = Food
                 // parts[2] = Lunch
                 // parts[3] = Expense
                 // parts[4] = 12.50
                String[] parts = line.split("\\|");

                 // Only process the line if it has exactly 5 parts (to avoid broken/corrupt data)
                if (parts.length == 5) {

                    try {
                        // Convert amount from text to number (double)
                        double amount = Double.parseDouble(parts[4]);

                        // Create a Transaction object and add it to the list
                        list.add(new Transaction(
                                parts[0], // date
                                parts[1], // category/type
                                parts[2], // description
                                parts[3], // sub-type or label
                                amount    // numeric value
                        ));

                    } catch (NumberFormatException e) {
                         // If amount is not a valid number, skip this line
                        System.out.println("Skipping bad data: " + line);
                    }
                }
            }

        } catch (IOException e) {
           // If file cannot be read, show error instead of crashing
            System.out.println("Error reading file: " + e.getMessage());
        }
         // Return the full list of transactions we loaded
        return list;
    }

  // Method: saveTransaction()
  // Purpose: Adds a new Transaction to the end of the file
    public static void saveTransaction(Transaction t) {

         // Try: Open file in APPEND mode (true = do not overwrite file)
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME, true))) {

            // Convert Transaction object into CSV text format
            // Example Output: 2024-01-01|Food|Lunch|Expense|12.50
            writer.write(t.toCSV());

            // Move to next line so next transaction is on a new row
            writer.newLine();

        } catch (IOException e) {
            // If writing fails, show error message
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}