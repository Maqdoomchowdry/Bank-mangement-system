package services;

import database.DBConnection;
import models.Account;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountService {

    // 1. Create Account
    public boolean createAccount(Account account) {
        String sql = "INSERT INTO accounts (customer_id, account_type, balance) VALUES (?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, account.getCustomerId());
            ps.setString(2, account.getAccountType());
            ps.setDouble(3, account.getBalance());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            System.out.println("Error Creating Account: " + e.getMessage());
            return false;
        }
    }

    // 2. Fetch Account By Account Number
    public Account getAccount(int accountNumber) {
        String sql = "SELECT * FROM accounts WHERE account_number = ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, accountNumber);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Account(
                        rs.getInt("account_number"),
                        rs.getInt("customer_id"),
                        rs.getString("account_type"),
                        rs.getDouble("balance")
                );
            }
        } catch (Exception e) {
            System.out.println("Error Fetching Account: " + e.getMessage());
        }
        return null;
    }

    // 3. Get All Accounts
    public List<Account> getAllAccounts() {
        List<Account> list = new ArrayList<>();

        String sql = "SELECT * FROM accounts";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Account(
                        rs.getInt("account_number"),
                        rs.getInt("customer_id"),
                        rs.getString("account_type"),
                        rs.getDouble("balance")
                ));
            }
        } catch (Exception e) {
            System.out.println("Error Fetching Accounts: " + e.getMessage());
        }

        return list;
    }

    // 4. Deposit
    public boolean deposit(int accountNumber, double amount) {
        if (amount <= 0) return false;

        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDouble(1, amount);
            ps.setInt(2, accountNumber);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            System.out.println("Error Depositing: " + e.getMessage());
            return false;
        }
    }

    // 5. Withdraw
    public boolean withdraw(int accountNumber, double amount) {
        if (amount <= 0) return false;

        Account acc = getAccount(accountNumber);
        if (acc == null) return false;
        if (acc.getBalance() < amount) return false;  // insufficient funds

        String sql = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDouble(1, amount);
            ps.setInt(2, accountNumber);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            System.out.println("Error Withdrawing: " + e.getMessage());
            return false;
        }
    }

    // 6. Transfer
    public boolean transfer(int fromAcc, int toAcc, double amount) {
        if (amount <= 0) return false;

        Account sender = getAccount(fromAcc);
        Account receiver = getAccount(toAcc);

        if (sender == null || receiver == null) return false;
        if (sender.getBalance() < amount) return false;

        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            // deduct from sender
            PreparedStatement ps1 = conn.prepareStatement(
                    "UPDATE accounts SET balance = balance - ? WHERE account_number = ?");
            ps1.setDouble(1, amount);
            ps1.setInt(2, fromAcc);
            ps1.executeUpdate();

            // add to receiver
            PreparedStatement ps2 = conn.prepareStatement(
                    "UPDATE accounts SET balance = balance + ? WHERE account_number = ?");
            ps2.setDouble(1, amount);
            ps2.setInt(2, toAcc);
            ps2.executeUpdate();

            conn.commit();
            return true;

        } catch (Exception e) {
            System.out.println("Error Transferring: " + e.getMessage());

            try {
                if (conn != null) conn.rollback();
            } catch (Exception ex) {
                System.out.println("Rollback Error: " + ex.getMessage());
            }

            return false;
        }
    }
}

