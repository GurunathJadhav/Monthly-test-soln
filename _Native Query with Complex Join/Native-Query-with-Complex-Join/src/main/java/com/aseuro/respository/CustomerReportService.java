package com.aseuro.respository;

import com.aseuro.payload.CustomerPurchaseSummary;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerReportService {

    private final CustomerOrderRepository repository;

    public CustomerReportService(CustomerOrderRepository repository) {
        this.repository = repository;
    }

    public List<CustomerPurchaseSummary> getHighValueCustomers() {
        LocalDateTime sixMonthsAgo = LocalDateTime.now().minusMonths(6);
        return repository.findHighValueMultiCategoryCustomers(sixMonthsAgo);
    }
}
