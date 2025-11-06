package com.college.controller;

import com.college.model.User;
import com.college.service.AuthService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthController {
    private AuthService authService = new AuthService();

    @POST
    @Path("/login")
    public Response login(Map<String, String> credentials) {
        try {
            String email = credentials.get("email");
            String password = credentials.get("password");

            if (email == null || password == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"Email and password are required\"}")
                    .build();
            }

            User user = authService.login(email, password);
            if (user == null) {
                return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("{\"error\": \"Invalid credentials\"}")
                    .build();
            }

            Map<String, Object> response = new HashMap<>();
            response.put("userId", user.getId().toString());
            response.put("email", user.getEmail());
            response.put("role", user.getRole().name());
            response.put("message", "Login successful");

            return Response.ok(response).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"Database error: " + e.getMessage() + "\"}")
                .build();
        }
    }

    @POST
    @Path("/register")
    public Response register(Map<String, String> data) {
        try {
            String email = data.get("email");
            String password = data.get("password");
            String roleStr = data.get("role");

            if (email == null || password == null || roleStr == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"Email, password, and role are required\"}")
                    .build();
            }

            User.Role role;
            try {
                role = User.Role.valueOf(roleStr.toUpperCase());
            } catch (IllegalArgumentException e) {
                return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"Invalid role. Must be ADMIN, STUDENT, or FACULTY\"}")
                    .build();
            }

            User user = authService.register(email, password, role);
            Map<String, Object> response = new HashMap<>();
            response.put("userId", user.getId().toString());
            response.put("email", user.getEmail());
            response.put("role", user.getRole().name());
            response.put("message", "Registration successful");

            return Response.status(Response.Status.CREATED).entity(response).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                .entity("{\"error\": \"" + e.getMessage() + "\"}")
                .build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"Database error: " + e.getMessage() + "\"}")
                .build();
        }
    }
}

