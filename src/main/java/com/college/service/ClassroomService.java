package com.college.service;

import com.college.dao.ClassroomDAO;
import com.college.model.Classroom;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

public class ClassroomService {
    private ClassroomDAO classroomDAO;

    public ClassroomService() {
        this.classroomDAO = new ClassroomDAO();
    }

    public Classroom getClassroomById(UUID id) throws SQLException {
        return classroomDAO.findById(id);
    }

    public List<Classroom> getAllClassrooms() throws SQLException {
        return classroomDAO.findAll();
    }

    public List<Classroom> getClassroomsByFaculty(UUID facultyId) throws SQLException {
        return classroomDAO.findByFacultyId(facultyId);
    }

    public Classroom createClassroom(Classroom classroom) throws SQLException {
        return classroomDAO.create(classroom);
    }

    public Classroom updateClassroom(Classroom classroom) throws SQLException {
        return classroomDAO.update(classroom);
    }

    public void deleteClassroom(UUID id) throws SQLException {
        classroomDAO.delete(id);
    }
}

