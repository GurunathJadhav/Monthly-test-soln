package com.aseuro.service;

import com.aseuro.payload.ReportRequest;
import com.aseuro.payload.ReportStatus;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.*;

@Service
public class ReportService {

    private final Map<String, CompletableFuture<ReportStatus>> jobStore = new ConcurrentHashMap<>();

    // ExecutorService for timeout handling
    private final ExecutorService executor = Executors.newCachedThreadPool();

    @Async
    public CompletableFuture<String> generateReportAsync(ReportRequest request) {
        String jobId = UUID.randomUUID().toString();

        CompletableFuture<ReportStatus> future = CompletableFuture
                .supplyAsync(() -> {
                    try {
                        // Simulate report processing
                        Thread.sleep(5000);
                        return new ReportStatus(jobId, "COMPLETED", "Report generated successfully!",
                                Map.of("reportType", request.getReportType(),
                                       "from", request.getStartDate(),
                                       "to", request.getEndDate()));
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return new ReportStatus(jobId, "FAILED", "Report generation interrupted.");
                    }
                }, executor)
                .completeOnTimeout(
                        new ReportStatus(jobId, "TIMEOUT", "Report generation timed out after 30 seconds."),
                        30, TimeUnit.SECONDS
                );

        jobStore.put(jobId, future);
        return CompletableFuture.completedFuture(jobId);
    }

    public ReportStatus getReportStatus(String jobId) {
        CompletableFuture<ReportStatus> future = jobStore.get(jobId);
        if (future == null)
            return new ReportStatus(jobId, "NOT_FOUND", "No job found for this ID.");

        if (!future.isDone())
            return new ReportStatus(jobId, "IN_PROGRESS", "Report generation is still in progress.");

        try {
            return future.get();
        } catch (Exception e) {
            return new ReportStatus(jobId, "FAILED", "Error while generating report: " + e.getMessage());
        }
    }
}
