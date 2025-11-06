package com.college.service;

import com.college.dao.FacultyDAO;
import com.college.dao.ClassroomDAO;
import com.college.dao.StudentDAO;
import com.college.model.Faculty;
import com.college.model.Classroom;
import com.college.model.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

public class FacultyService {
    private FacultyDAO facultyDAO;
    private ClassroomDAO classroomDAO;
    private StudentDAO studentDAO;

    public FacultyService() {
        this.facultyDAO = new FacultyDAO();
        this.classroomDAO = new ClassroomDAO();
        this.studentDAO = new StudentDAO();
    }

    public Faculty getFacultyById(UUID id) throws SQLException {
        return facultyDAO.findById(id);
    }

    public Faculty getFacultyByUserId(UUID userId) throws SQLException {
        return facultyDAO.findByUserId(userId);
    }

    public List<Faculty> getAllFaculties() throws SQLException {
        return facultyDAO.findAll();
    }

    public Faculty createFaculty(Faculty faculty) throws SQLException {
        return facultyDAO.create(faculty);
    }

    public Faculty updateFaculty(Faculty faculty) throws SQLException {
        return facultyDAO.update(faculty);
    }

    public void deleteFaculty(UUID id) throws SQLException {
        facultyDAO.delete(id);
    }

    public List<Classroom> getClassroomsByFaculty(UUID facultyId) throws SQLException {
        return classroomDAO.findByFacultyId(facultyId);
    }

    public List<Student> getAssignedStudents(UUID facultyId) throws SQLException {
        List<Classroom> classrooms = classroomDAO.findByFacultyId(facultyId);
        List<Student> allStudents = new java.util.ArrayList<>();
        for (Classroom classroom : classrooms) {
            allStudents.addAll(studentDAO.findByClassroomId(classroom.getId()));
        }
        return allStudents;
    }
}

