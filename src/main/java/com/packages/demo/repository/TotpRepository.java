package com.packages.demo.repository;

import com.packages.demo.entity.TotpSecretKey;
import com.packages.demo.repository.jpa_repository.TotpJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@AllArgsConstructor
@Service
public class TotpRepository {
    private TotpJpaRepository totpJpaRepository;

    public Optional<TotpSecretKey> findSecretKeyKeyByUsername(String username) {
        return totpJpaRepository.findSecretKeyByUsername(username);
    }

    public TotpSecretKey saveSecretKey(TotpSecretKey secretKey) {
        return totpJpaRepository.save(secretKey);
    }
}
