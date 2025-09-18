package com.packages.demo.repository.jpa_repository;

import com.packages.demo.entity.TotpSecretKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TotpJpaRepository extends JpaRepository<TotpSecretKey,Long> {

    @Query(value = "SELECT t.id, t.value AS value, t.identity_id " +
                    "FROM totp_identity t " +
                    "INNER JOIN identities i ON t.identity_id = i.id " +
                    "WHERE i.login_id = :loginId AND i.is_deleted = FALSE", nativeQuery = true)
    Optional<TotpSecretKey> findSecretKeyByUsername(@Param("loginId") String username);
}
