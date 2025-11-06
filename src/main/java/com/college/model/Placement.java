package com.college.model;

import java.time.LocalDate;
import java.util.UUID;

public class Placement {
    private UUID id;
    private UUID studentId;
    private String companyName;
    private LocalDate interviewDate;
    private Result result;

    public enum Result {
        PENDING, SELECTED, REJECTED
    }

    public Placement() {
    }

    public Placement(UUID id, UUID studentId, String companyName, LocalDate interviewDate, Result result) {
        this.id = id;
        this.studentId = studentId;
        this.companyName = companyName;
        this.interviewDate = interviewDate;
        this.result = result;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getStudentId() {
        return studentId;
    }

    public void setStudentId(UUID studentId) {
        this.studentId = studentId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public LocalDate getInterviewDate() {
        return interviewDate;
    }

    public void setInterviewDate(LocalDate interviewDate) {
        this.interviewDate = interviewDate;
    }

    public Result getResult() {
        return result;
    }

    public void setResult(Result result) {
        this.result = result;
    }
}

