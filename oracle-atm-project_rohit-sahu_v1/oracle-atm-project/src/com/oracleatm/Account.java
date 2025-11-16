package com.oracleatm;

public class Account {
    private long id;
    private String username;
    private String pin;
    private double balance;

    public Account(long id, String username, String pin, double balance) {
        this.id = id;
        this.username = username;
        this.pin = pin;
        this.balance = balance;
    }

    public long getId() { return id; }
    public String getUsername() { return username; }
    public String getPin() { return pin; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}
