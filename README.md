# CSC1029 Object Oriented Programming

**Module:** CSC1029 Object Oriented Programming — Queen's University Belfast  
**Year:** 1st Year (2022/23)  
**Language:** Java

## Assignment 1 — Book Application

A prototype Book application built from a UML class diagram.

- `BookType` — enumeration for book genres (Fiction, Non-Fiction, etc.)
- `Book` — class with attributes: title, author, ISBN, type, edition, summary, price
- `BookTester` — test harness for the Book class
- Two parts progressively building on the same model

## Assignment 2 — QUB Library Management System

A full console-based Library Management System contracted for QUB's Library Department.

### Classes & Interfaces
- `iBook`, `iLibrary`, `iLibraryBook` — interfaces defining core contracts
- `Book` — extended from Assignment 1
- `BookType`, `BookStatus` — enumerations for type and loan status
- `LibraryBook` — extends Book with ID, status, image, and loan count
- `Library` — manages an ArrayList of books with full CRUD and search
- `Lendable` — interface for borrowing/returning books
- `QUBLibrary` — console menu application
- `Menu` — UI layer

### Features
- List all books / filter by status
- Add / remove books with full validation (ISBN, title length, price, etc.)
- Borrow and return books
- Display ranked list by popularity (most borrowed)
- Book cover images support

## Technologies
- Java (OOP — classes, interfaces, enumerations, ArrayList)
- Eclipse IDE

## Author
Chirag Dahiya — Student ID: 40386757
