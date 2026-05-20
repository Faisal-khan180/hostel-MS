package dao;

import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CheckInDAO {
    public boolean checkIn(String studentId, String roomNumber) {
        String sql = "INSERT INTO checkin_checkout (student_id, room_number, check_in_date, status) VALUES (?,?,CURDATE(),'Checked In')";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId); ps.setString(2, roomNumber);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean checkOut(int id) {
        String sql = "UPDATE checkin_checkout SET check_out_date=CURDATE(), status='Checked Out' WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public String getRoomForCheckout(int id) {
        String sql = "SELECT room_number FROM checkin_checkout WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id); ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getString(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public List<Object[]> getAllRecords() {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT c.id, c.student_id, s.name, c.room_number, c.check_in_date, c.check_out_date, c.status " +
                     "FROM checkin_checkout c LEFT JOIN students s ON c.student_id=s.student_id ORDER BY c.id DESC";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4),
                    rs.getString(5), rs.getString(6), rs.getString(7)});
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
