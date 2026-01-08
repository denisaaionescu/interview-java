package com.inginerie.software.common;

import java.util.Date;
import java.util.List;

public class ViewInternshipDto {
    private PositionDto internshipDetails;
    private UserDto companyRepresentative;

    public ViewInternshipDto(PositionDto internshipDetails, UserDto companyRepresentative) {
        this.internshipDetails = internshipDetails;
        this.companyRepresentative = companyRepresentative;
    }

    public PositionDto getInternshipDetails() {
        return internshipDetails;
    }

    public void setInternshipDetails(PositionDto internshipDetails) {
        this.internshipDetails = internshipDetails;
    }

    public UserDto getCompanyRepresentative() {
        return companyRepresentative;
    }

    public void setCompanyRepresentative(UserDto companyRepresentative) {
        this.companyRepresentative = companyRepresentative;
    }
}
