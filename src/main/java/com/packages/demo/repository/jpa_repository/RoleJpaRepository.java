package com.packages.demo.repository.jpa_repository;

import com.packages.demo.annotation.JavaAnnotationInfo;
import com.packages.demo.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@JavaAnnotationInfo(
        name = "Jpa Repository",
        action = "JpaRepository<Role, Long> " +
                "nghĩa là repository này chuyên làm việc với entity Role (bảng roles1)."
)
@Repository
public interface RoleJpaRepository extends JpaRepository<Role, Long> {

    @Query(value = "SELECT r.name " +
                    "From roles1 r " +
                    "INNER JOIN role_identity ri ON r.id = ri.role_id " +
                    "INNER JOIN identities i ON i.id = ri.identity_id " +
                    "WHERE i.login_id = :loginId AND i.is_deleted = FALSE",
            nativeQuery = true)
    public List<String> findRoleByUsername(@Param("loginId") String username);
}
