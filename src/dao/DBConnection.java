package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {

    // The database file name
    private static final String URL = "jdbc:sqlite:medicine.db";

    static {
        try {
            // Load the SQLite JDBC driver
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // Method to get DB connection
    public static Connection getConnection() throws SQLException {
        Connection con = DriverManager.getConnection(URL);

        // Enable foreign key support in SQLite
        try (Statement st = con.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON");
        }

        return con;
    }
}
