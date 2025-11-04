package com.aseuro.controller;

import com.aseuro.entity.Product;
import com.aseuro.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Initialize dummy data
    @PostMapping("/init")
    public String initData() {
        productService.initData();
        return "Sample product data initialized!";
    }

    // Dynamic search
    @GetMapping("/search")
    public List<Product> searchProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Boolean inStock,
            @RequestParam(required = false) List<String> sort
    ) {
        return productService.searchProducts(name, category, minPrice, maxPrice, inStock, sort);
    }
}
