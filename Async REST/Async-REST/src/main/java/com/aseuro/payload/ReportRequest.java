package com.aseuro.payload;

import java.time.LocalDate;

public class ReportRequest {
    private LocalDate startDate;
    private LocalDate endDate;
    private String reportType;

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }
}
