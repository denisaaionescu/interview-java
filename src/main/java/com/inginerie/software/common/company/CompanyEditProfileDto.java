package com.inginerie.software.common.company;

public class CompanyEditProfileDto {
    private final Long representativeId;
    private final Long companyId;

    private final String companyName;
    private final String domain;
    private final String website;
    private final String description;

    private final String representativeFirstName;
    private final String representativeLastName;
    private final String representativeEmail;

    public CompanyEditProfileDto(Long representativeId, Long companyId, String companyName, String domain, String website, String description, String representativeFirstName, String representativeLastName, String representativeEmail) {
        this.representativeId = representativeId;
        this.companyId = companyId;
        this.companyName = companyName;
        this.domain = domain;
        this.website = website;
        this.description = description;
        this.representativeFirstName = representativeFirstName;
        this.representativeLastName = representativeLastName;
        this.representativeEmail = representativeEmail;
    }

    public Long getRepresentativeId() {
        return representativeId;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getDomain() {
        return domain;
    }

    public String getWebsite() {
        return website;
    }

    public String getDescription() {
        return description;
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
