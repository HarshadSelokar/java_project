package com.college.service;

import com.college.dao.PlacementDAO;
import com.college.dao.StudentDAO;
import com.college.model.Placement;
import com.college.model.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

public class PlacementService {
    private PlacementDAO placementDAO;
    private StudentDAO studentDAO;

    public PlacementService() {
        this.placementDAO = new PlacementDAO();
        this.studentDAO = new StudentDAO();
    }

    public Placement getPlacementById(UUID id) throws SQLException {
        return placementDAO.findById(id);
    }

    public List<Placement> getPlacementsByStudent(UUID studentId) throws SQLException {
        return placementDAO.findByStudentId(studentId);
    }

    public List<Placement> getAllPlacements() throws SQLException {
        return placementDAO.findAll();
    }

    public Placement createPlacement(Placement placement) throws SQLException {
        Placement created = placementDAO.create(placement);
        updateStudentPlacementStatus(placement.getStudentId());
        return created;
    }

    public Placement updatePlacement(Placement placement) throws SQLException {
        Placement updated = placementDAO.update(placement);
        updateStudentPlacementStatus(placement.getStudentId());
        return updated;
    }

    public void deletePlacement(UUID id) throws SQLException {
        Placement placement = placementDAO.findById(id);
        if (placement != null) {
            UUID studentId = placement.getStudentId();
            placementDAO.delete(id);
            updateStudentPlacementStatus(studentId);
        }
    }

    private void updateStudentPlacementStatus(UUID studentId) throws SQLException {
        Student student = studentDAO.findById(studentId);
        if (student != null) {
            List<Placement> placements = placementDAO.findByStudentId(studentId);
            boolean hasSelected = placements.stream()
                .anyMatch(p -> p.getResult() == Placement.Result.SELECTED);
            
            if (hasSelected) {
                student.setPlacementStatus(Student.PlacementStatus.PLACED);
            } else {
                boolean hasPending = placements.stream()
                    .anyMatch(p -> p.getResult() == Placement.Result.PENDING);
                if (hasPending) {
                    student.setPlacementStatus(Student.PlacementStatus.IN_PROCESS);
                } else {
                    student.setPlacementStatus(Student.PlacementStatus.NOT_PLACED);
                }
            }
            studentDAO.update(student);
        }
    }
}

