package com.inginerie.software.common;

public class ViewInternshipDto {
    private PositionDto internshipDetails;
    private CompanyDetails companyRepresentative;

    public ViewInternshipDto(PositionDto internshipDetails, CompanyDetails companyRepresentative) {
        this.internshipDetails = internshipDetails;
        this.companyRepresentative = companyRepresentative;
    }

    public PositionDto getInternshipDetails() {
        return internshipDetails;
    }

    public void setInternshipDetails(PositionDto internshipDetails) {
        this.internshipDetails = internshipDetails;
    }

    public CompanyDetails getCompanyRepresentative() {
        return companyRepresentative;
    }

    public void setCompanyRepresentative(CompanyDetails companyRepresentative) {
        this.companyRepresentative = companyRepresentative;
    }
}
