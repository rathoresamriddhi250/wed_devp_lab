# Bank Account Management System (Java OOP)

A simple Java program demonstrating classes, objects, constructors, encapsulation, and independent object state.

## Files

- `BankAccount.java` — account details and deposit, withdrawal, balance-checking, and display methods.
- `Main.java` — creates two separate accounts and demonstrates their operations.

## Requirements

- Java Development Kit (JDK) installed
- Terminal or command prompt

## Compile and run

Open a terminal in this folder and run:

```bash
javac BankAccount.java Main.java
java Main
```

Each `BankAccount` object stores its own balance. A transaction on one account does not change the balance of the other account.
