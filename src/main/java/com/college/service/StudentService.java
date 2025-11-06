package com.college.service;

import com.college.dao.StudentDAO;
import com.college.model.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

public class StudentService {
    private StudentDAO studentDAO;

    public StudentService() {
        this.studentDAO = new StudentDAO();
    }

    public Student getStudentById(UUID id) throws SQLException {
        return studentDAO.findById(id);
    }

    public Student getStudentByUserId(UUID userId) throws SQLException {
        return studentDAO.findByUserId(userId);
    }

    public List<Student> getAllStudents() throws SQLException {
        return studentDAO.findAll();
    }

    public List<Student> getStudentsByClassroom(UUID classroomId) throws SQLException {
        return studentDAO.findByClassroomId(classroomId);
    }

    public Student createStudent(Student student) throws SQLException {
        return studentDAO.create(student);
    }

    public Student updateStudent(Student student) throws SQLException {
        return studentDAO.update(student);
    }

    public void deleteStudent(UUID id) throws SQLException {
        studentDAO.delete(id);
    }
}

