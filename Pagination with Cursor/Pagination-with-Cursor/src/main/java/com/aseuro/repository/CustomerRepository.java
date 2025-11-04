package com.aseuro.repository;

import com.aseuro.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Fetch first page (no cursor)
    @Query("SELECT c FROM Customer c ORDER BY c.id ASC")
    List<Customer> findFirstPage(org.springframework.data.domain.Pageable pageable);

    // Fetch next pages using cursor
    @Query("SELECT c FROM Customer c WHERE c.id > :cursor ORDER BY c.id ASC")
    List<Customer> findNextPage(Long cursor, org.springframework.data.domain.Pageable pageable);
}
