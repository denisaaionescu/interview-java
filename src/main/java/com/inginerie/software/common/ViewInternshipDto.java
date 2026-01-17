package com.inginerie.software.common;

public class ViewInternshipDto {
    private PositionDto internshipDetails;
    private TableCompanyDetails companyRepresentative;

    public ViewInternshipDto(PositionDto internshipDetails, TableCompanyDetails companyRepresentative) {
        this.internshipDetails = internshipDetails;
        this.companyRepresentative = companyRepresentative;
    }

    public PositionDto getInternshipDetails() {
        return internshipDetails;
    }

    public void setInternshipDetails(PositionDto internshipDetails) {
        this.internshipDetails = internshipDetails;
    }

    public TableCompanyDetails getCompanyRepresentative() {
        return companyRepresentative;
    }

    public void setCompanyRepresentative(TableCompanyDetails companyRepresentative) {
        this.companyRepresentative = companyRepresentative;
    }
}
