package com.college.model;

import java.util.UUID;

public class Faculty {
    private UUID id;
    private UUID userId;
    private String name;
    private String department;

    public Faculty() {
    }

    public Faculty(UUID id, UUID userId, String name, String department) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.department = department;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}

