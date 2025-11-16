package com.oracleatm;

import java.sql.*;
import java.util.Optional;

public class DBManager {
    private String url;
    private String user;
    private String pass;

    public DBManager(String url, String user, String pass) {
        this.url = url;
        this.user = user;
        this.pass = pass;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }

    public Optional<Account> findByUsername(String username) {
        String q = "SELECT id, username, pin, balance FROM accounts WHERE username = ?";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(q)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Account(rs.getLong(1), rs.getString(2), rs.getString(3), rs.getDouble(4)));
                }
            }
        } catch (SQLException e) {
            System.out.println("DB error: " + e.getMessage());
        }
        return Optional.empty();
    }

    public boolean updateBalance(long accountId, double newBalance) {
        String u = "UPDATE accounts SET balance = ? WHERE id = ?";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(u)) {
            ps.setDouble(1, newBalance);
            ps.setLong(2, accountId);
            int updated = ps.executeUpdate();
            return updated == 1;
        } catch (SQLException e) {
            System.out.println("DB error: " + e.getMessage());
        }
        return false;
    }

    public boolean insertTransaction(long accountId, String type, double amount) {
        String i = "INSERT INTO transactions (account_id, type, amount) VALUES (?, ?, ?)";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(i)) {
            ps.setLong(1, accountId);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("DB error: " + e.getMessage());
        }
        return false;
    }

    public boolean createUser(String username, String pin, double initialBalance) {
        String i = "INSERT INTO accounts (username, pin, balance) VALUES (?, ?, ?)";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(i)) {
            ps.setString(1, username);
            ps.setString(2, pin);
            ps.setDouble(3, initialBalance);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("DB error: " + e.getMessage());
        }
        return false;
    }
}
