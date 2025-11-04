package com.aseuro.Batch.Insert.Optimization.service;

import com.aseuro.Batch.Insert.Optimization.entity.Employee;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
public class EmployeeBatchService {

    private static final Logger log = LoggerFactory.getLogger(EmployeeBatchService.class);
    private static final int BATCH_SIZE = 50;

    private final JdbcTemplate jdbcTemplate;

    public EmployeeBatchService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public void insertEmployeesBatch() {
        long start = System.nanoTime();
        log.info("🔹 Starting batch insert of 10,000 employees...");

        jdbcTemplate.execute("SET SESSION query_cache_type = OFF");

        String sql = "INSERT INTO employees (name, department, salary) VALUES (?, ?, ?)";

        List<Employee> employees = generateDummyEmployees(10_000);

        int total = employees.size();
        int count = 0;
        List<Employee> batch = new ArrayList<>(BATCH_SIZE);

        for (Employee e : employees) {
            batch.add(e);
            if (batch.size() == BATCH_SIZE) {
                try {
                    batchInsert(sql, batch);
                } catch (Exception ex) {
                    log.error("Error inserting batch starting at record {}: {}", count, ex.getMessage());
                }
                count += batch.size();
                if (count % 1000 == 0) {
                    log.info("Inserted {} records so far...", count);
                }
                batch.clear();
            }
        }

        if (!batch.isEmpty()) {
            batchInsert(sql, batch);
            count += batch.size();
        }

        long end = System.nanoTime();
        long durationMs = TimeUnit.NANOSECONDS.toMillis(end - start);
        log.info("Batch insert completed. Total inserted: {} records in {} ms", count, durationMs);
    }

    private void batchInsert(String sql, List<Employee> batch) {
        jdbcTemplate.batchUpdate(sql, batch, BATCH_SIZE,
                (ps, e) -> {
                    ps.setString(1, e.getName());
                    ps.setString(2, e.getDepartment());
                    ps.setDouble(3, e.getSalary());
                });
    }

    private List<Employee> generateDummyEmployees(int n) {
        List<Employee> list = new ArrayList<>(n);
        Random random = new Random();
        for (int i = 1; i <= n; i++) {
            list.add(new Employee(
                    "Employee_" + i,
                    "Dept_" + (i % 10),
                    30_000 + random.nextDouble() * 20_000
            ));
        }
        return list;
    }
}
