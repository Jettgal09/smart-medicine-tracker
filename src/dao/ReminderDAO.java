package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReminderDAO {

    // Count all reminders for medicines belonging to a user
    public int countRemindersForUser(int userId) {
        String sql = "SELECT COUNT(*) AS cnt " +
                     "FROM reminder r " +
                     "JOIN medicine m ON r.med_id = m.med_id " +
                     "WHERE m.user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("cnt");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
