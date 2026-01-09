package com.inginerie.software.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Student extends User {
    @Column(name = "major")
    private String major;

    @Column(name = "year", nullable = false)
    private int year;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "file_id", unique = true)
    private File cv;

    @OneToMany(mappedBy = "student", orphanRemoval = true)
    private List<Application> applications = new ArrayList<>();

    @Column(name = "description", length = 1000)
    private String description;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Application> getApplications() {
        return applications;
    }

    public void setApplications(List<Application> applications) {
        this.applications = applications;
    }

    public File getCv() {
        return cv;
    }

    public void setCv(File cv) {
        this.cv = cv;
    }

    public String getMajor() {return major;}

    public void setMajor(String major) {this.major = major;}

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
