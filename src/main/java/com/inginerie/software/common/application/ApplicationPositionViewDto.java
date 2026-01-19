package com.inginerie.software.common.application;

import com.inginerie.software.common.Status;

import java.util.Date;

public class ApplicationPositionViewDto {
    private final Long id;
    private final String applicantName;
    private final Date applicationDate;
    private final Status status;

    public ApplicationPositionViewDto(Long id, String applicantName, Date applicationDate, Status status) {
        this.id = id;
        this.applicantName = applicantName;
        this.applicationDate = applicationDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public Date getApplicationDate() {
        return applicationDate;
    }

    public Status getStatus() {
        return status;
    }
}
