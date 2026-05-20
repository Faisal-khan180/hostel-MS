package dao;

import model.Visitor;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VisitorDAO {
    public boolean addVisitor(Visitor v) {
        String sql = "INSERT INTO visitors (visitor_name, phone, student_id, visit_date, entry_time, purpose) VALUES (?,?,?,CURDATE(),CURTIME(),?)";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getVisitorName()); ps.setString(2, v.getPhone());
            ps.setString(3, v.getStudentId()); ps.setString(4, v.getPurpose());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean markExit(int id) {
        String sql = "UPDATE visitors SET exit_time=CURTIME() WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public List<Visitor> getAllVisitors() {
        List<Visitor> list = new ArrayList<>();
        String sql = "SELECT * FROM visitors ORDER BY id DESC";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Visitor v = new Visitor();
                v.setId(rs.getInt("id")); v.setVisitorName(rs.getString("visitor_name"));
                v.setPhone(rs.getString("phone")); v.setStudentId(rs.getString("student_id"));
                v.setVisitDate(rs.getString("visit_date")); v.setEntryTime(rs.getString("entry_time"));
                v.setExitTime(rs.getString("exit_time")); v.setPurpose(rs.getString("purpose"));
                list.add(v);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
