package com.inginerie.software.common.student;

import com.inginerie.software.common.application.ApplicationDetailsDto;
import com.inginerie.software.common.FileDto;

import java.util.List;

public class StudentDto {
    private Long id;
    private int year;
    private String description;
    private String major;
    private FileDto profilePicture;
    private FileDto cv;
    private List<ApplicationDetailsDto> applications;

    public StudentDto(Long id, int year, String description, String major, FileDto profilePicture, FileDto cv, List<ApplicationDetailsDto> applications) {
        this.id = id;
        this.year = year;
        this.description = description;
        this.major = major;
        this.profilePicture = profilePicture;
        this.cv = cv;
        this.applications = applications;
    }

    public FileDto getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(FileDto profilePicture) {
        this.profilePicture = profilePicture;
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

