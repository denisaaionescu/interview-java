package com.inginerie.software.common.student;

public class StudentTableDto {
    private final Long id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String major;
    private final boolean hasInternship;

    public StudentTableDto(Long id, String firstName, String lastName, String email, String major, boolean hasInternship) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.major = major;
        this.hasInternship = hasInternship;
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

    public boolean isHasInternship() {
        return hasInternship;
    }
}
