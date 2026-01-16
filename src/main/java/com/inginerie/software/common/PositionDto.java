package com.inginerie.software.common;

import java.util.Date;
import java.util.List;

public class PositionDto {
    private Long id;
    private String title;
    private String description;
    private String requirements;
    private Date applicationDeadline;
    private Integer numberOfSlots;
    private List<ApplicationDetailsDto> applications;
    private Status status;
    private Long userId;

    public PositionDto(Long id, String title, String description, String requirements, Date applicationDeadline, Integer numberOfSlots, List<ApplicationDetailsDto> applications, Status status, Long userId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.requirements = requirements;
        this.applicationDeadline = applicationDeadline;
        this.numberOfSlots = numberOfSlots;
        this.applications = applications;
        this.status = status;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }


    public Long getUserId() {
        return userId;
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

    public Integer getNumberOfSlots() {
        return numberOfSlots;
    }

    public void setNumberOfSlots(Integer numberOfSlots) {
        this.numberOfSlots = numberOfSlots;
    }

    public List<ApplicationDetailsDto> getApplications() {
        return applications;
    }

    public void setApplications(List<ApplicationDetailsDto> applications) {
        this.applications = applications;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
