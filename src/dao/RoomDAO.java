package dao;

import model.Room;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomDAO {
    public boolean addRoom(Room r) {
        String sql = "INSERT INTO rooms (room_number, room_type, capacity, occupied, floor, status) VALUES (?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getRoomNumber()); ps.setString(2, r.getRoomType()); ps.setInt(3, r.getCapacity());
            ps.setInt(4, r.getOccupied()); ps.setInt(5, r.getFloor()); ps.setString(6, r.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean updateRoom(Room r) {
        String sql = "UPDATE rooms SET room_type=?, capacity=?, occupied=?, floor=?, status=? WHERE room_number=?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getRoomType()); ps.setInt(2, r.getCapacity()); ps.setInt(3, r.getOccupied());
            ps.setInt(4, r.getFloor()); ps.setString(5, r.getStatus()); ps.setString(6, r.getRoomNumber());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean deleteRoom(String roomNumber) {
        String sql = "DELETE FROM rooms WHERE room_number=?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, roomNumber);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public List<Room> getAllRooms() {
        List<Room> list = new ArrayList<>();
        String sql = "SELECT * FROM rooms";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Room(rs.getString("room_number"), rs.getString("room_type"), rs.getInt("capacity"),
                    rs.getInt("occupied"), rs.getInt("floor"), rs.getString("status")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<Room> getAvailableRooms() {
        List<Room> list = new ArrayList<>();
        String sql = "SELECT * FROM rooms WHERE status='Available'";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Room(rs.getString("room_number"), rs.getString("room_type"), rs.getInt("capacity"),
                    rs.getInt("occupied"), rs.getInt("floor"), rs.getString("status")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public int getAvailableCount() {
        String sql = "SELECT COUNT(*) FROM rooms WHERE status='Available'";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    public int getOccupiedCount() {
        String sql = "SELECT COUNT(*) FROM rooms WHERE status='Full'";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    public void incrementOccupied(String roomNumber) {
        String sql = "UPDATE rooms SET occupied = occupied + 1 WHERE room_number=?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, roomNumber); ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
        checkAndUpdateStatus(roomNumber);
    }

    public void decrementOccupied(String roomNumber) {
        String sql = "UPDATE rooms SET occupied = GREATEST(occupied - 1, 0) WHERE room_number=?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, roomNumber); ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
        checkAndUpdateStatus(roomNumber);
    }

    private void checkAndUpdateStatus(String roomNumber) {
        String sql = "UPDATE rooms SET status = CASE WHEN occupied >= capacity THEN 'Full' ELSE 'Available' END WHERE room_number=?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, roomNumber); ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
