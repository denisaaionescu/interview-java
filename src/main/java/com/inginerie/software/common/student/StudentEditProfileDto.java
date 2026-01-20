package com.inginerie.software.common.student;

public class StudentEditProfileDto {
    private final Long id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String password;
    private final String major;
    private final String description;
    private final int year;
    private final FileDto profilePicture;
    private final FileDto cv;

    public StudentEditProfileDto(Long id, String firstName, String lastName, String email, String password, String major, String description, int year, FileDto profilePicture, FileDto cv) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.major = major;
        this.description = description;
        this.year = year;
        this.profilePicture = profilePicture;
        this.cv = cv;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getMajor() {
        return major;
    }

    public String getDescription() {
        return description;
    }

    public int getYear() {
        return year;
    }

    public FileDto getProfilePicture() {
        return profilePicture;
    }

    public FileDto getCv() {
        return cv;
    }
}