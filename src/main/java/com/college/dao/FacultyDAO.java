package com.college.dao;

import com.college.config.DatabaseConfig;
import com.college.model.Faculty;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FacultyDAO {
    
    public Faculty findById(UUID id) throws SQLException {
        String sql = "SELECT id, user_id, name, department FROM faculties WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToFaculty(rs);
            }
        }
        return null;
    }

    public Faculty findByUserId(UUID userId) throws SQLException {
        String sql = "SELECT id, user_id, name, department FROM faculties WHERE user_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, userId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToFaculty(rs);
            }
        }
        return null;
    }

    public List<Faculty> findAll() throws SQLException {
        String sql = "SELECT id, user_id, name, department FROM faculties";
        List<Faculty> faculties = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                faculties.add(mapResultSetToFaculty(rs));
            }
        }
        return faculties;
    }

    public Faculty create(Faculty faculty) throws SQLException {
        String sql = "INSERT INTO faculties (id, user_id, name, department) VALUES (?, ?, ?, ?)";
        UUID id = UUID.randomUUID();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            stmt.setObject(2, faculty.getUserId());
            stmt.setString(3, faculty.getName());
            stmt.setString(4, faculty.getDepartment());
            stmt.executeUpdate();
            faculty.setId(id);
            return faculty;
        }
    }

    public Faculty update(Faculty faculty) throws SQLException {
        String sql = "UPDATE faculties SET name = ?, department = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, faculty.getName());
            stmt.setString(2, faculty.getDepartment());
            stmt.setObject(3, faculty.getId());
            stmt.executeUpdate();
            return faculty;
        }
    }

    public void delete(UUID id) throws SQLException {
        String sql = "DELETE FROM faculties WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            stmt.executeUpdate();
        }
    }

    private Faculty mapResultSetToFaculty(ResultSet rs) throws SQLException {
        Faculty faculty = new Faculty();
        faculty.setId(UUID.fromString(rs.getString("id")));
        faculty.setUserId(UUID.fromString(rs.getString("user_id")));
        faculty.setName(rs.getString("name"));
        faculty.setDepartment(rs.getString("department"));
        return faculty;
    }
}

