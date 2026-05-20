package dao;

import model.Fee;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeeDAO {
    public boolean addFee(Fee f) {
        String sql = "INSERT INTO fees (student_id, fee_type, amount, due_date, status) VALUES (?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, f.getStudentId()); ps.setString(2, f.getFeeType()); ps.setDouble(3, f.getAmount());
            ps.setString(4, f.getDueDate()); ps.setString(5, f.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean markAsPaid(int id) {
        String sql = "UPDATE fees SET status='Paid', paid_date=CURDATE() WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public List<Fee> getAllFees() {
        List<Fee> list = new ArrayList<>();
        String sql = "SELECT * FROM fees ORDER BY id DESC";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Fee f = new Fee();
                f.setId(rs.getInt("id")); f.setStudentId(rs.getString("student_id")); f.setFeeType(rs.getString("fee_type"));
                f.setAmount(rs.getDouble("amount")); f.setDueDate(rs.getString("due_date"));
                f.setPaidDate(rs.getString("paid_date")); f.setStatus(rs.getString("status"));
                list.add(f);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public double getTotalPendingFees() {
        String sql = "SELECT COALESCE(SUM(amount),0) FROM fees WHERE status IN ('Unpaid','Overdue')";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    public double getTotalCollected() {
        String sql = "SELECT COALESCE(SUM(amount),0) FROM fees WHERE status='Paid'";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
}
