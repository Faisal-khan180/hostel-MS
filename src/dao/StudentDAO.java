package dao;

import model.Student;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public boolean addStudent(Student s) {
        String sql = "INSERT INTO students (student_id, name, course, contact, address, id_proof, room_number) VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getStudentId()); ps.setString(2, s.getName()); ps.setString(3, s.getCourse());
            ps.setString(4, s.getContact()); ps.setString(5, s.getAddress()); ps.setString(6, s.getIdProof());
            ps.setString(7, s.getRoomNumber());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean updateStudent(Student s) {
        String sql = "UPDATE students SET name=?, course=?, contact=?, address=?, id_proof=?, room_number=? WHERE student_id=?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getName()); ps.setString(2, s.getCourse()); ps.setString(3, s.getContact());
            ps.setString(4, s.getAddress()); ps.setString(5, s.getIdProof()); ps.setString(6, s.getRoomNumber());
            ps.setString(7, s.getStudentId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean deleteStudent(String studentId) {
        String sql = "DELETE FROM students WHERE student_id=?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Student(rs.getString("student_id"), rs.getString("name"), rs.getString("course"),
                    rs.getString("contact"), rs.getString("address"), rs.getString("id_proof"), rs.getString("room_number")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<Student> searchStudents(String keyword) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE name LIKE ? OR student_id LIKE ? OR course LIKE ?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw); ps.setString(2, kw); ps.setString(3, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Student(rs.getString("student_id"), rs.getString("name"), rs.getString("course"),
                    rs.getString("contact"), rs.getString("address"), rs.getString("id_proof"), rs.getString("room_number")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public int getTotalStudents() {
        String sql = "SELECT COUNT(*) FROM students";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    public String generateStudentId() {
        String sql = "SELECT student_id FROM students ORDER BY student_id DESC LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                String last = rs.getString(1);
                int num = Integer.parseInt(last.replace("STU", "")) + 1;
                return String.format("STU%04d", num);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return "STU0001";
    }
}
