package com.inginerie.software.common.user;

import com.inginerie.software.common.Status;
import com.inginerie.software.common.company.CompanyProfileDto;
import com.inginerie.software.common.position.PositionProfileDto;

import java.util.List;

public class UserProfileDto {
    private final Long id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final Status status;
    private final CompanyProfileDto companyProfile;
    private final List<PositionProfileDto> positions;
    private final List<PositionProfileDto> acceptedPositions;

    public UserProfileDto(Long id, String firstName, String lastName, String email, Status status, CompanyProfileDto companyProfile, List<PositionProfileDto> positions, List<PositionProfileDto> acceptedPositions) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.status = status;
        this.companyProfile = companyProfile;
        this.positions = positions;
        this.acceptedPositions = acceptedPositions;
    }

    public Long getId() {
        return id;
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

    public Status getStatus() {
        return status;
    }

    public CompanyProfileDto getCompanyProfile() {
        return companyProfile;
    }

    public List<PositionProfileDto> getPositions() {
        return positions;
    }

    public List<PositionProfileDto> getAcceptedPositions() {
        return acceptedPositions;
    }
}