package dao;

import model.MessPlan;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessDAO {
    public boolean addMessPlan(MessPlan m) {
        String sql = "INSERT INTO mess (student_id, plan_type, month, charges, status) VALUES (?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getStudentId()); ps.setString(2, m.getPlanType());
            ps.setString(3, m.getMonth()); ps.setDouble(4, m.getCharges()); ps.setString(5, m.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public List<MessPlan> getAllMessPlans() {
        List<MessPlan> list = new ArrayList<>();
        String sql = "SELECT * FROM mess ORDER BY id DESC";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                MessPlan m = new MessPlan();
                m.setId(rs.getInt("id")); m.setStudentId(rs.getString("student_id"));
                m.setPlanType(rs.getString("plan_type")); m.setMonth(rs.getString("month"));
                m.setCharges(rs.getDouble("charges")); m.setStatus(rs.getString("status"));
                list.add(m);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean updateStatus(int id, String status) {
        String sql = "UPDATE mess SET status=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status); ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
}
