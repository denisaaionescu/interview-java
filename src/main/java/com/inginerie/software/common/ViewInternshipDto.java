package com.inginerie.software.common;

import java.util.Date;
import java.util.List;

public class ViewInternshipDto {
    private Long id;
    private String title;
    private String description;
    private String requirements;
    private Date applicationDeadline;
    private Integer numberOfSlots;
    private Status status;
    private List<ApplicationDto> applications;
    private UserDto companyRepresentative;

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getRequirements() {
        return requirements;
    }

    public Date getApplicationDeadline() {
        return applicationDeadline;
    }

    public Integer getNumberOfSlots() {
        return numberOfSlots;
    }

    public Status getStatus() {
        return status;
    }

    public List<ApplicationDto> getApplications() {
        return applications;
    }

    public UserDto getCompanyRepresentative() {
        return companyRepresentative;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }

    public void setApplicationDeadline(Date applicationDeadline) {
        this.applicationDeadline = applicationDeadline;
    }

    public void setNumberOfSlots(Integer numberOfSlots) {
        this.numberOfSlots = numberOfSlots;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setApplications(List<ApplicationDto> applications) {
        this.applications = applications;
    }

    public void setCompanyRepresentative(UserDto companyRepresentative) {
        this.companyRepresentative = companyRepresentative;
    }
}
