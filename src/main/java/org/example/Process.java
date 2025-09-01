package org.example;

import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Process {
    Scanner sc = new Scanner(System.in);
    private static final String DB_URL = "jdbc:mysql://localhost:3306/BankDB";
    private static final String DB_USER = "root";  // replace with your database username
    private static final String DB_PASSWORD = "root";  // replace with your database password


    public void openAccount() {
        System.out.print("Enter Account No: ");
        String accno = sc.next();
        System.out.print("Enter Account type: ");
        String acc_type = sc.next();
        System.out.print("Enter Name: ");
        String name = sc.next();

        long balance = 0;
        boolean validInput = false;

        while (!validInput) {
            System.out.print("Enter Balance: ");
            try {
                balance = sc.nextLong();
                validInput = true;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a numeric value for the balance.");
                sc.next(); // Clear the invalid input
            }
        }

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String sql = "INSERT INTO BankInfo (accno, name, acc_type, balance) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, accno);
                pstmt.setString(2, name);
                pstmt.setString(3, acc_type);
                pstmt.setLong(4, balance);
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println("------YOUR ACCOUNT DETAILS IS -------");
        System.out.println("Name of account holder :: " + name);
        System.out.println("Account no             :: " + accno);
        System.out.println("Account type           :: " + acc_type);
        System.out.println("Balance                :: " + balance);
    }

    public void demoAccount() {
        int demoBalance = 50000;
        System.out.println("Name of account holder :: Demo user");
        System.out.println("Account no             :: 8529637412");
        System.out.println("Account type           :: demo");
        System.out.println("Balance                :: " + demoBalance);
    }

    public void deposit() {
        System.out.println("Enter the Account No you want to deposit into:");
        String accno = sc.next();
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String selectSql = "SELECT balance FROM BankInfo WHERE accno = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(selectSql)) {
                pstmt.setString(1, accno);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        System.out.println("Enter the Amount you want to deposit ::");
                        int deposit = sc.nextInt();
                        long newBalance = rs.getLong("balance") + deposit;
                        String updateSql = "UPDATE BankInfo SET balance = ? WHERE accno = ?";
                        try (PreparedStatement updatePstmt = conn.prepareStatement(updateSql)) {
                            updatePstmt.setLong(1, newBalance);
                            updatePstmt.setString(2, accno);
                            updatePstmt.executeUpdate();
                        }
                        System.out.println(" " + deposit + " is deposited into your Account");
                        System.out.println("Current Available Balance is Rs = " + newBalance);
                    } else {
                        System.out.println("Account not found!");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void withdraw() {
        System.out.println("Enter the Account No you want to withdraw from:");
        String accno = sc.next();
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String selectSql = "SELECT balance FROM BankInfo WHERE accno = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(selectSql)) {
                pstmt.setString(1, accno);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        System.out.println("Enter the Amount you want to withdraw:");
                        int withdraw = sc.nextInt();
                        long balance = rs.getLong("balance");
                        if (withdraw < balance) {
                            long newBalance = balance - withdraw;
                            String updateSql = "UPDATE BankInfo SET balance = ? WHERE accno = ?";
                            try (PreparedStatement updatePstmt = conn.prepareStatement(updateSql)) {
                                updatePstmt.setLong(1, newBalance);
                                updatePstmt.setString(2, accno);
                                updatePstmt.executeUpdate();
                            }
                            System.out.println(" " + withdraw + " is withdrawn from your Account");
                            System.out.println("Current Available Balance is Rs  ::" + newBalance);
                        } else {
                            System.out.println("Low Balance");
                            System.out.println("Current Available Balance is Rs  ::" + balance);
                        }
                    } else {
                        System.out.println("Account not found!");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void checkBalance() {
        System.out.println("Enter the Account No to check balance:");
        String accno = sc.next();
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String selectSql = "SELECT * FROM BankInfo WHERE accno = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(selectSql)) {
                pstmt.setString(1, accno);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        System.out.println("Your name is           :: " + rs.getString("name"));
                        System.out.println("Account no             :: " + rs.getString("accno"));
                        System.out.println("Account type           :: " + rs.getString("acc_type"));
                        System.out.println("Balance                :: " + rs.getLong("balance"));
                        System.out.println("THANKS FOR BALANCE CHECKING ");
                    } else {
                        System.out.println("Account not found!");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteAccount() {
        System.out.println("Enter the Account No to delete:");
        String accno = sc.next();
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String deleteSql = "DELETE FROM BankInfo WHERE accno = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(deleteSql)) {
                pstmt.setString(1, accno);
                int rowsAffected = pstmt.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("Account " + accno + " deleted successfully.");
                } else {
                    System.out.println("Account not found!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void displayAllAccounts() {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String selectSql = "SELECT * FROM BankInfo";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(selectSql)) {
                if (!rs.next()) {
                    System.out.println("No accounts available.");
                } else {
                    do {
                        System.out.println("Account No: " + rs.getString("accno"));
                        System.out.println("Name: " + rs.getString("name"));
                        System.out.println("-------------------------------------------------");
                    } while (rs.next());
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
