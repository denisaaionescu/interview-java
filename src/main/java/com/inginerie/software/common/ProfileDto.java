package com.inginerie.software.common;

import java.util.List;

public class ProfileDto {
    private UserDto user;
    private StudentDto student;
    private List<ApplicationDetailsDto> applications;
    private CompanyProfileDto companyProfile;
    private List<PositionDetailsDto> positions;

    public ProfileDto(UserDto user, CompanyProfileDto companyProfile, List<PositionDetailsDto> positions) {
        this.user = user;
        this.companyProfile = companyProfile;
        this.positions = positions;
    }

    public ProfileDto(UserDto user, StudentDto student, List<ApplicationDetailsDto> applications) {
        this.user = user;
        this.student = student;
        this.applications = applications;
    }

    public List<ApplicationDetailsDto> getApplications() {
        return applications;
    }

    public void setApplications(List<ApplicationDetailsDto> applications) {
        this.applications = applications;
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

    public CompanyProfileDto getCompanyProfile() {
        return companyProfile;
    }

    public void setCompanyProfile(CompanyProfileDto companyProfile) {
        this.companyProfile = companyProfile;
    }

    public List<PositionDetailsDto> getPositions() {
        return positions;
    }

    public void setPositions(List<PositionDetailsDto> positions) {
        this.positions = positions;
    }
}
