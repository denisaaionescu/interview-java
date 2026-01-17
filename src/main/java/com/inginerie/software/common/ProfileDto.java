package com.inginerie.software.common;

import java.util.List;

public class ProfileDto {
    private TableCompanyDetails user;
    private List<PositionDetailsDto> positions;
    private StudentDto student;

    public ProfileDto(TableCompanyDetails user, List<PositionDetailsDto> positions) {
        this.user = user;
        this.positions = positions;
    }

    public ProfileDto(TableCompanyDetails user, StudentDto student, List<ApplicationDetailsDto> applications) {
        this.user = user;
        this.student = student;
    }

    public TableCompanyDetails getUser() {
        return user;
    }

    public void setUser(TableCompanyDetails user) {
        this.user = user;
    }

    public StudentDto getStudent() {
        return student;
    }

    public void setStudent(StudentDto student) {
        this.student = student;
    }

    public List<PositionDetailsDto> getPositions() {
        return positions;
    }

    public void setPositions(List<PositionDetailsDto> positions) {
        this.positions = positions;
    }
}
