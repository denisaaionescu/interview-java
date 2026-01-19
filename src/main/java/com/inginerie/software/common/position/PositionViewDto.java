package com.inginerie.software.common.position;

import com.inginerie.software.common.Status;
import com.inginerie.software.common.application.ApplicationPositionViewDto;
import com.inginerie.software.common.application.ApplicationProfileDto;
import com.inginerie.software.common.company.CompanyPositionViewDto;

import java.util.Date;
import java.util.List;

public class PositionViewDto {
    private final Long id;
    private final String title;
    private final String description;
    private final String requirements;
    private final Date applicationDeadline;
    private final Integer numberOfSlots;
    private final Status status;
    private final List<ApplicationPositionViewDto> applications;
    private final CompanyPositionViewDto company;

    public PositionViewDto(Long id, String title, String description, String requirements, Date applicationDeadline, Integer numberOfSlots, Status status, List<ApplicationPositionViewDto> applications, CompanyPositionViewDto company) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.requirements = requirements;
        this.applicationDeadline = applicationDeadline;
        this.numberOfSlots = numberOfSlots;
        this.status = status;
        this.applications = applications;
        this.company = company;
    }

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

    public List<ApplicationPositionViewDto> getApplications() {
        return applications;
    }

    public CompanyPositionViewDto getCompany() {
        return company;
    }
}
