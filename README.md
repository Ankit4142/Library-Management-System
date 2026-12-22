# Library Management System

A menu-driven, console-based Library Management System built in Java. It demonstrates object-oriented programming, book issue and return workflows, input validation, and custom exception handling.

## Developer

**Developed by:** Ankit Kumar

## Features

- Add and view books
- Register library members
- Issue a book to a registered member
- Return an issued book
- Prevent duplicate book and member IDs
- Validate missing IDs and invalid operations
- Handle invalid menu input and custom library errors

## Technologies

- Java
- Object-Oriented Programming (OOP)
- Java Collections (`LinkedHashMap`)
- Exception Handling

## Project Structure

```text
Library-Management-System/
├── Main.java
├── Library.java
├── LibraryItem.java
├── Book.java
├── LibraryMember.java
├── LibraryException.java
└── README.md
```

## Run the Project

Install a JDK, open a terminal in this project folder, and run:

```bash
javac *.java
java Main
```

## Note

This is a beginner-friendly console application. It stores books and members in memory, so the data resets when the program exits. Database storage and graphical user interface are not included.