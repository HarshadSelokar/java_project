package com.college.filter;

import com.college.model.User;
import com.college.service.AuthService;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

import java.io.IOException;
import java.util.UUID;

@Provider
public class AuthFilter implements ContainerRequestFilter {
    private AuthService authService = new AuthService();

    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        String path = requestContext.getUriInfo().getPath();
        
        // Allow public endpoints
        if (path.startsWith("auth/login") || path.startsWith("auth/register")) {
            return;
        }

        String userId = requestContext.getHeaderString("X-User-Id");
        String userRole = requestContext.getHeaderString("X-User-Role");

        if (userId == null || userRole == null) {
            requestContext.abortWith(
                Response.status(Response.Status.UNAUTHORIZED)
                    .entity("{\"error\": \"Unauthorized: Missing authentication headers\"}")
                    .build()
            );
            return;
        }

        // Store user info in request context for use in controllers
        requestContext.setProperty("userId", UUID.fromString(userId));
        requestContext.setProperty("userRole", userRole);
    }
}

