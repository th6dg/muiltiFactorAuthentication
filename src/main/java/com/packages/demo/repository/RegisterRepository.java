package com.packages.demo.repository;

import com.packages.demo.entity.Identity;
import com.packages.demo.repository.jpa_repository.IdentityJpaRepository;
import com.packages.demo.repository.jpa_repository.RoleJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class RegisterRepository {
    private final IdentityJpaRepository identityJpaRepository;
    private final RoleJpaRepository roleJpaRepository;

    public Identity registerIdentity(Identity identity) {
        return identityJpaRepository.save(identity);
    }

}
