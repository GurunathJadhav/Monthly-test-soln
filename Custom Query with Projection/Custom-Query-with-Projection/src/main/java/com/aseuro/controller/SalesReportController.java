package com.aseuro.controller;

import com.aseuro.payload.ProductSalesDTO;
import com.aseuro.payload.ProductSalesView;
import com.aseuro.service.SalesReportService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SalesReportController {

    private final SalesReportService service;

    public SalesReportController(SalesReportService service) {
        this.service = service;
    }

    // Initialize test data
    @PostMapping("/init")
    public String initData() {
        service.initSampleData();
        return "Sample sales data initialized successfully!";
    }

    @GetMapping("/dto")
    public List<ProductSalesDTO> getSalesDTO() {
        return service.getSalesDTO();
    }

    @GetMapping("/projection")
    public List<ProductSalesView> getSalesProjection() {
        return service.getSalesProjection();
    }
}
