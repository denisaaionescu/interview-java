package com.inginerie.software.common;

public class CompanyDetails {
    private Long id;
    private String name;
    private String domain;
    private String website;
    private Status status;

    public CompanyDetails(Long id, String name, String domain, String website, Status status) {
        this.id = id;
        this.name = name;
        this.domain = domain;
        this.website = website;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
