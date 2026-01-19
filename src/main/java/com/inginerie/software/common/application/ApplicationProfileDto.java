package com.inginerie.software.common.application;

import java.util.Date;

public class ApplicationProfileDto {
    private final Long id;
    private final Date applicationDate;
    private final String status;
    private final String companyName;
    private final String positionTitle;

    public ApplicationProfileDto(Long id, Date applicationDate, String status, String companyName, String positionTitle) {
        this.id = id;
        this.applicationDate = applicationDate;
        this.status = status;
        this.companyName = companyName;
        this.positionTitle = positionTitle;
    }

    public Long getId() {
        return id;
    }

    public Date getApplicationDate() {
        return applicationDate;
    }

    public String getStatus() {
        return status;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getPositionTitle() {
        return positionTitle;
    }
}

