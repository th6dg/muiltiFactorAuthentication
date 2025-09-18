package com.packages.demo.service;

import com.packages.demo.annotation.ClassInfo;
import com.packages.demo.annotation.MethodInfo;
import com.packages.demo.entity.Identity;
import com.packages.demo.repository.RegisterRepository;
import com.packages.demo.repository.jpa_repository.IdentityJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@ClassInfo(
        nameClass = "Register user",
        actionClass = "Insert user into DB, invoke TOTP")
@Service
@AllArgsConstructor
public class RegisterService {
    private final RegisterRepository registerRepository;
    private final IdentityJpaRepository identityJpaRepository;
    private final TOTPService totpService;

    @MethodInfo(
            name = "register user",
            action = "Check user exist or not, insert DB"
    )
    public Identity registerIdentity(Identity identity){
        Optional<Identity> existIdentity = identityJpaRepository.findIdentityByUsername(identity.getLoginId());
        if (existIdentity.isEmpty()) {
            return registerRepository.registerIdentity(identity);
        }
        else {
            throw new RuntimeException("User already exist");
        }
    }

    @MethodInfo(
            action = "Generate secret key for TOTP")
    private String getSecretKey() {
        return totpService.generateSecretKey();
    }
}
