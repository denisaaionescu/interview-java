package com.inginerie.software.common.student;

public class FileDto {
    private Long id;
    private String fileName;
    private String fileType;
    private byte[] content;

    public FileDto(Long id, String filename, String fileType, byte[] content) {
        this.id = id;
        this.fileName = filename;
        this.fileType = fileType;
        this.content = content;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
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
