package com.college.dao;

import com.college.config.DatabaseConfig;
import com.college.model.Placement;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PlacementDAO {
    
    public Placement findById(UUID id) throws SQLException {
        String sql = "SELECT id, student_id, company_name, interview_date, result FROM placements WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToPlacement(rs);
            }
        }
        return null;
    }

    public List<Placement> findByStudentId(UUID studentId) throws SQLException {
        String sql = "SELECT id, student_id, company_name, interview_date, result FROM placements WHERE student_id = ?";
        List<Placement> placements = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, studentId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                placements.add(mapResultSetToPlacement(rs));
            }
        }
        return placements;
    }

    public List<Placement> findAll() throws SQLException {
        String sql = "SELECT id, student_id, company_name, interview_date, result FROM placements";
        List<Placement> placements = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                placements.add(mapResultSetToPlacement(rs));
            }
        }
        return placements;
    }

    public Placement create(Placement placement) throws SQLException {
        String sql = "INSERT INTO placements (id, student_id, company_name, interview_date, result) VALUES (?, ?, ?, ?, ?)";
        UUID id = UUID.randomUUID();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            stmt.setObject(2, placement.getStudentId());
            stmt.setString(3, placement.getCompanyName());
            stmt.setDate(4, Date.valueOf(placement.getInterviewDate()));
            stmt.setString(5, placement.getResult() != null ? placement.getResult().name().toLowerCase() : "pending");
            stmt.executeUpdate();
            placement.setId(id);
            return placement;
        }
    }

    public Placement update(Placement placement) throws SQLException {
        String sql = "UPDATE placements SET student_id = ?, company_name = ?, interview_date = ?, result = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, placement.getStudentId());
            stmt.setString(2, placement.getCompanyName());
            stmt.setDate(3, Date.valueOf(placement.getInterviewDate()));
            stmt.setString(4, placement.getResult() != null ? placement.getResult().name().toLowerCase() : "pending");
            stmt.setObject(5, placement.getId());
            stmt.executeUpdate();
            return placement;
        }
    }

    public void delete(UUID id) throws SQLException {
        String sql = "DELETE FROM placements WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            stmt.executeUpdate();
        }
    }

    private Placement mapResultSetToPlacement(ResultSet rs) throws SQLException {
        Placement placement = new Placement();
        placement.setId(UUID.fromString(rs.getString("id")));
        placement.setStudentId(UUID.fromString(rs.getString("student_id")));
        placement.setCompanyName(rs.getString("company_name"));
        Date interviewDate = rs.getDate("interview_date");
        if (interviewDate != null) {
            placement.setInterviewDate(interviewDate.toLocalDate());
        }
        String result = rs.getString("result");
        if (result != null) {
            placement.setResult(Placement.Result.valueOf(result.toUpperCase()));
        }
        return placement;
    }
}

