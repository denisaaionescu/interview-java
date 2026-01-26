package com.inginerie.software.common.application;

import java.util.Date;

public class MessageDto {
    private Long id;
    private Long senderId;
    private String content;
    private Date sentDate;

    public MessageDto(Long id, Long senderId, String content, Date sentDate) {
        this.id = id;
        this.senderId = senderId;
        this.content = content;
        this.sentDate = sentDate;
    }

    public Long getId() {

        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSenderId() {
        return senderId;
    }

    public void setSenderId(Long senderId) {
        this.senderId = senderId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getSentDate() {
        return sentDate;
    }

    public void setSentDate(Date sentDate) {
        this.sentDate = sentDate;
    }
}
