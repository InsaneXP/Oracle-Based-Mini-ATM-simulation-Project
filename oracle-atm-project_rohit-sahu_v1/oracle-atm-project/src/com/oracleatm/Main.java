package com.oracleatm;

import java.util.Optional;
import java.util.Scanner;

public class Main {
    // Example JDBC URL for Oracle XE on localhost: jdbc:oracle:thin:@localhost:1521:XE
    private static final String JDBC_URL = "jdbc:oracle:thin:@localhost:1521:XE";
    private static final String DB_USER = "atmuser"; // change as needed
    private static final String DB_PASS = "atmpass"; // change as needed

    public static void main(String[] args) {
        DBManager db = new DBManager(JDBC_URL, DB_USER, DB_PASS);
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Oracle ATM (Demo) ===");
        while (true) {
            System.out.println("1) Login  2) Admin Login  3) Exit");
            System.out.print("Choice: ");
            String ch = sc.nextLine().trim();
            if (ch.equals("1")) {
                System.out.print("Username: "); String u = sc.nextLine().trim();
                System.out.print("PIN: "); String p = sc.nextLine().trim();
                Optional<Account> oa = db.findByUsername(u);
                if (oa.isPresent() && oa.get().getPin().equals(p)) {
                    userMenu(sc, db, oa.get());
                } else {
                    System.out.println("Invalid credentials."); 
                }
            } else if (ch.equals("2")) {
                System.out.print("Admin username: "); String u = sc.nextLine().trim();
                System.out.print("PIN: "); String p = sc.nextLine().trim();
                if ("admin".equals(u) && "0000".equals(p)) {
                    adminMenu(sc, db);
                } else System.out.println("Invalid admin credentials.");
            } else if (ch.equals("3")) {
                System.out.println("Goodbye"); break;
            } else {
                System.out.println("Invalid choice."); 
            }
        }
        sc.close();
    }

    private static void userMenu(Scanner sc, DBManager db, Account acc) {
        while (true) {
            System.out.println("\nUser: " + acc.getUsername());
            System.out.println("1) Balance 2) Deposit 3) Withdraw 4) Mini-statement 5) Logout");
            System.out.print("Choice: "); String ch = sc.nextLine().trim();
            if (ch.equals("1")) {
                System.out.println("Balance: " + acc.getBalance());
            } else if (ch.equals("2")) {
                System.out.print("Amount to deposit: ");
                double amt = Double.parseDouble(sc.nextLine().trim());
                double nb = acc.getBalance() + amt;
                if (db.updateBalance(acc.getId(), nb) && db.insertTransaction(acc.getId(), "DEPOSIT", amt)) {
                    acc.setBalance(nb);
                    System.out.println("Deposited. New balance: " + nb);
                } else System.out.println("Operation failed.");
            } else if (ch.equals("3")) {
                System.out.print("Amount to withdraw: ");
                double amt = Double.parseDouble(sc.nextLine().trim());
                if (amt <= acc.getBalance()) {
                    double nb = acc.getBalance() - amt;
                    if (db.updateBalance(acc.getId(), nb) && db.insertTransaction(acc.getId(), "WITHDRAW", amt)) {
                        acc.setBalance(nb);
                        System.out.println("Withdrawn. New balance: " + nb);
                    } else System.out.println("Operation failed.");
                } else System.out.println("Insufficient funds.");
            } else if (ch.equals("4")) {
                System.out.println("Mini-statement (latest 5):");
                // For brevity, this demo prints a simple message. Implement SELECT query to fetch transactions.
                System.out.println("(See database TRANSACTIONS table for records.)");
            } else if (ch.equals("5")) {
                break;
            } else {
                System.out.println("Invalid choice."); 
            }
        }
    }

    private static void adminMenu(Scanner sc, DBManager db) {
        while (true) {
            System.out.println("\nAdmin Menu: 1) Create user 2) Back");
            System.out.print("Choice: "); String ch = sc.nextLine().trim();
            if (ch.equals("1")) {
                System.out.print("Username: "); String uname = sc.nextLine().trim();
                System.out.print("PIN: "); String pin = sc.nextLine().trim();
                System.out.print("Initial balance: "); double bal = Double.parseDouble(sc.nextLine().trim());
                if (db.createUser(uname, pin, bal)) System.out.println("User created."); else System.out.println("Failed."); 
            } else if (ch.equals("2")) {
                break;
            } else {
                System.out.println("Invalid choice."); 
            }
        }
    }
}
