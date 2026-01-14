package com.inginerie.software.common;

public class StudentDetailsDto {
    private Long userId;
    private String firstName;
    private String lastName;
    private String email;
    private String major;
    private boolean hasInternship;
    private String description;

    public StudentDetailsDto(Long userId, String firstName, String lastName, String email, String major, boolean hasInternship, String description) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.major = major;
        this.hasInternship = hasInternship;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public boolean isHasInternship() {
        return hasInternship;
    }

    public void setHasInternship(boolean hasInternship) {
        this.hasInternship = hasInternship;
    }
}
