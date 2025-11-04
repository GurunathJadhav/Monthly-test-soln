package com.aseuro.service;

import com.aseuro.entity.Product;
import com.aseuro.repository.ProductRepository;
import com.aseuro.specification.ProductSpecifications;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> searchProducts(String name,
                                        String category,
                                        Double minPrice,
                                        Double maxPrice,
                                        Boolean inStock,
                                        List<String> sort) {

        Specification<Product> spec = Specification
                .where(ProductSpecifications.hasNameLike(name))
                .and(ProductSpecifications.hasCategory(category))
                .and(ProductSpecifications.hasMinPrice(minPrice))
                .and(ProductSpecifications.hasMaxPrice(maxPrice))
                .and(ProductSpecifications.isInStock(inStock));

        Sort sortOrder = buildSort(sort);

        return productRepository.findAll(spec, sortOrder);
    }

    private Sort buildSort(List<String> sortParams) {
        if (sortParams == null || sortParams.isEmpty()) {
            return Sort.by("id").ascending();
        }

        List<Sort.Order> orders = new ArrayList<>();

        for (String param : sortParams) {
            String[] parts = param.split(",");
            String field = parts[0];
            Sort.Direction direction = (parts.length > 1 && parts[1].equalsIgnoreCase("desc"))
                    ? Sort.Direction.DESC
                    : Sort.Direction.ASC;
            orders.add(new Sort.Order(direction, field));
        }
        return Sort.by(orders);
    }

    public void initData() {
        productRepository.deleteAll();

        List<Product> sample = List.of(
                new Product("iPhone 15", "Mobiles", 80000.0, true),
                new Product("Samsung Galaxy S24", "Mobiles", 75000.0, true),
                new Product("MacBook Pro", "Laptops", 180000.0, false),
                new Product("Dell XPS 15", "Laptops", 160000.0, true),
                new Product("Apple AirPods", "Accessories", 20000.0, true),
                new Product("HP Pavilion", "Laptops", 90000.0, true)
        );

        productRepository.saveAll(sample);
    }
}
