package com.inginerie.software.common.position;

import com.inginerie.software.common.Status;

import java.util.Date;

public class PositionTableDto {
    private final Long id;
    private final String title;
    private final String companyName;
    private final Date applicationDeadline;
    private final Status status;

    public PositionTableDto(Long id, String title, String companyName, Date applicationDeadline, Status status) {
        this.id = id;
        this.title = title;
        this.companyName = companyName;
        this.applicationDeadline = applicationDeadline;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCompanyName() {
        return companyName;
    }

    public Date getApplicationDeadline() {
        return applicationDeadline;
    }

    public Status getStatus() {
        return status;
    }
}
