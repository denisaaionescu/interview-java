package com.inginerie.software.common;

import java.util.Date;

public class ApplicationDto {
    private Long id;
//    private String studentName;
    private StudentDto student;
    private String positionTitle;
    private String status;
    private String interviewSummary;
    private String finalGrade;
    private Date applicationDate;

    public StudentDto getStudent() {
        return student;
    }

    public void setStudent(StudentDto student) {
        this.student = student;
    }

    public ApplicationDto(Long id, StudentDto student, String positionTitle, String status, String interviewSummary, String finalGrade, Date applicationDate) {
        this.id = id;
        this.student = student;
        this.positionTitle = positionTitle;
        this.status = status;
        this.interviewSummary = interviewSummary;
        this.finalGrade = finalGrade;
        this.applicationDate = applicationDate;
    }

    public Date getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(Date applicationDate) {
        this.applicationDate = applicationDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

//    public String getStudentName() {
//        return studentName;
//    }
//
//    public void setStudentName(String studentName) {
//        this.studentName = studentName;
//    }

    public String getPositionTitle() {
        return positionTitle;
    }

    public void setPositionTitle(String positionTitle) {
        this.positionTitle = positionTitle;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getInterviewSummary() {
        return interviewSummary;
    }

    public void setInterviewSummary(String interviewSummary) {
        this.interviewSummary = interviewSummary;
    }

    public String getFinalGrade() {
        return finalGrade;
    }

    public void setFinalGrade(String finalGrade) {
        this.finalGrade = finalGrade;
    }
}
