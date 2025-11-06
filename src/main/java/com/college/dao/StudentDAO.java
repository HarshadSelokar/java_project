package com.college.dao;

import com.college.config.DatabaseConfig;
import com.college.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class StudentDAO {
    
    public Student findById(UUID id) throws SQLException {
        String sql = "SELECT id, user_id, name, roll_no, department, classroom_id, placement_status FROM students WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToStudent(rs);
            }
        }
        return null;
    }

    public Student findByUserId(UUID userId) throws SQLException {
        String sql = "SELECT id, user_id, name, roll_no, department, classroom_id, placement_status FROM students WHERE user_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, userId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToStudent(rs);
            }
        }
        return null;
    }

    public List<Student> findAll() throws SQLException {
        String sql = "SELECT id, user_id, name, roll_no, department, classroom_id, placement_status FROM students";
        List<Student> students = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                students.add(mapResultSetToStudent(rs));
            }
        }
        return students;
    }

    public List<Student> findByClassroomId(UUID classroomId) throws SQLException {
        String sql = "SELECT id, user_id, name, roll_no, department, classroom_id, placement_status FROM students WHERE classroom_id = ?";
        List<Student> students = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, classroomId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                students.add(mapResultSetToStudent(rs));
            }
        }
        return students;
    }

    public Student create(Student student) throws SQLException {
        String sql = "INSERT INTO students (id, user_id, name, roll_no, department, classroom_id, placement_status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        UUID id = UUID.randomUUID();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            stmt.setObject(2, student.getUserId());
            stmt.setString(3, student.getName());
            stmt.setString(4, student.getRollNo());
            stmt.setString(5, student.getDepartment());
            stmt.setObject(6, student.getClassroomId());
            stmt.setString(7, student.getPlacementStatus() != null ? student.getPlacementStatus().name().toLowerCase() : "not_placed");
            stmt.executeUpdate();
            student.setId(id);
            return student;
        }
    }

    public Student update(Student student) throws SQLException {
        String sql = "UPDATE students SET name = ?, roll_no = ?, department = ?, classroom_id = ?, placement_status = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, student.getName());
            stmt.setString(2, student.getRollNo());
            stmt.setString(3, student.getDepartment());
            stmt.setObject(4, student.getClassroomId());
            stmt.setString(5, student.getPlacementStatus() != null ? student.getPlacementStatus().name().toLowerCase() : "not_placed");
            stmt.setObject(6, student.getId());
            stmt.executeUpdate();
            return student;
        }
    }

    public void delete(UUID id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            stmt.executeUpdate();
        }
    }

    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        Student student = new Student();
        student.setId(UUID.fromString(rs.getString("id")));
        student.setUserId(UUID.fromString(rs.getString("user_id")));
        student.setName(rs.getString("name"));
        student.setRollNo(rs.getString("roll_no"));
        student.setDepartment(rs.getString("department"));
        String classroomId = rs.getString("classroom_id");
        if (classroomId != null) {
            student.setClassroomId(UUID.fromString(classroomId));
        }
        String placementStatus = rs.getString("placement_status");
        if (placementStatus != null) {
            student.setPlacementStatus(Student.PlacementStatus.valueOf(placementStatus.toUpperCase()));
        }
        return student;
    }
}

