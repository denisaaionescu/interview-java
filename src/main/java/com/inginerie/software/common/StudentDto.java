package com.inginerie.software.common;

import java.util.List;

public class StudentDto {
    private Long id;
    private int year;
    private String description;
    private String major;
    private FileDto pfp;
    private FileDto cv;
    private List<ApplicationDetailsDto> applications;

    public StudentDto(Long id, int year, String description, String major, FileDto pfp, FileDto cv, List<ApplicationDetailsDto> applications) {
        this.id = id;
        this.year = year;
        this.description = description;
        this.major = major;
        this.pfp = pfp;
        this.cv = cv;
        this.applications = applications;
    }

    public FileDto getPfp() {
        return pfp;
    }

    public void setPfp(FileDto pfp) {
        this.pfp = pfp;
    }

    public FileDto getCv() {
        return cv;
    }

    public void setCv(FileDto cv) {
        this.cv = cv;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<ApplicationDetailsDto> getApplications() {
        return applications;
    }

    public void setApplications(List<ApplicationDetailsDto> applications) {
        this.applications = applications;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }
}

