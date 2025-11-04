package com.aseuro.controller;

import com.aseuro.payload.UploadResponse;
import com.aseuro.service.FileUploadService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/files")
public class FileUploadController {

    private final FileUploadService fileUploadService;
    public FileUploadController(FileUploadService fileUploadService) {
        this.fileUploadService = fileUploadService;
    }


    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public CompletableFuture<String> uploadFile(@RequestParam("file") MultipartFile file) throws Exception {

        // Validate MIME type and extension
        if (!file.getContentType().equals("text/csv") && !file.getOriginalFilename().endsWith(".csv")) {
            throw new IllegalArgumentException("Invalid file type. Only CSV files are allowed.");
        }

        // Validate file size (5MB max)
        if (file.getSize() > 5 * 1024 * 1024) {
            throw new IllegalArgumentException("File too large. Max allowed size is 5MB.");
        }

        return fileUploadService.processFileAsync(file);
    }


    @GetMapping("/{jobId}/status")
    public UploadResponse getStatus(@PathVariable String jobId) {
        return fileUploadService.getUploadStatus(jobId);
    }
}
