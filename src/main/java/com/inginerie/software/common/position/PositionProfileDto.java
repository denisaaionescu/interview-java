package com.inginerie.software.common.position;

import com.inginerie.software.common.Status;

import java.util.Date;

public class PositionProfileDto {
    private final Long id;
    private final String title;
    private final Date applicationDeadline;
    private final Status status;

    public PositionProfileDto(Long id, String title, Date applicationDeadline, Status status) {
        this.id = id;
        this.title = title;
        this.applicationDeadline = applicationDeadline;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Date getApplicationDeadline() {
        return applicationDeadline;
    }

    public Status getStatus() {
        return status;
    }
}
