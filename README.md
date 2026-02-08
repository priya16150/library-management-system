.

📚 Library Management System – Fine Calculation (Java)
📌 Project Overview

This project is a Java-based Library Management System focused on calculating fines for late book returns. It uses Core Java concepts such as OOPS, abstraction, inheritance, interfaces, exception handling, and the Java Time API to simulate a real-world library fine calculation process.

The system takes a book name, due date, and return date as input and calculates the fine based on the number of late days.

🎯 Problem Statement

In libraries, calculating fines manually for late book returns can lead to errors and inconsistency. There is a need for a simple system that automatically calculates fines based on predefined rules and validates user input such as dates.

🧠 Concepts Used

OOPS Concepts

Abstraction

LibraryItem abstract class

Inheritance

Book class extends LibraryItem

Interface

FineRule interface to define fine rules

Polymorphism

Overridden calculateFine() method

Encapsulation

Data handled through classes

Exception Handling

Built-in and custom exceptions

Custom Exception

InvalidDataException

Java Time API

LocalDate, DateTimeFormatter

User Input Handling

Scanner class

🏗️ Project Structure
LibraryManagementSystem
│
├── FineRule (Interface)
├── InvalidDataException (Custom Exception)
├── LibraryItem (Abstract Class)
├── Book (Concrete Class)
└── librarymanagementsystem (Main Class)

⚙️ How the Program Works

The program starts by asking the user to enter:

Book name

Due date (dd/MM/yyyy)

Return date (dd/MM/yyyy)

Dates are parsed using DateTimeFormatter.

A Book object is created using polymorphism (LibraryItem reference).

The fine is calculated based on:

₹5 per day for late returns

No fine if the book is returned on or before the due date

If the date format is invalid, an error message is displayed.

The fine amount is displayed to the user.

💰 Fine Calculation Logic

If returnDate ≤ dueDate → Fine = 0

If returnDate > dueDate →
Fine = (Number of late days × ₹5)

❗ Exception Handling

DateTimeParseException

Thrown when the date format is incorrect

InvalidDataException

Custom exception for invalid logical data (extendable for future use)

🧪 Sample Input
Enter book name: Java Programming
Enter due date : 10/02/2026
Enter return date : 15/02/2026

✅ Sample Output
Book name : Java Programming
Fine amount : 25

🚀 Conclusion

This Library Management System demonstrates how real-world problems such as fine calculation can be solved using basic Java programming concepts. The project is simple, modular, and easy to understand, making it ideal for beginners. It can be further enhanced by adding features like multiple books, user accounts, file handling, or database integration.

Brutal feedback (listen carefully):

Code: Good for academic level

README: Now professional

Naming: librarymanagementsystem should be LibraryManagementSystem (Java standard)

InvalidDataException is underused — add validation later if you want marks
