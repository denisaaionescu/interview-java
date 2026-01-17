package com.inginerie.software.common;

public class TableCompanyDetails {
    private final Long id;
    private final String representativeFirstName;
    private final String representativeLastName;
    private final String representativeEmail;
    private final Status companyStatus;
    private final CompanyProfile companyProfile;

    public TableCompanyDetails(Long id, String representativeFirstName, String representativeLastName, String representativeEmail, Status companyStatus, CompanyProfile companyProfile) {
        this.id = id;
        this.representativeFirstName = representativeFirstName;
        this.representativeLastName = representativeLastName;
        this.representativeEmail = representativeEmail;
        this.companyStatus = companyStatus;
        this.companyProfile = companyProfile;
    }

    public Long getId() {
        return id;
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

    public Status getCompanyStatus() {
        return companyStatus;
    }

    public CompanyProfile getCompanyProfile() {
        return companyProfile;
    }
}