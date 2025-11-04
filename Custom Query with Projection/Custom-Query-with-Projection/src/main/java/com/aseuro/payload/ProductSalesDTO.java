package com.aseuro.payload;

public class ProductSalesDTO {

    private String productName;
    private String categoryName;
    private Long totalQuantity;
    private Double totalRevenue;

    public ProductSalesDTO(String productName, String categoryName, Long totalQuantity, Double totalRevenue) {
        this.productName = productName;
        this.categoryName = categoryName;
        this.totalQuantity = totalQuantity;
        this.totalRevenue = totalRevenue;
    }

    public String getProductName() { return productName; }
    public String getCategoryName() { return categoryName; }
    public Long getTotalQuantity() { return totalQuantity; }
    public Double getTotalRevenue() { return totalRevenue; }

    @Override
    public String toString() {
        return "ProductSalesDTO{" +
                "productName='" + productName + '\'' +
                ", categoryName='" + categoryName + '\'' +
                ", totalQuantity=" + totalQuantity +
                ", totalRevenue=" + totalRevenue +
                '}';
    }
}
