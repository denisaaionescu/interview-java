package com.inginerie.software.common.application;

import com.inginerie.software.common.Status;
import com.inginerie.software.common.company.CompanyApplicationViewDto;
import com.inginerie.software.common.student.FileDto;
import com.inginerie.software.common.student.StudentApplicationViewDto;

import java.util.Date;
import java.util.List;

public class ApplicationViewDto {
    private final Long id;
    private final Status status;
    private final Date applicationDate;
    private final String interviewSummary;
    private final Integer finalGrade;
    private final List<MessageDto> messages;
    private final String positionTitle;
    private final StudentApplicationViewDto student;
    private final CompanyApplicationViewDto company;
    private final FileDto cv;

    public ApplicationViewDto(Long id, Status status, Date applicationDate, String interviewSummary, Integer finalGrade, List<MessageDto> messages, String positionTitle, StudentApplicationViewDto student, CompanyApplicationViewDto company, FileDto cv) {
        this.id = id;
        this.status = status;
        this.applicationDate = applicationDate;
        this.interviewSummary = interviewSummary;
        this.finalGrade = finalGrade;
        this.messages = messages;
        this.positionTitle = positionTitle;
        this.student = student;
        this.company = company;
        this.cv = cv;
    }

    public Long getId() {
        return id;
    }

    public Status getStatus() {
        return status;
    }

    public Date getApplicationDate() {
        return applicationDate;
    }

    public String getInterviewSummary() {
        return interviewSummary;
    }

    public Integer getFinalGrade() {
        return finalGrade;
    }

    public List<MessageDto> getMessages() {
        return messages;
    }

    public String getPositionTitle() {
        return positionTitle;
    }

    public StudentApplicationViewDto getStudent() {
        return student;
    }

    public CompanyApplicationViewDto getCompany() {
        return company;
    }

    public FileDto getCv() {
        return cv;
    }
}
