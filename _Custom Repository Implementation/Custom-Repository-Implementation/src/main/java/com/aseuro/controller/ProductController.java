package com.aseuro.controller;

import com.aseuro.entity.Product;
import com.aseuro.enums.Status;
import com.aseuro.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/init")
    public String initData() {
        productService.initData();
        return "Sample product data initialized!";
    }

    @GetMapping
    public List<Product> getAll() {
        return productService.getAllProducts();
    }

    @PutMapping("/bulk-status")
    public Map<String, Object> bulkUpdateStatus(@RequestBody Map<String, Object> request) {
        List<Integer> idsInt = (List<Integer>) request.get("ids");
        List<Long> ids = idsInt.stream().map(Integer::longValue).toList();

        Status newStatus = Status.valueOf(request.get("status").toString());

        int count = productService.bulkUpdateStatus(ids, newStatus);
        return Map.of("updatedCount", count, "newStatus", newStatus);
    }
}
