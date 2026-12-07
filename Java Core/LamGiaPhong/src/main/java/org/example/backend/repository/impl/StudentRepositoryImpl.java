package org.example.backend.repository.impl;

import org.example.backend.repository.IStudentRepository;
import org.example.backend.service.ILecturerService;
import org.example.entity.Major;
import org.example.entity.Student;
import org.example.utils.JDBCUtils;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryImpl implements IStudentRepository {
    @Override
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        Connection conn = null;
        String sql = "SELECT s.student_id, s.full_name, s.email, s.date_of_birth, m.major_id, m.major_name\n" +
                "FROM `Student` s \n" +
                "LEFT JOIN `Major` m ON s.major_id = m.major_id";
        try {
            conn = JDBCUtils.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                int id = rs.getInt("student_id");
                String fullName = rs.getString("full_name");
                String email = rs.getString("email");
                Date dobSql = rs.getDate("date_of_birth");
                LocalDate dob = (dobSql != null) ? dobSql.toLocalDate() : null;

                int majorId = rs.getInt("major_id");
                String majorName = rs.getString("major_name");
                Major major = new Major(majorId, majorName);

                students.add(new Student(id, fullName, email, dob, major));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(conn);
        }
        return students;
    }

    @Override
    public boolean existsByEmail(String email) {
        Connection conn = null;
        String sql = "SELECT 1 FROM `Student` WHERE email = ?";
        try {
            conn = JDBCUtils.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(conn);
        }
        return false;
    }

    @Override
    public boolean create(Student student) {
        Connection conn = null;
        String sql = "INSERT INTO `Student` (full_name, email, date_of_birth, major_id) VALUES (?, ?, ?, ?)";
        try {
            conn = JDBCUtils.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, student.getFullName());
            pstmt.setString(2, student.getEmail());
            pstmt.setDate(3, student.getDateOfBirth() != null ? Date.valueOf(student.getDateOfBirth()) : null);
            pstmt.setInt(4, student.getMajor().getMajorId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(conn);
        }
        return false;
    }

    @Override
    public boolean updateMajor(int studentId, int majorId) {
        Connection conn = null;
        String sql = "UPDATE `Student` SET major_id = ? WHERE student_id = ?";
        try {
            conn = JDBCUtils.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, majorId);
            pstmt.setInt(2, studentId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(conn);
        }
        return false;
    }

    @Override
    public boolean deleteById(int studentId) {
        Connection conn = null;
        String sql = "DELETE FROM `Student` WHERE student_id = ?";
        try {
            conn = JDBCUtils.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, studentId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(conn);
        }
        return false;
    }

    @Override
    public List<Student> findByMajorName(String majorName) {
        Connection conn = null;
        List<Student> students = new ArrayList<>();
        String sql = "SELECT s.student_id, s.full_name, s.email, s.date_of_birth, m.major_id, m.major_name\n" +
                "FROM `Student` s\n" +
                "JOIN `Major` m ON s.major_id = m.major_id\n" +
                "WHERE m.major_name LIKE ?";
        try {
            conn = JDBCUtils.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, majorName);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("student_id");
                String fullName = rs.getString("full_name");
                String email = rs.getString("email");
                LocalDate dob = rs.getDate("date_of_birth") != null ? rs.getDate("date_of_birth").toLocalDate() : null;
                Major major = new Major(rs.getInt("major_id"), rs.getString("major_name"));
                students.add(new Student(id, fullName, email, dob, major));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(conn);
        }
        return students;
    }

    @Override
    public Student findById(int studentId) {
        Connection conn = null;
        String sql = "SELECT s.student_id, s.full_name, s.email, s.date_of_birth, m.major_id, m.major_name\n" +
                "FROM `Student` s\n" +
                "LEFT JOIN `Major` m ON s.major_id = m.major_id\n" +
                "WHERE s.student_id = ?";
        try {
            conn = JDBCUtils.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("student_id");
                String fullName = rs.getString("full_name");
                String email = rs.getString("email");
                LocalDate dob = rs.getDate("date_of_birth") != null ? rs.getDate("date_of_birth").toLocalDate() : null;
                Major major = new Major(rs.getInt("major_id"), rs.getString("major_name"));
                return new Student(id, fullName, email, dob, major);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(conn);
        }
        return null;
    }
}
