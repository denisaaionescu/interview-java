package com.inginerie.software.common;

public class TableStudentDetails {
    private final Long userId;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String major;
    private final boolean hasInternship;

    public TableStudentDetails(Long userId, String firstName, String lastName, String email, String major, boolean hasInternship) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.major = major;
        this.hasInternship = hasInternship;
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

    public String getMajor() {
        return major;
    }

    public boolean isHasInternship() {
        return hasInternship;
    }
}
