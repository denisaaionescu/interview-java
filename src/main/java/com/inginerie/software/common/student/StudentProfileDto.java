package com.inginerie.software.common.student;

import com.inginerie.software.common.application.ApplicationProfileDto;
import com.inginerie.software.common.position.PositionProfileDto;

import java.util.List;

public class StudentProfileDto {
    private final Long id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final int year;
    private final String description;
    private final String major;
    private final FileDto profilePicture;
    private final FileDto cv;
    private final List<ApplicationProfileDto> applications;
    private final List<PositionProfileDto> departmentPositions;
    private final boolean hasInternship;

    public StudentProfileDto(Long id, String firstName, String lastName, String email, int year, String description, String major, FileDto profilePicture, FileDto cv, List<ApplicationProfileDto> applications, List<PositionProfileDto> departmentPositions, boolean hasInternship) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.year = year;
        this.description = description;
        this.major = major;
        this.profilePicture = profilePicture;
        this.cv = cv;
        this.applications = applications;
        this.departmentPositions = departmentPositions;
        this.hasInternship = hasInternship;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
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

    public List<ApplicationProfileDto> getApplications() {
        return applications;
    }

    public List<PositionProfileDto> getDepartmentPositions() {
        return departmentPositions;
    }

    public boolean isHasInternship() {
        return hasInternship;
    }
}

