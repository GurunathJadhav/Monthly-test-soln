package com.aseuro.service;

import com.aseuro.entity.Product;
import com.aseuro.enums.Status;
import com.aseuro.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void initData() {
        productRepository.deleteAll();

        List<Product> products = List.of(
                new Product("iPhone 15", 80000.0, Status.ACTIVE),
                new Product("MacBook Pro", 180000.0, Status.ACTIVE),
                new Product("Dell XPS 15", 160000.0, Status.INACTIVE),
                new Product("AirPods", 20000.0, Status.ACTIVE)
        );

        productRepository.saveAll(products);
    }

    public int bulkUpdateStatus(List<Long> ids, Status newStatus) {
        return productRepository.bulkUpdateStatus(ids, newStatus);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}
