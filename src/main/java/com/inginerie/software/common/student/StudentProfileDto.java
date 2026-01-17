package com.inginerie.software.common.student;

import com.inginerie.software.common.application.ApplicationDetailsDto;

import java.util.List;

public class StudentProfileDto {
    private final Long id;
    private final int year;
    private final String description;
    private final String major;
    private final FileDto profilePicture;
    private final FileDto cv;
    private final List<ApplicationDetailsDto> applications;

    public StudentProfileDto(Long id, int year, String description, String major, FileDto profilePicture, FileDto cv, List<ApplicationDetailsDto> applications) {
        this.id = id;
        this.year = year;
        this.description = description;
        this.major = major;
        this.profilePicture = profilePicture;
        this.cv = cv;
        this.applications = applications;
    }

    public Long getId() {
        return id;
    }

    public int getYear() {
        return year;
    }

    public String getDescription() {
        return description;
    }

    public String getMajor() {
        return major;
    }

    public FileDto getProfilePicture() {
        return profilePicture;
    }

    public FileDto getCv() {
        return cv;
    }

    public List<ApplicationDetailsDto> getApplications() {
        return applications;
    }
}

