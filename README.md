# Banking System Application (JDBC)

## Description
This is a simple console-based Banking System built in Java using JDBC.  
It allows users to create accounts, deposit money, withdraw money, check balances, delete accounts, and view all accounts.  
All account information is stored in a MySQL database.

---

## Features
- Create a new bank account
- Check account balance
- Deposit money into account
- Withdraw money from account
- Demo account for testing
- Delete an account
- Display all accounts

---

## Technologies Used
- Java
- JDBC (Java Database Connectivity)
- MySQL
- Scanner (for user input)

---

## Setup Instructions

1. **Install Java** and **MySQL** on your computer.
2. **Create a database** in MySQL called `BankDB`.
3. **Create a table** `BankInfo` with the following structure:

```sql
CREATE TABLE BankInfo (
    accno VARCHAR(20) PRIMARY KEY,
    name VARCHAR(50),
    acc_type VARCHAR(20),
    balance BIGINT
);
