package com.packages.demo.repository.jpa_repository;

import com.packages.demo.annotation.JavaAnnotationInfo;
import com.packages.demo.entity.Identity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@JavaAnnotationInfo(
        name = "Jpa Repository",
        action = "JpaRepository<Identity, Long> " +
                "nghĩa là repository này chuyên làm việc với entity Identity (bảng identities)."
)
@Repository
public interface IdentityJpaRepository extends JpaRepository<Identity, Long> {
    @Query(value = "SELECT i.id, i.login_id, i.password " +
                    "FROM identities i " +
                    "WHERE i.login_id = :login_id " +
                    "AND i.is_deleted = FALSE",
            nativeQuery = true)
    Optional<Identity> findIdentityByUsername(@Param("login_id") String username);

    @Query(value = "SELECT i.id " +
            "FROM identities i " +
            "WHERE i.login_id = :login_id " +
            "AND i.is_deleted = FALSE",
            nativeQuery = true)
    Optional<Long> findIdentityIdByUsername(@Param("login_id") String username);



}
