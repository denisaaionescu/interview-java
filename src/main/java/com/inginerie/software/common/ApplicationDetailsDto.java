package com.inginerie.software.common;

import java.util.Date;

public class ApplicationDetailsDto {
    private Long id;
    private String fullName;
    private Date applicationDate;
    private String status;

    public ApplicationDetailsDto(Long id, String fullName, Date applicationDate, String status) {
        this.id = id;
        this.fullName = fullName;
        this.applicationDate = applicationDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Date getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(Date applicationDate) {
        this.applicationDate = applicationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

