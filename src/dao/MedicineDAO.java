package dao;

import model.Medicine;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MedicineDAO {

    // Get all medicines for a user
    public List<Medicine> getAllMedicines(int userId) {
        List<Medicine> list = new ArrayList<>();

        String sql = "SELECT * FROM medicine WHERE user_id = ? ORDER BY name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Medicine m = mapRowToMedicine(rs);
                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Search medicines by name (LIKE %name%)
    public List<Medicine> searchByName(int userId, String namePart) {
        List<Medicine> list = new ArrayList<>();

        String sql = "SELECT * FROM medicine " +
                     "WHERE user_id = ? AND name LIKE ? ORDER BY name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, "%" + namePart + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Medicine m = mapRowToMedicine(rs);
                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Add new medicine
    public boolean addMedicine(Medicine m) {
        String sql = "INSERT INTO medicine " +
                "(user_id, name, type, stock_qty, min_stock_alert, notes) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, m.getUserId());
            ps.setString(2, m.getName());
            ps.setString(3, m.getType());
            ps.setInt(4, m.getStockQty());
            ps.setInt(5, m.getMinStockAlert());
            ps.setString(6, m.getNotes());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Update existing medicine
    public boolean updateMedicine(Medicine m) {
        String sql = "UPDATE medicine SET " +
                "name = ?, type = ?, stock_qty = ?, min_stock_alert = ?, notes = ? " +
                "WHERE med_id = ? AND user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, m.getName());
            ps.setString(2, m.getType());
            ps.setInt(3, m.getStockQty());
            ps.setInt(4, m.getMinStockAlert());
            ps.setString(5, m.getNotes());
            ps.setInt(6, m.getMedId());
            ps.setInt(7, m.getUserId());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete medicine
    public boolean deleteMedicine(int medId, int userId) {
        String sql = "DELETE FROM medicine WHERE med_id = ? AND user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, medId);
            ps.setInt(2, userId);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Helper method to convert ResultSet row → Medicine object
    private Medicine mapRowToMedicine(ResultSet rs) throws Exception {
        Medicine m = new Medicine();
        m.setMedId(rs.getInt("med_id"));
        m.setUserId(rs.getInt("user_id"));
        m.setName(rs.getString("name"));
        m.setType(rs.getString("type"));
        m.setStockQty(rs.getInt("stock_qty"));
        m.setMinStockAlert(rs.getInt("min_stock_alert"));
        m.setNotes(rs.getString("notes"));
        return m;
    }
    
    // Count all medicines for a user
    public int countMedicines(int userId) {
        String sql = "SELECT COUNT(*) AS cnt FROM medicine WHERE user_id = ?";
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

    // Count low stock medicines (stock < min_stock_alert)
    public int countLowStock(int userId) {
        String sql = "SELECT COUNT(*) AS cnt FROM medicine " +
                     "WHERE user_id = ? AND stock_qty < min_stock_alert";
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
    
    // Get all low stock medicines for a user
    public List<Medicine> getLowStockMedicines(int userId) {
        List<Medicine> list = new ArrayList<>();

        String sql = "SELECT * FROM medicine " +
                     "WHERE user_id = ? AND stock_qty < min_stock_alert " +
                     "ORDER BY name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Medicine m = mapRowToMedicine(rs);
                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


}
