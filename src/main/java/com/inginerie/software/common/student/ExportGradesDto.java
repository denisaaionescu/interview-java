package com.inginerie.software.common.student;

public class ExportGradesDto {
    private final String firstName;
    private final String lastName;
    private final Integer grade;

    public ExportGradesDto(String firstName, String lastName, Integer grade) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.grade = grade;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Integer getGrade() {
        return grade;
    }
}
