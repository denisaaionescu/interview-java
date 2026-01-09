package com.inginerie.software.common;

public class StudentDto {
    private Long id;
    private String fullName;
    private int year;
    private String specialization;
    private String cvFileName;
    private String description;

    public StudentDto(Long id, String fullName, int year, String specialization, String cvFileName, String description) {
        this.id = id;
        this.fullName = fullName;
        this.year = year;
        this.specialization = specialization;
        this.cvFileName = cvFileName;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getCvFileName() {
        return cvFileName;
    }

    public void setCvFileName(String cvFileName) {
        this.cvFileName = cvFileName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
