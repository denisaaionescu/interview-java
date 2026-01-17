package com.inginerie.software.common.company;

import com.inginerie.software.common.Status;

public class CompanyTableDto {
    private final Long id;
    private final String representativeFirstName;
    private final String representativeLastName;
    private final String representativeEmail;
    private final Status companyStatus;
    private final String companyName;
    private final String companyDomain;

    public CompanyTableDto(Long id, String representativeFirstName, String representativeLastName, String representativeEmail, Status companyStatus, String companyName, String companyDomain) {
        this.id = id;
        this.representativeFirstName = representativeFirstName;
        this.representativeLastName = representativeLastName;
        this.representativeEmail = representativeEmail;
        this.companyStatus = companyStatus;
        this.companyName = companyName;
        this.companyDomain = companyDomain;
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

    public String getCompanyName() {
        return companyName;
    }

    public String getCompanyDomain() {
        return companyDomain;
    }
}
