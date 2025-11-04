package com.aseuro.repository;


import com.aseuro.enums.Status;

import java.util.List;

public interface ProductRepositoryCustom {
    int bulkUpdateStatus(List<Long> ids, Status newStatus);
}
