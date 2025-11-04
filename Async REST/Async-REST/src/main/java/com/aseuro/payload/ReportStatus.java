package com.aseuro.payload;

public class ReportStatus {
    private String jobId;
    private String status;
    private String message;
    private Object data; // optional (can store report result if completed)

    public ReportStatus(String jobId, String status, String message) {
        this.jobId = jobId;
        this.status = status;
        this.message = message;
    }

    public ReportStatus(String jobId, String status, String message, Object data) {
        this.jobId = jobId;
        this.status = status;
        this.message = message;
        this.data = data;
    }

    public String getJobId() { return jobId; }
    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public Object getData() { return data; }
}
