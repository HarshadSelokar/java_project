package com.college.service;

import com.college.dao.UserDAO;
import com.college.model.User;

import java.sql.SQLException;
import java.util.UUID;

public class AuthService {
    private UserDAO userDAO;

    public AuthService() {
        this.userDAO = new UserDAO();
    }

    public User login(String email, String password) throws SQLException {
        User user = userDAO.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public User register(String email, String password, User.Role role) throws SQLException {
        User existingUser = userDAO.findByEmail(email);
        if (existingUser != null) {
            throw new IllegalArgumentException("User with this email already exists");
        }
        User user = new User();
        user.setEmail(email);
        user.setPassword(password);
        user.setRole(role);
        return userDAO.create(user);
    }

    public User getUserById(UUID userId) throws SQLException {
        return userDAO.findById(userId);
    }
}

