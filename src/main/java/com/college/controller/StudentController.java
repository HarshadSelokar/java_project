package com.college.controller;

import com.college.model.Classroom;
import com.college.model.Placement;
import com.college.model.Student;
import com.college.service.ClassroomService;
import com.college.service.PlacementService;
import com.college.service.StudentService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Path("/student")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class StudentController {
    private StudentService studentService = new StudentService();
    private PlacementService placementService = new PlacementService();
    private ClassroomService classroomService = new ClassroomService();

    private void checkStudentRole(@Context ContainerRequestContext requestContext) {
        String role = (String) requestContext.getProperty("userRole");
        if (!"STUDENT".equals(role)) {
            throw new WebApplicationException(
                Response.status(Response.Status.FORBIDDEN)
                    .entity("{\"error\": \"Student access required\"}")
                    .build()
            );
        }
    }

    private Student getCurrentStudent(@Context ContainerRequestContext requestContext) throws SQLException {
        UUID userId = (UUID) requestContext.getProperty("userId");
        return studentService.getStudentByUserId(userId);
    }

    @GET
    @Path("/profile")
    public Response getProfile(@Context ContainerRequestContext requestContext) {
        checkStudentRole(requestContext);
        try {
            Student student = getCurrentStudent(requestContext);
            if (student == null) {
                return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"Student profile not found\"}").build();
            }
            return Response.ok(student).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/classroom")
    public Response getClassroom(@Context ContainerRequestContext requestContext) {
        checkStudentRole(requestContext);
        try {
            Student student = getCurrentStudent(requestContext);
            if (student == null || student.getClassroomId() == null) {
                return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"Classroom not assigned\"}").build();
            }

            Classroom classroom = classroomService.getClassroomById(student.getClassroomId());
            if (classroom == null) {
                return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"Classroom not found\"}").build();
            }

            Map<String, Object> response = new HashMap<>();
            response.put("classroom", classroom);
            response.put("placementStatus", student.getPlacementStatus());

            return Response.ok(response).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/placements")
    public Response getPlacements(@Context ContainerRequestContext requestContext) {
        checkStudentRole(requestContext);
        try {
            Student student = getCurrentStudent(requestContext);
            if (student == null) {
                return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"Student profile not found\"}").build();
            }

            List<Placement> placements = placementService.getPlacementsByStudent(student.getId());
            Map<String, Object> response = new HashMap<>();
            response.put("placements", placements);
            response.put("placementStatus", student.getPlacementStatus());

            return Response.ok(response).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }
}

