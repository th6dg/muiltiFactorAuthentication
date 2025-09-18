package com.packages.demo.service;

import com.packages.demo.dto.RegisterDTO;
import com.packages.demo.entity.Identity;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class IdentityService {
    public Identity convertRegisterToIdentity(RegisterDTO registerDTO) {
        Identity identity = new Identity();
        identity.setLoginId(registerDTO.getUsername());
        identity.setPassword(registerDTO.getPassword());
        return identity;
    }
}
