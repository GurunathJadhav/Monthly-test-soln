package com.aseuro.repository;

import com.aseuro.entity.UserEntity;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    @Transactional
    @Modifying
    @Query("DELETE FROM UserEntity u WHERE u.verified = false AND u.registrationDate < :cutoffDate")
    int deleteUnverifiedOlderThan(LocalDateTime cutoffDate);
}
