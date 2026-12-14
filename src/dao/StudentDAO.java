package dao;

import java.sql.*;
import config.DBConnection;
import java.util.ArrayList;
import model.Student;

public class StudentDAO {
    public void addStudent(Student s) throws SQLException {
        String sql = "INSERT INTO students(roll_no,name,course,email,semester,xp) VALUES(?,?,?,?,?,0)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getRollNo());
            ps.setString(2, s.getName());
            ps.setString(3, s.getCourse());
            ps.setString(4, s.getEmail());
            ps.setInt(5, s.getSemester());
            ps.executeUpdate();
        }
    }

    public Student getStudent(String rollNo) throws SQLException {
        String sql = "SELECT * FROM students WHERE roll_no=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rollNo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapStudent(rs);
            }
        }
        return null;
    }

    public void updateStudent(String rollNo, String name, String course, int semester) throws SQLException {
        String sql = "UPDATE students SET name=?, course=?, semester=? WHERE roll_no=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, course);
            ps.setInt(3, semester);
            ps.setString(4, rollNo);
            if (ps.executeUpdate() == 0) throw new SQLException("Student not found.");
        }
    }

    public ArrayList<Student> getLeaderboard() throws SQLException {
        ArrayList<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY xp DESC, name";
        try (Connection con = DBConnection.getConnection(); Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) students.add(mapStudent(rs));
        }
        return students;
    }

    private Student mapStudent(ResultSet rs) throws SQLException {
        return new Student(rs.getString("roll_no"), rs.getString("name"), rs.getString("course"),
                rs.getString("email"), rs.getInt("semester"), rs.getInt("xp"));
    }
}
