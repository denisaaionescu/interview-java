package com.inginerie.software.common;

public class StudentDto {
    public Long id;
    public String name;
    public int year;
    public String specialization;
    public double gpa;

    public StudentDto(Long id, String name, int year, String specialization, double gpa) {
        this.id = id;
        this.name = name;
        this.year = year;
        this.specialization = specialization;
        this.gpa = gpa;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
}
