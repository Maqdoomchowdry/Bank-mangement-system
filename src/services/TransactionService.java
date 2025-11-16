package services;

import database.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionService {

    // 1. Record a transaction
    public void recordTransaction(int accountNumber, String type, double amount) {
        String sql = "INSERT INTO transactions (account_number, type, amount) VALUES (?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, accountNumber);
            ps.setString(2, type);
            ps.setDouble(3, amount);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error Recording Transaction: " + e.getMessage());
        }
    }

    // 2. Get last 10 transactions (Mini Statement)
    public List<String> getMiniStatement(int accountNumber) {
        List<String> statement = new ArrayList<>();

        String sql = "SELECT * FROM transactions WHERE account_number = ? ORDER BY date DESC LIMIT 10";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, accountNumber);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String line = rs.getString("date") +
                        " | " + rs.getString("type") +
                        " | ₹" + rs.getDouble("amount");
                statement.add(line);
            }

        } catch (Exception e) {
            System.out.println("Error Fetching Mini Statement: " + e.getMessage());
        }

        return statement;
    }
}

