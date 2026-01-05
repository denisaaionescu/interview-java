package com.inginerie.software.common;

public class PositionDto {
    public Long id;
    public String title;
    public int availableSlots;
    public String status;

    public PositionDto(Long id, String title, int availableSlots, String status) {
        this.id = id;
        this.title = title;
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
