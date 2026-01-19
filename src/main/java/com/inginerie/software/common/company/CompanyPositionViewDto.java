package com.inginerie.software.common.company;

public class CompanyPositionViewDto {
    private final Long representativeId;
    private final String companyName;
    private final String representativeFirstName;
    private final String representativeLastName;
    private final String representativeEmail;

    public CompanyPositionViewDto(Long representativeId, String companyName, String representativeFirstName, String representativeLastName, String representativeEmail) {
        this.representativeId = representativeId;
        this.companyName = companyName;
        this.representativeFirstName = representativeFirstName;
        this.representativeLastName = representativeLastName;
        this.representativeEmail = representativeEmail;
    }

    public Long getRepresentativeId() {
        return representativeId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getRepresentativeFirstName() {
        return representativeFirstName;
    }

    public String getRepresentativeLastName() {
        return representativeLastName;
    }

    public String getRepresentativeEmail() {
        return representativeEmail;
    }
}
