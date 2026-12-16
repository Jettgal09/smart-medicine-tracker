package setup;

import dao.DBConnection;
import java.sql.Connection;
import java.sql.Statement;

public class SetupDatabase {
    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            // 1. Users table
            String createUsers = "CREATE TABLE IF NOT EXISTS users ("
                    + "user_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "username TEXT UNIQUE NOT NULL, "
                    + "password TEXT NOT NULL"
                    + ");";
            st.execute(createUsers);

            // 2. Medicine table
            String createMedicine = "CREATE TABLE IF NOT EXISTS medicine ("
                    + "med_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "user_id INTEGER NOT NULL, "
                    + "name TEXT NOT NULL, "
                    + "type TEXT, "
                    + "stock_qty INTEGER DEFAULT 0, "
                    + "min_stock_alert INTEGER DEFAULT 3, "
                    + "notes TEXT, "
                    + "FOREIGN KEY (user_id) REFERENCES users(user_id)"
                    + ");";
            st.execute(createMedicine);

            // 3. Reminder table
            String createReminder = "CREATE TABLE IF NOT EXISTS reminder ("
                    + "rem_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "med_id INTEGER NOT NULL, "
                    + "time_of_day TEXT NOT NULL, "   // store as '08:00', '21:30'
                    + "frequency TEXT, "
                    + "active INTEGER DEFAULT 1, "
                    + "FOREIGN KEY (med_id) REFERENCES medicine(med_id)"
                    + ");";
            st.execute(createReminder);

            // 4. Intake log table
            String createLog = "CREATE TABLE IF NOT EXISTS intake_log ("
                    + "log_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "rem_id INTEGER NOT NULL, "
                    + "log_time TEXT NOT NULL, "      // store ISO datetime string
                    + "status TEXT, "                 // TAKEN / MISSED
                    + "FOREIGN KEY (rem_id) REFERENCES reminder(rem_id)"
                    + ");";
            st.execute(createLog);

            // Insert default user admin/admin if not exists
            String insertAdmin =
                    "INSERT INTO users (username, password) " +
                    "SELECT 'admin', 'admin' " +
                    "WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin');";
            st.execute(insertAdmin);

            System.out.println("Database setup complete!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
