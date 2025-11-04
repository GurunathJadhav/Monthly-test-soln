package com.aseuro.payload;


public interface CustomerPurchaseSummary {
    String getCustomerName();
    Long getTotalOrders();
    Double getTotalAmount();
    Long getCategoriesCount();
}
