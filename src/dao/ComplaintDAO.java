package dao;

import model.Complaint;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComplaintDAO {
    public boolean addComplaint(Complaint c) {
        String sql = "INSERT INTO complaints (student_id, category, description) VALUES (?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getStudentId()); ps.setString(2, c.getCategory()); ps.setString(3, c.getDescription());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean updateStatus(int id, String status) {
        String sql = "UPDATE complaints SET status=?" + (status.equals("Resolved") ? ", resolved_at=NOW()" : "") + " WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status); ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public List<Complaint> getAllComplaints() {
        List<Complaint> list = new ArrayList<>();
        String sql = "SELECT * FROM complaints ORDER BY id DESC";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Complaint c = new Complaint();
                c.setId(rs.getInt("id")); c.setStudentId(rs.getString("student_id"));
                c.setCategory(rs.getString("category")); c.setDescription(rs.getString("description"));
                c.setStatus(rs.getString("status")); c.setCreatedAt(rs.getString("created_at"));
                c.setResolvedAt(rs.getString("resolved_at"));
                list.add(c);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public int getPendingCount() {
        String sql = "SELECT COUNT(*) FROM complaints WHERE status='Pending'";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
}
