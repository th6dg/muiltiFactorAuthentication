package com.packages.demo.service;

import com.packages.demo.dto.UserTokenDTO;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@AllArgsConstructor
public class RefreshTokenService {
    private final TokenService tokenService;

    public List<String> refreshTokenService(@RequestBody UserTokenDTO userTokenDTO) {
        String accessToken = tokenService.signAccessToken(userTokenDTO.getUsername(), userTokenDTO.getRoles(), userTokenDTO.getUserId());
        String refreshToken = tokenService.signRefreshToken();
        return List.of(accessToken, refreshToken);
    }
}
