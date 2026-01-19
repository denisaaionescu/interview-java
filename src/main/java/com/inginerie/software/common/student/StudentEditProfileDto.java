package com.inginerie.software.common.student;

public class StudentEditProfileDto {
    private final Long userId;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String password;
    private final String major;
    private final int year;
    private final FileDto profilePicture;
    private final FileDto cv;

    public StudentEditProfileDto(Long userId, String firstName, String lastName, String email, String password, String major, int year, FileDto profilePicture, FileDto cv) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.major = major;
        this.year = year;
        this.profilePicture = profilePicture;
        this.cv = cv;
    }

    public Long getUserId() {
        return userId;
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
