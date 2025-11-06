package com.college.controller;

import com.college.model.*;
import com.college.service.*;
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

@Path("/admin")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AdminController {
    private StudentService studentService = new StudentService();
    private FacultyService facultyService = new FacultyService();
    private ClassroomService classroomService = new ClassroomService();
    private PlacementService placementService = new PlacementService();
    private AuthService authService = new AuthService();

    private void checkAdminRole(@Context ContainerRequestContext requestContext) {
        String role = (String) requestContext.getProperty("userRole");
        if (!"ADMIN".equals(role)) {
            throw new WebApplicationException(
                Response.status(Response.Status.FORBIDDEN)
                    .entity("{\"error\": \"Admin access required\"}")
                    .build()
            );
        }
    }

    // Student Management
    @GET
    @Path("/students")
    public Response getAllStudents(@Context ContainerRequestContext requestContext) {
        checkAdminRole(requestContext);
        try {
            List<Student> students = studentService.getAllStudents();
            return Response.ok(students).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/students/{id}")
    public Response getStudent(@PathParam("id") String id, @Context ContainerRequestContext requestContext) {
        checkAdminRole(requestContext);
        try {
            Student student = studentService.getStudentById(UUID.fromString(id));
            if (student == null) {
                return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"Student not found\"}").build();
            }
            return Response.ok(student).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @POST
    @Path("/students")
    public Response createStudent(Student student, @Context ContainerRequestContext requestContext) {
        checkAdminRole(requestContext);
        try {
            Student created = studentService.createStudent(student);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/students/{id}")
    public Response updateStudent(@PathParam("id") String id, Student student, @Context ContainerRequestContext requestContext) {
        checkAdminRole(requestContext);
        try {
            student.setId(UUID.fromString(id));
            Student updated = studentService.updateStudent(student);
            return Response.ok(updated).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/students/{id}")
    public Response deleteStudent(@PathParam("id") String id, @Context ContainerRequestContext requestContext) {
        checkAdminRole(requestContext);
        try {
            studentService.deleteStudent(UUID.fromString(id));
            return Response.ok("{\"message\": \"Student deleted successfully\"}").build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    // Faculty Management
    @GET
    @Path("/faculties")
    public Response getAllFaculties(@Context ContainerRequestContext requestContext) {
        checkAdminRole(requestContext);
        try {
            List<Faculty> faculties = facultyService.getAllFaculties();
            return Response.ok(faculties).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @POST
    @Path("/faculties")
    public Response createFaculty(Faculty faculty, @Context ContainerRequestContext requestContext) {
        checkAdminRole(requestContext);
        try {
            Faculty created = facultyService.createFaculty(faculty);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/faculties/{id}")
    public Response updateFaculty(@PathParam("id") String id, Faculty faculty, @Context ContainerRequestContext requestContext) {
        checkAdminRole(requestContext);
        try {
            faculty.setId(UUID.fromString(id));
            Faculty updated = facultyService.updateFaculty(faculty);
            return Response.ok(updated).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/faculties/{id}")
    public Response deleteFaculty(@PathParam("id") String id, @Context ContainerRequestContext requestContext) {
        checkAdminRole(requestContext);
        try {
            facultyService.deleteFaculty(UUID.fromString(id));
            return Response.ok("{\"message\": \"Faculty deleted successfully\"}").build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    // Classroom Management
    @GET
    @Path("/classrooms")
    public Response getAllClassrooms(@Context ContainerRequestContext requestContext) {
        checkAdminRole(requestContext);
        try {
            List<Classroom> classrooms = classroomService.getAllClassrooms();
            return Response.ok(classrooms).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @POST
    @Path("/classrooms")
    public Response createClassroom(Classroom classroom, @Context ContainerRequestContext requestContext) {
        checkAdminRole(requestContext);
        try {
            Classroom created = classroomService.createClassroom(classroom);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/classrooms/{id}")
    public Response updateClassroom(@PathParam("id") String id, Classroom classroom, @Context ContainerRequestContext requestContext) {
        checkAdminRole(requestContext);
        try {
            classroom.setId(UUID.fromString(id));
            Classroom updated = classroomService.updateClassroom(classroom);
            return Response.ok(updated).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/classrooms/{id}")
    public Response deleteClassroom(@PathParam("id") String id, @Context ContainerRequestContext requestContext) {
        checkAdminRole(requestContext);
        try {
            classroomService.deleteClassroom(UUID.fromString(id));
            return Response.ok("{\"message\": \"Classroom deleted successfully\"}").build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    // Placement Management
    @GET
    @Path("/placements")
    public Response getAllPlacements(@Context ContainerRequestContext requestContext) {
        checkAdminRole(requestContext);
        try {
            List<Placement> placements = placementService.getAllPlacements();
            return Response.ok(placements).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }
}

