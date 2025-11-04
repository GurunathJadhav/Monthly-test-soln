package com.aseuro.service;

import com.aseuro.entity.*;
import com.aseuro.payload.ProductSalesDTO;
import com.aseuro.payload.ProductSalesView;
import com.aseuro.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SalesReportService {

    private final OrderItemRepository orderItemRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public SalesReportService(OrderItemRepository orderItemRepository,
                              CategoryRepository categoryRepository,
                              ProductRepository productRepository,
                              OrderRepository orderRepository) {
        this.orderItemRepository = orderItemRepository;
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public List<ProductSalesDTO> getSalesDTO() {
        LocalDateTime threeMonthsAgo = LocalDateTime.now().minusMonths(3);
        return orderItemRepository.findProductSalesDTO(threeMonthsAgo);
    }

    public List<ProductSalesView> getSalesProjection() {
        LocalDateTime threeMonthsAgo = LocalDateTime.now().minusMonths(3);
        return orderItemRepository.findProductSalesProjection(threeMonthsAgo);
    }

    /**
     * Initialize test data for demonstration
     */
    public void initSampleData() {
        // Clear existing data (optional)
        orderItemRepository.deleteAll();
        orderRepository.deleteAll();
        productRepository.deleteAll();
        categoryRepository.deleteAll();

        // Create categories
        Category mobiles = new Category("Mobiles");
        Category laptops = new Category("Laptops");
        Category accessories = new Category("Accessories");

        categoryRepository.saveAll(List.of(mobiles, laptops, accessories));

        // Create products
        Product p1 = new Product("iPhone 15", 80000.0, mobiles);
        Product p2 = new Product("Samsung Galaxy S24", 75000.0, mobiles);
        Product p3 = new Product("MacBook Pro", 180000.0, laptops);
        Product p4 = new Product("Dell XPS 15", 160000.0, laptops);
        Product p5 = new Product("Apple AirPods", 20000.0, accessories);

        productRepository.saveAll(List.of(p1, p2, p3, p4, p5));

        // Create orders
        Order o1 = new Order(LocalDateTime.now().minusDays(60));
        Order o2 = new Order(LocalDateTime.now().minusDays(30));
        Order o3 = new Order(LocalDateTime.now().minusDays(5));

        orderRepository.saveAll(List.of(o1, o2, o3));

        // Create order items
        OrderItem i1 = new OrderItem(2, p1, o1);
        OrderItem i2 = new OrderItem(1, p3, o1);
        OrderItem i3 = new OrderItem(3, p2, o2);
        OrderItem i4 = new OrderItem(1, p4, o2);
        OrderItem i5 = new OrderItem(4, p5, o3);
        OrderItem i6 = new OrderItem(1, p1, o3);

        orderItemRepository.saveAll(List.of(i1, i2, i3, i4, i5, i6));
    }
}
