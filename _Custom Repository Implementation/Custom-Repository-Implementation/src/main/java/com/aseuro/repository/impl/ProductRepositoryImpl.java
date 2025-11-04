package com.aseuro.repository.impl;

import com.aseuro.enums.Status;
import com.aseuro.repository.ProductRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class ProductRepositoryImpl implements ProductRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public int bulkUpdateStatus(List<Long> ids, Status newStatus) {
        if (ids == null || ids.isEmpty()) {
            return 0;
        }

        String jpql = "UPDATE Product p SET p.status = :status WHERE p.id IN :ids";
        int updatedCount = entityManager.createQuery(jpql)
                .setParameter("status", newStatus)
                .setParameter("ids", ids)
                .executeUpdate();

        // Clear persistence context to avoid stale entities
        entityManager.clear();

        return updatedCount;
    }
}
