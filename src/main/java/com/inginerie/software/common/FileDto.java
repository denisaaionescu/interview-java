package com.inginerie.software.common;

public class FileDto {
    private Long id;
    private String filename;
    private String fileType;
    private byte[] content;

    public FileDto(Long id, String filename, String fileType, byte[] content) {
        this.id = id;
        this.filename = filename;
        this.fileType = fileType;
        this.content = content;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public byte[] getContent() {
        return content;
    }

    public void setContent(byte[] content) {
        this.content = content;
    }
}
