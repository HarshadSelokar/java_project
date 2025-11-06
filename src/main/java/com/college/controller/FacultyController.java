package com.college.controller;

import com.college.model.Placement;
import com.college.model.Student;
import com.college.service.FacultyService;
import com.college.service.PlacementService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

@Path("/faculty")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FacultyController {
    private FacultyService facultyService = new FacultyService();
    private PlacementService placementService = new PlacementService();

    private void checkFacultyRole(@Context ContainerRequestContext requestContext) {
        String role = (String) requestContext.getProperty("userRole");
        if (!"FACULTY".equals(role)) {
            throw new WebApplicationException(
                Response.status(Response.Status.FORBIDDEN)
                    .entity("{\"error\": \"Faculty access required\"}")
                    .build()
            );
        }
    }

    private UUID getFacultyId(@Context ContainerRequestContext requestContext) throws SQLException {
        UUID userId = (UUID) requestContext.getProperty("userId");
        return facultyService.getFacultyByUserId(userId).getId();
    }

    @GET
    @Path("/students")
    public Response getAssignedStudents(@Context ContainerRequestContext requestContext) {
        checkFacultyRole(requestContext);
        try {
            UUID facultyId = getFacultyId(requestContext);
            List<Student> students = facultyService.getAssignedStudents(facultyId);
            return Response.ok(students).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/students/{studentId}/placements")
    public Response getStudentPlacements(@PathParam("studentId") String studentId, @Context ContainerRequestContext requestContext) {
        checkFacultyRole(requestContext);
        try {
            UUID facultyId = getFacultyId(requestContext);
            List<Student> assignedStudents = facultyService.getAssignedStudents(facultyId);
            UUID studentUuid = UUID.fromString(studentId);
            
            boolean hasAccess = assignedStudents.stream()
                .anyMatch(s -> s.getId().equals(studentUuid));
            
            if (!hasAccess) {
                return Response.status(Response.Status.FORBIDDEN)
                    .entity("{\"error\": \"Student not assigned to you\"}").build();
            }

            List<Placement> placements = placementService.getPlacementsByStudent(studentUuid);
            return Response.ok(placements).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @POST
    @Path("/students/{studentId}/placements")
    public Response createPlacement(@PathParam("studentId") String studentId, Placement placement, @Context ContainerRequestContext requestContext) {
        checkFacultyRole(requestContext);
        try {
            UUID facultyId = getFacultyId(requestContext);
            List<Student> assignedStudents = facultyService.getAssignedStudents(facultyId);
            UUID studentUuid = UUID.fromString(studentId);
            
            boolean hasAccess = assignedStudents.stream()
                .anyMatch(s -> s.getId().equals(studentUuid));
            
            if (!hasAccess) {
                return Response.status(Response.Status.FORBIDDEN)
                    .entity("{\"error\": \"Student not assigned to you\"}").build();
            }

            placement.setStudentId(studentUuid);
            Placement created = placementService.createPlacement(placement);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/placements/{id}")
    public Response updatePlacement(@PathParam("id") String id, Placement placement, @Context ContainerRequestContext requestContext) {
        checkFacultyRole(requestContext);
        try {
            UUID facultyId = getFacultyId(requestContext);
            Placement existingPlacement = placementService.getPlacementById(UUID.fromString(id));
            
            if (existingPlacement == null) {
                return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"Placement not found\"}").build();
            }

            List<Student> assignedStudents = facultyService.getAssignedStudents(facultyId);
            boolean hasAccess = assignedStudents.stream()
                .anyMatch(s -> s.getId().equals(existingPlacement.getStudentId()));
            
            if (!hasAccess) {
                return Response.status(Response.Status.FORBIDDEN)
                    .entity("{\"error\": \"Student not assigned to you\"}").build();
            }

            placement.setId(UUID.fromString(id));
            Placement updated = placementService.updatePlacement(placement);
            return Response.ok(updated).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }
}

