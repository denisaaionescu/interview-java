package com.inginerie.software.common;

public class Student {
    public Integer id;
    public String firstname;
    public String lastname;
    public String email;
    public String major;
    public Boolean hasInternship;

    public Student(Integer id, String firstname, String lastname, String email, String major, Boolean hasInternship) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.major = major;
        this.hasInternship = hasInternship;
    }

    public Boolean getHasInternship() {
        return hasInternship;
    }

    public Integer getId() {
        return id;
    }

    public String getLastname() {
        return lastname;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getEmail() {
        return email;
    }

    public String getMajor() {
        return major;
    }
}