package com.aseuro.Batch.Insert.Optimization.controller;

import com.aseuro.Batch.Insert.Optimization.service.EmployeeBatchService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeBatchService service;

    public EmployeeController(EmployeeBatchService service) {
        this.service = service;
    }

    @PostMapping("/batch-insert")
    public String insertBatch() {
        service.insertEmployeesBatch();
        return "✅ Batch insert started. Check logs for progress.";
    }
}
