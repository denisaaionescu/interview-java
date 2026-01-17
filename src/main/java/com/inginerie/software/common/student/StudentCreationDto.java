package com.inginerie.software.common.student;

public class StudentCreationDto {
    private final Long userId;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String passwordHash;
    private final String major;
    private final int year;


    public StudentCreationDto(Long userId, String firstName, String lastName, String email, String passwordHash, String major, int year) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.passwordHash = passwordHash;
        this.major = major;
        this.year = year;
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

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getMajor() {
        return major;
    }

    public int getYear() {
        return year;
    }
}
