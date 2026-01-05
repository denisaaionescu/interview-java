package com.inginerie.software.common;

public class CompanyProfileDto {
    public Long id;
    public String name;
    public String domain;
    public String status;

    public CompanyProfileDto(Long id, String name, String domain, String status) {
        this.id = id;
        this.name = name;
        this.domain = domain;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
