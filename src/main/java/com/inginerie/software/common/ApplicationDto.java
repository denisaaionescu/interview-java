package com.inginerie.software.common;

public class ApplicationDto {
    public Long id;
    public String studentName;
    public String positionTitle;
    public String status;

    public ApplicationDto(Long id, String studentName, String positionTitle, String status) {
        this.id = id;
        this.studentName = studentName;
        this.positionTitle = positionTitle;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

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
}
