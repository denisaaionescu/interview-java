package com.inginerie.software.common;

public class CompanyProfileDto {
    public Long id;
    public String name;
    public String domain;
    public String website;
    public String description;

    public CompanyProfileDto(Long id, String name, String website, String domain, String description) {
        this.id = id;
        this.name = name;
        this.website = website;
        this.domain = domain;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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
}
