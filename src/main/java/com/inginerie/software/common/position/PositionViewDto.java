package com.inginerie.software.common.position;

import com.inginerie.software.common.Status;
import com.inginerie.software.common.application.ApplicationProfileDto;

import java.util.Date;
import java.util.List;

public class PositionViewDto {
    private final Long positionId;
    private final String positionTitle;
    private final String positionDescription;
    private final String positionRequirements;
    private final Date positionApplicationDeadline;
    private final Integer positionNumberOfSlots;
    private final Status positionStatus;
    private final List<ApplicationProfileDto> positionApplications;

    //    company details
    private final Long representativeId;
    private final String companyName;
    private final String representativeFirstName;
    private final String getRepresentativeLastName;
    private final String representativeEmail;

    public PositionViewDto(Long positionId, String positionTitle, String positionDescription, String positionRequirements, Date positionApplicationDeadline, Integer positionNumberOfSlots, Status positionStatus, List<ApplicationProfileDto> positionApplications, Long representativeId, String companyName, String representativeFirstName, String getRepresentativeLastName, String representativeEmail) {
        this.positionId = positionId;
        this.positionTitle = positionTitle;
        this.positionDescription = positionDescription;
        this.positionRequirements = positionRequirements;
        this.positionApplicationDeadline = positionApplicationDeadline;
        this.positionNumberOfSlots = positionNumberOfSlots;
        this.positionStatus = positionStatus;
        this.positionApplications = positionApplications;
        this.representativeId = representativeId;
        this.companyName = companyName;
        this.representativeFirstName = representativeFirstName;
        this.getRepresentativeLastName = getRepresentativeLastName;
        this.representativeEmail = representativeEmail;
    }

    public Long getPositionId() {
        return positionId;
    }

    public String getPositionTitle() {
        return positionTitle;
    }

    public String getPositionDescription() {
        return positionDescription;
    }

    public String getPositionRequirements() {
        return positionRequirements;
    }

    public Date getPositionApplicationDeadline() {
        return positionApplicationDeadline;
    }

    public Integer getPositionNumberOfSlots() {
        return positionNumberOfSlots;
    }

    public Status getPositionStatus() {
        return positionStatus;
    }

    public List<ApplicationProfileDto> getPositionApplications() {
        return positionApplications;
    }

    public Long getRepresentativeId() {
        return representativeId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getRepresentativeFirstName() {
        return representativeFirstName;
    }

    public String getGetRepresentativeLastName() {
        return getRepresentativeLastName;
    }

    public String getRepresentativeEmail() {
        return representativeEmail;
    }
}
