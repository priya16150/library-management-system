# 📚 **LIBRARY MANAGEMENT SYSTEM**
## **FINE CALCULATION USING JAVA**

---

## 🔥 **PROJECT OVERVIEW**
This project is a **JAVA-BASED LIBRARY MANAGEMENT SYSTEM** designed to **CALCULATE FINES FOR LATE BOOK RETURNS**.  
It uses **CORE JAVA + OOPS CONCEPTS** to simulate a **REAL-WORLD LIBRARY SCENARIO** in a clean and structured way.

---

## 🎯 **PROBLEM STATEMENT**
In many libraries, **FINE CALCULATION IS DONE MANUALLY**, which can cause:
- Calculation errors  
- Time consumption  
- Inconsistent fine rules  

This system **AUTOMATICALLY CALCULATES THE FINE** based on predefined rules and validates user input.

---

## 🧠 **CONCEPTS USED**
- **OBJECT-ORIENTED PROGRAMMING (OOPS)**
- **ABSTRACTION** – `LibraryItem` (Abstract Class)
- **INHERITANCE** – `Book` extends `LibraryItem`
- **INTERFACE** – `FineRule`
- **POLYMORPHISM**
- **ENCAPSULATION**
- **EXCEPTION HANDLING**
- **CUSTOM EXCEPTION** – `InvalidDataException`
- **JAVA TIME API** – `LocalDate`, `DateTimeFormatter`

---

## 🏗️ **PROJECT STRUCTURE**
```
LIBRARY MANAGEMENT SYSTEM
│
├── FineRule (Interface)
├── InvalidDataException (Custom Exception)
├── LibraryItem (Abstract Class)
├── Book (Derived Class)
└── LibraryManagementSystem (Main Class)
```

---

## ⚙️ **HOW THE PROGRAM WORKS**
1. User enters **BOOK NAME**
2. User enters **DUE DATE** (dd/MM/yyyy)
3. User enters **RETURN DATE** (dd/MM/yyyy)
4. System calculates **NUMBER OF LATE DAYS**
5. Fine is calculated as **₹5 PER DAY**
6. Output displays **BOOK NAME & FINE AMOUNT**

---

## 💰 **FINE CALCULATION LOGIC**
- **RETURN ON / BEFORE DUE DATE → ₹0 FINE**
- **RETURN AFTER DUE DATE → (Late Days × ₹5)**

---

## ❗ **EXCEPTION HANDLING**
- **DateTimeParseException**  
  → Raised when date format is invalid  
- **InvalidDataException**  
  → Custom exception for invalid inputs (future extension)

---

## 🧪 **SAMPLE INPUT**
```
Enter book name: Java Programming
Enter due date : 10/02/2026
Enter return date : 15/02/2026
```

## ✅ **SAMPLE OUTPUT**
```
Book name : Java Programming
Fine amount : 25
```

---

## 🚀 **CONCLUSION**
The **LIBRARY MANAGEMENT SYSTEM** effectively demonstrates how **CORE JAVA AND OOPS CONCEPTS** can be used to solve **REAL-WORLD PROBLEMS**.  
This project is **BEGINNER-FRIENDLY**, **LOGICAL**, and **EASY TO EXTEND** with features like:
- Multiple books
- User accounts
- File handling
- Database connectivity

---

### ✅ **STATUS: SUBMISSION READY**
