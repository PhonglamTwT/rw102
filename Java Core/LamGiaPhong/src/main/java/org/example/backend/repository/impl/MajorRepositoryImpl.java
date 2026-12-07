package org.example.backend.repository.impl;

import org.example.backend.repository.IMajorRepository;
import org.example.entity.Major;
import org.example.utils.JDBCUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MajorRepositoryImpl implements IMajorRepository {
    @Override
    public List<Major> findAll() {
        List<Major> majors = new ArrayList<>();
        Connection conn = null;
        String sql = "SELECT major_id, major_name \n" +
                "FROM `Major` \n" +
                "ORDER BY major_id ASC";
        try {
            conn = JDBCUtils.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next())
                majors.add(new Major(rs.getInt("major_id"), rs.getString("major_name")));
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(conn);
        }
        return majors;
    }

    @Override
    public Major findById(int majorId) {
        Connection conn = null;
        String sql = "SELECT major_id, major_name \n" +
                "FROM `Major` \n" +
                "WHERE major_id = ?";
        try {
            conn = JDBCUtils.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, majorId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Major(rs.getInt("major_id"), rs.getString("major_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(conn);
        }
        return null;
    }

    @Override
    public Major findByName(String majorNameInput) {
        Connection conn = null;
        String sql = "SELECT major_id, major_name FROM `Major` WHERE major_name LIKE ?";
        try {
            conn = JDBCUtils.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, majorNameInput.trim());
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Major(rs.getInt("major_id"), rs.getString("major_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(conn);
        }
        return null;
    }
}
