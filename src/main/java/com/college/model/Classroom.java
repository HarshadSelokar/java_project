package com.college.model;

import java.util.UUID;

public class Classroom {
    private UUID id;
    private String name;
    private String department;
    private Integer year;
    private UUID facultyId;

    public Classroom() {
    }

    public Classroom(UUID id, String name, String department, Integer year, UUID facultyId) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.year = year;
        this.facultyId = facultyId;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public UUID getFacultyId() {
        return facultyId;
    }

    public void setFacultyId(UUID facultyId) {
        this.facultyId = facultyId;
    }
}

