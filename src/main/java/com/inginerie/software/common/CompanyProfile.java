package com.inginerie.software.common;

public class CompanyProfile {
    private final String name;
    private final String domain;
    private final String website;
    private final String description;

    public CompanyProfile(String name, String domain, String website, String description) {
        this.name = name;
        this.domain = domain;
        this.website = website;
        this.description = description;
    }

    public String getName() {
        return name;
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
}