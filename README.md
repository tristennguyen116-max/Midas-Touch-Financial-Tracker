# Midas-Touch-Financial-Tracker
Capstone 1 Accounting Ledger App: Midas' Touch
Accounting Ledger Application

Project Overview
This Accounting Ledger Application named Midas' Touch is a Java-based Command Line Interface (CLI) tool designed to help users track financial transactions for personal or business use. It allows users to efficiently record deposits and payments, view transaction history (the "Ledger"), and run specific financial reports to analyze their spending and income.
All data is stored locally in a pipe-delimited CSV file (transactions.csv), ensuring that your financial data persists between application sessions.

Key Features

Home Screen
The entry point of the application provides the following options:
•	Add Deposit: Prompt for information to record a new deposit.
•	Make Payment (Debit): Prompt for information to record a new payment.
•	Ledger: Navigate to the ledger management screen.
•	Exit: Safely close the application.

Ledger Screen
The ledger displays all recorded transactions, sorted from newest to oldest. Users can filter the view by:
•	All Entries: See the complete history of transactions.
•	Deposits: View only incoming funds.
•	Payments: View only outgoing expenses.
•	Reports: Access a sub-menu for detailed data analysis.

Reports & Searching
The application includes pre-defined reports and search tools:
•	Time-based Reports: Month-to-Date, Previous Month, Year-to-Date, and Previous Year.
•	Search by Vendor: Instantly find all transactions associated with a specific vendor.
•	Custom Search (Bonus Feature): Advanced filtering by start/end dates, description, vendor, or specific amounts.

Technologies Used
•	Java: Core application logic and object-oriented structure.
•	File I/O: Reading from and writing to transactions.csv.
•	GitHub Project Board: Used to manage development through user stories.

Data Format
The application uses a specific pipe-delimited format for the transactions.csv file: date|time|description|vendor|amount
Example: 2023-04-15|10:13:25|ergonomic keyboard|Amazon|-89.50

How to Run the Project
1.	Clone the Repository
2.	Navigate to the Directory
3.	Ensure Java is Installed: Make sure you have the Java Development Kit (JDK) installed on your machine.

4.	Compile and Run:
o	Open the project in your preferred IDE (e.g., IntelliJ, Eclipse, or VS Code).
o	Locate the main class file (the one containing the main method).
o	Run the application from your IDE or via the terminal.
5.	Transactions File: Ensure the transactions.csv file is in the root directory of the project for the application to load existing data.

Project Structure & Development
This project followed professional development standards:
•	GitHub Project Board: Used to track progress via user stories.
•	Commit History: Meaningful commits were made for each significant piece of work
