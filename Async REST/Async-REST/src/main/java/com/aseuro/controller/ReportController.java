package com.aseuro.controller;

import com.aseuro.payload.ReportRequest;
import com.aseuro.payload.ReportStatus;
import com.aseuro.service.ReportService;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;
    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    // POST /api/reports/generate
    @PostMapping("/generate")
    public CompletableFuture<String> generateReport(@RequestBody ReportRequest request) {
        return reportService.generateReportAsync(request);
    }

    // GET /api/reports/{jobId}/status
    @GetMapping("/{jobId}/status")
    public ReportStatus getReportStatus(@PathVariable String jobId) {
        return reportService.getReportStatus(jobId);
    }
}
