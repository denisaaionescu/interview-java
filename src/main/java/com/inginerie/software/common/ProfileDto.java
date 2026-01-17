package com.inginerie.software.common;

import com.inginerie.software.common.application.ApplicationDetailsDto;
import com.inginerie.software.common.position.PositionTableDto;
import com.inginerie.software.common.student.StudentDto;

import java.util.List;

public class ProfileDto {
    private UserDto user;
    private List<PositionTableDto> positions;
    private StudentDto student;

    public ProfileDto(UserDto user, List<PositionTableDto> positions) {
        this.user = user;
        this.positions = positions;
    }

    public ProfileDto(UserDto user, StudentDto student, List<ApplicationDetailsDto> applications) {
        this.user = user;
        this.student = student;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }

    public StudentDto getStudent() {
        return student;
    }

    public void setStudent(StudentDto student) {
        this.student = student;
    }

    public List<PositionTableDto> getPositions() {
        return positions;
    }

    public void setPositions(List<PositionTableDto> positions) {
        this.positions = positions;
    }
}
