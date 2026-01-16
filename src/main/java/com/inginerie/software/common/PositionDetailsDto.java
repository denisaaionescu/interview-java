package com.inginerie.software.common;

import java.util.Date;

public class PositionDetailsDto {
    private Long id;
    private String title;
    private String companyName;
    private Date applicationDeadline;
    private Status status;
    private Long userId;

    public PositionDetailsDto(Long id, String title, String companyName, Date applicationDeadline, Status status) {
        this.id = id;
        this.title = title;
        this.companyName = companyName;
        this.applicationDeadline = applicationDeadline;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public Date getApplicationDeadline() {
        return applicationDeadline;
    }

    public void setApplicationDeadline(Date applicationDeadline) {
        this.applicationDeadline = applicationDeadline;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
