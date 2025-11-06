package com.college.model;

import java.util.UUID;

public class Student {
    private UUID id;
    private UUID userId;
    private String name;
    private String rollNo;
    private String department;
    private UUID classroomId;
    private PlacementStatus placementStatus;

    public enum PlacementStatus {
        NOT_PLACED, PLACED, IN_PROCESS, REJECTED
    }

    public Student() {
    }

    public Student(UUID id, UUID userId, String name, String rollNo, String department, UUID classroomId, PlacementStatus placementStatus) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.rollNo = rollNo;
        this.department = department;
        this.classroomId = classroomId;
        this.placementStatus = placementStatus;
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

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public UUID getClassroomId() {
        return classroomId;
    }

    public void setClassroomId(UUID classroomId) {
        this.classroomId = classroomId;
    }

    public PlacementStatus getPlacementStatus() {
        return placementStatus;
    }

    public void setPlacementStatus(PlacementStatus placementStatus) {
        this.placementStatus = placementStatus;
    }
}

