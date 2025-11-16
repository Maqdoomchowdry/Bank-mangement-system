package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/bankdb";
    private static final String USER = "root";
    private static final String PASS = "Maqdoom@709";  // change this

    public static Connection getConnection() {
        Connection conn = null;

        try {
            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Connected to Database");
        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        return conn;
    }
}
