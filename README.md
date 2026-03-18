# Task 3: ATM Interface

A comprehensive, console-based ATM application following Object-Oriented Programming (OOP) principles with five distinct classes.

## Class Structure
1.  **`ATM.java`**: The main entry point. Handles the user interface, menu system, and high-level logic.
2.  **`Bank.java`**: Manages the collection of users and handles authentication processes.
3.  **`User.java`**: Represents a system user with a unique ID, PIN, and an associated bank account.
4.  **`Account.java`**: Manages the financial logic including balance tracking, deposits, withdrawals, and transaction history.
5.  **`Transaction.java`**: A data class that stores details (type, amount, timestamp) for every operation performed.

## Features
- **Secure Authentication**: Requires User ID and PIN to access.
- **Transaction History**: View a detailed log of all your actions with timestamps.
- **Withdrawal**: Securely deduct money from your balance.
- **Deposit**: Add money to your account instantly.
- **Transfer**: Transfer funds between different users in the system.
- **Quit**: Securely exit the application.

## Credentials for Demo
- **User 1**: ID: `admin`, PIN: `1234`
- **User 2**: ID: `user1`, PIN: `4321`

## How to Run
1.  **Compile**:
    ```bash
    javac *.java
    ```
2.  **Run**:
    ```bash
    java ATM
    ```
