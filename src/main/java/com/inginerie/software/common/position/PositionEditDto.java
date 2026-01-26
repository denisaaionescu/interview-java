package com.inginerie.software.common.position;

import java.util.Date;

public class PositionEditDto {
    private final Long id;
    private final String title;
    private final String description;
    private final String requirements;
    private final Integer slots;
    private final Date applicationDeadline;

    public PositionEditDto(Long id, String title, String description, String requirements, Integer slots, Date applicationDeadline) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.requirements = requirements;
        this.slots = slots;
        this.applicationDeadline = applicationDeadline;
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

    public Integer getSlots() {
        return slots;
    }

    public Date getApplicationDeadline() {
        return applicationDeadline;
    }
}
