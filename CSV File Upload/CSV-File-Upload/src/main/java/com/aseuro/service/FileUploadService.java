package com.aseuro.service;

import com.aseuro.entity.User;
import com.aseuro.payload.UploadResponse;
import com.aseuro.payload.ValidationError;
import com.aseuro.repository.UserRepository;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.*;

@Service
public class FileUploadService {

    private final UserRepository userRepository;
    private final Map<String, CompletableFuture<UploadResponse>> jobStore = new ConcurrentHashMap<>();

    public FileUploadService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Async
    public CompletableFuture<String> processFileAsync(MultipartFile file) {
        String jobId = UUID.randomUUID().toString();

        CompletableFuture<UploadResponse> future = CompletableFuture.supplyAsync(() -> {
            List<ValidationError> errors = new ArrayList<>();
            List<User> validUsers = new ArrayList<>();

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8));
                 CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader().withTrim())) {


                Set<String> headers = csvParser.getHeaderMap().keySet();
                List<String> requiredHeaders = List.of("id", "name", "email", "phone");
                if (!headers.containsAll(requiredHeaders)) {
                    return new UploadResponse(jobId, "FAILED", List.of(new ValidationError(0, "Invalid CSV headers. Must contain id, name, email, phone")));
                }

                int rowNum = 1;
                for (CSVRecord record : csvParser) {
                    String id = record.get("id");
                    String name = record.get("name");
                    String email = record.get("email");
                    String phone = record.get("phone");

                    // Basic validation
                    if (id.isEmpty() || name.isEmpty() || !email.contains("@") || phone.length() < 10) {
                        errors.add(new ValidationError(rowNum, "Invalid data in row: " + rowNum));
                    } else {
                        validUsers.add(new User(id, name, email, phone));
                    }
                    rowNum++;
                }

                // Save valid records
                if (!validUsers.isEmpty()) {
                    userRepository.saveAll(validUsers);
                }

                if (errors.isEmpty()) {
                    return new UploadResponse(jobId, "COMPLETED", List.of());
                } else {
                    return new UploadResponse(jobId, "COMPLETED_WITH_ERRORS", errors);
                }

            } catch (IOException e) {
                return new UploadResponse(jobId, "FAILED", List.of(new ValidationError(0, "File processing error: " + e.getMessage())));
            }
        });

        jobStore.put(jobId, future);
        return CompletableFuture.completedFuture(jobId);
    }

    public UploadResponse getUploadStatus(String jobId) {
        CompletableFuture<UploadResponse> future = jobStore.get(jobId);
        if (future == null)
            return new UploadResponse(jobId, "NOT_FOUND", List.of());

        if (!future.isDone())
            return new UploadResponse(jobId, "IN_PROGRESS", List.of());

        try {
            return future.get(30, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            return new UploadResponse(jobId, "TIMEOUT", List.of());
        } catch (Exception e) {
            return new UploadResponse(jobId, "FAILED", List.of(new ValidationError(0, e.getMessage())));
        }
    }
}
