package com.aseuro.repository;

import com.aseuro.entity.Account;
import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    default Account findAccountByIdOrThrow(Long id) throws DataAccessException {
        return findById(id)
                .orElseThrow(() -> new org.springframework.dao.DataRetrievalFailureException(
                        "Account not found with ID: " + id));
    }
}
