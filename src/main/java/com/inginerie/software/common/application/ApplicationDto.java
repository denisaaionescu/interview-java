package com.inginerie.software.common.application;

import com.inginerie.software.common.MessageDto;
import com.inginerie.software.common.Status;
import com.inginerie.software.common.student.StudentDto;

import java.util.Date;
import java.util.List;

public class ApplicationDto {
    private Long id;
    private String positionTitle;
    private Status applicationStatus;
    private String interviewSummary;
    private Integer finalGrade;
    private Date applicationDate;
    private StudentDto student;
    private List<MessageDto> messages;

    public ApplicationDto(Long id, String positionTitle, Status applicationStatus, String interviewSummary, Integer finalGrade, Date applicationDate, StudentDto student, List<MessageDto> messages) {
        this.id = id;
        this.positionTitle = positionTitle;
        this.applicationStatus = applicationStatus;
        this.interviewSummary = interviewSummary;
        this.finalGrade = finalGrade;
        this.applicationDate = applicationDate;
        this.student = student;
        this.messages = messages;
    }

    public List<MessageDto> getMessages() {
        return messages;
    }

    public void setMessages(List<MessageDto> messages) {
        this.messages = messages;
    }

    public StudentDto getStudent() {
        return student;
    }

    public void setStudent(StudentDto student) {
        this.student = student;
    }

    public Date getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(Date applicationDate) {
        this.applicationDate = applicationDate;
    }

    public Integer getFinalGrade() {
        return finalGrade;
    }

    public void setFinalGrade(Integer finalGrade) {
        this.finalGrade = finalGrade;
    }

    public String getInterviewSummary() {
        return interviewSummary;
    }

    public void setInterviewSummary(String interviewSummary) {
        this.interviewSummary = interviewSummary;
    }

    public Status getApplicationStatus() {
        return applicationStatus;
    }

    public void setApplicationStatus(Status applicationStatus) {
        this.applicationStatus = applicationStatus;
    }

    public String getPositionTitle() {
        return positionTitle;
    }

    public void setPositionTitle(String positionTitle) {
        this.positionTitle = positionTitle;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
