package com.college.dao;

import com.college.config.DatabaseConfig;
import com.college.model.User;

import java.sql.*;
import java.util.UUID;

public class UserDAO {
    
    public User findByEmail(String email) throws SQLException {
        String sql = "SELECT id, email, password, role FROM users WHERE email = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new User(
                    UUID.fromString(rs.getString("id")),
                    rs.getString("email"),
                    rs.getString("password"),
                    User.Role.valueOf(rs.getString("role").toUpperCase())
                );
            }
        }
        return null;
    }

    public User findById(UUID id) throws SQLException {
        String sql = "SELECT id, email, password, role FROM users WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new User(
                    UUID.fromString(rs.getString("id")),
                    rs.getString("email"),
                    rs.getString("password"),
                    User.Role.valueOf(rs.getString("role").toUpperCase())
                );
            }
        }
        return null;
    }

    public User create(User user) throws SQLException {
        String sql = "INSERT INTO users (id, email, password, role) VALUES (?, ?, ?, ?)";
        UUID id = UUID.randomUUID();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getPassword());
            stmt.setString(4, user.getRole().name().toLowerCase());
            stmt.executeUpdate();
            user.setId(id);
            return user;
        }
    }
}

