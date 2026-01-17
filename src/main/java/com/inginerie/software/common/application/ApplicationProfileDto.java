package com.inginerie.software.common.application;

import java.util.Date;

public class ApplicationProfileDto {
    private final Long applicationId;
    private final String positionTitle;
    private final String companyName;
    private final Date applicationDate;
    private final String status;

    public ApplicationProfileDto(Long applicationId, String positionTitle, String companyName, Date applicationDate, String status) {
        this.applicationId = applicationId;
        this.positionTitle = positionTitle;
        this.companyName = companyName;
        this.applicationDate = applicationDate;
        this.status = status;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public String getPositionTitle() {
        return positionTitle;
    }

    public String getCompanyName() {
        return companyName;
    }

    public Date getApplicationDate() {
        return applicationDate;
    }

    public String getStatus() {
        return status;
    }
}

