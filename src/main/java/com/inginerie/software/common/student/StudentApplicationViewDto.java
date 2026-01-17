package com.inginerie.software.common.student;

public class StudentApplicationViewDto {
    private final Long id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String major;
    private final String year;
    private final FileDto cv;

    public StudentApplicationViewDto(Long id, String firstName, String lastName, String email, String major, String year, FileDto cv) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.major = major;
        this.year = year;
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

    public String getMajor() {
        return major;
    }

    public String getYear() {
        return year;
    }

    public FileDto getCv() {
        return cv;
    }
}
