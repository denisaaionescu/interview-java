package com.inginerie.software.common;

import java.util.Date;

public class PositionDto {
    public Long id;
    public String title;
    public String description;
    public String requirements;
    public Date applicationDeadline;
    public int availableSlots;
    public String status;

    public PositionDto(Long id, String title, String description, String requirements, Date applicationDeadline, int availableSlots, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.requirements = requirements;
        this.applicationDeadline = applicationDeadline;
        this.availableSlots = availableSlots;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRequirements() {
        return requirements;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }

    public Date getApplicationDeadline() {
        return applicationDeadline;
    }

    public void setApplicationDeadline(Date applicationDeadline) {
        this.applicationDeadline = applicationDeadline;
    }

    public int getAvailableSlots() {
        return availableSlots;
    }

    public void setAvailableSlots(int availableSlots) {
        this.availableSlots = availableSlots;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
