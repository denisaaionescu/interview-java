package com.inginerie.software.common;

public class CompanyDetailsDto {
    private Long representativeId;
    private String name;
    private String domain;
    private String website;
    private Status status;

    public CompanyDetailsDto(Long representativeId, String name, String domain, String website, Status status) {
        this.representativeId = representativeId;
        this.name = name;
        this.domain = domain;
        this.website = website;
        this.status = status;
    }

    public Long getRepresentativeId() {
        return representativeId;
    }

    public void setRepresentativeId(Long representativeId) {
        this.representativeId = representativeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
