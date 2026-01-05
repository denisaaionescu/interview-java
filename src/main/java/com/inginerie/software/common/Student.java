package com.inginerie.software.common;

public class Student {
    public Integer id;
    public String firstname;
    public String lastname;
    public String email;
    public String major;

    public Student(Integer id, String name, String lastName, String email, String major) {
        this.id = id;
        this.firstname = name;
        this.lastname = lastName;
        this.email = email;
        this.major = major;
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