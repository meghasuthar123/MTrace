package com.mtrace.mtrace_backend.dto;

import java.time.LocalDateTime;

public class ApplicationResponse {

    private Long id;
    private String name;
    private String jarFileName;
    private String status;
    private LocalDateTime uploadedAt;

    public ApplicationResponse() {}

    public ApplicationResponse(
            Long id,
            String name,
            String jarFileName,
            String status,
            LocalDateTime uploadedAt) {

        this.id = id;
        this.name = name;
        this.jarFileName = jarFileName;
        this.status = status;
        this.uploadedAt = uploadedAt;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getJarFileName() {
        return jarFileName;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }
}