package com.inginerie.software.common.position;

import com.inginerie.software.common.application.ApplicationDetailsDto;
import com.inginerie.software.common.Status;

import java.util.Date;
import java.util.List;

public class PositionDto {
    private final Long id;
    private final String title;
    private final String description;
    private final String requirements;
    private final Date applicationDeadline;
    private final Integer numberOfSlots;
    private final List<ApplicationDetailsDto> applications;
    private final Status status;
}
