package com.college.dao;

import com.college.config.DatabaseConfig;
import com.college.model.Classroom;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ClassroomDAO {
    
    public Classroom findById(UUID id) throws SQLException {
        String sql = "SELECT id, name, department, year, faculty_id FROM classrooms WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToClassroom(rs);
            }
        }
        return null;
    }

    public List<Classroom> findAll() throws SQLException {
        String sql = "SELECT id, name, department, year, faculty_id FROM classrooms";
        List<Classroom> classrooms = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                classrooms.add(mapResultSetToClassroom(rs));
            }
        }
        return classrooms;
    }

    public List<Classroom> findByFacultyId(UUID facultyId) throws SQLException {
        String sql = "SELECT id, name, department, year, faculty_id FROM classrooms WHERE faculty_id = ?";
        List<Classroom> classrooms = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, facultyId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                classrooms.add(mapResultSetToClassroom(rs));
            }
        }
        return classrooms;
    }

    public Classroom create(Classroom classroom) throws SQLException {
        String sql = "INSERT INTO classrooms (id, name, department, year, faculty_id) VALUES (?, ?, ?, ?, ?)";
        UUID id = UUID.randomUUID();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            stmt.setString(2, classroom.getName());
            stmt.setString(3, classroom.getDepartment());
            stmt.setInt(4, classroom.getYear());
            stmt.setObject(5, classroom.getFacultyId());
            stmt.executeUpdate();
            classroom.setId(id);
            return classroom;
        }
    }

    public Classroom update(Classroom classroom) throws SQLException {
        String sql = "UPDATE classrooms SET name = ?, department = ?, year = ?, faculty_id = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, classroom.getName());
            stmt.setString(2, classroom.getDepartment());
            stmt.setInt(3, classroom.getYear());
            stmt.setObject(4, classroom.getFacultyId());
            stmt.setObject(5, classroom.getId());
            stmt.executeUpdate();
            return classroom;
        }
    }

    public void delete(UUID id) throws SQLException {
        String sql = "DELETE FROM classrooms WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            stmt.executeUpdate();
        }
    }

    private Classroom mapResultSetToClassroom(ResultSet rs) throws SQLException {
        Classroom classroom = new Classroom();
        classroom.setId(UUID.fromString(rs.getString("id")));
        classroom.setName(rs.getString("name"));
        classroom.setDepartment(rs.getString("department"));
        classroom.setYear(rs.getInt("year"));
        String facultyId = rs.getString("faculty_id");
        if (facultyId != null) {
            classroom.setFacultyId(UUID.fromString(facultyId));
        }
        return classroom;
    }
}

