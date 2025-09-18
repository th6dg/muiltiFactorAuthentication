package com.packages.demo.repository;

import com.packages.demo.entity.Identity;
import com.packages.demo.entity.Role;
import com.packages.demo.repository.jpa_repository.IdentityJpaRepository;
import com.packages.demo.repository.jpa_repository.RoleJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class LoginRepository {
    private final IdentityJpaRepository identityJpaRepository;
    private final RoleJpaRepository roleJpaRepository;

    public Optional<Identity> findUserByUsername(String username) {
        return identityJpaRepository.findIdentityByUsername(username);
    }

    public List<String> findRoleByUsername(String username) {
        return roleJpaRepository.findRoleByUsername(username);
    }

    public Long findIdByUsername(String username) {
        return identityJpaRepository.findIdentityIdByUsername(username)
                .orElseThrow(() -> new RuntimeException());
    }
}
