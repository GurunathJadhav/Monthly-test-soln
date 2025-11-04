package com.aseuro.payload;

import java.util.List;

public class UploadResponse {
    private String jobId;
    private String status;
    private List<ValidationError> errors;

    public UploadResponse(String jobId, String status, List<ValidationError> errors) {
        this.jobId = jobId;
        this.status = status;
        this.errors = errors;
    }

    public String getJobId() { return jobId; }
    public String getStatus() { return status; }
    public List<ValidationError> getErrors() { return errors; }
}
