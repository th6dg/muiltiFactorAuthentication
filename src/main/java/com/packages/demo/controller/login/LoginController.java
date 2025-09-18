package com.packages.demo.controller.login;

import com.packages.demo.annotation.MethodInfo;
import com.packages.demo.dto.LoginDTO;
import com.packages.demo.dto.TokenDTO;
import com.packages.demo.dto.UserTotpDTO;
import com.packages.demo.entity.Identity;
import com.packages.demo.entity.Role;
import com.packages.demo.entity.TotpSecretKey;
import com.packages.demo.libs.utils.UserDetail;
import com.packages.demo.service.LoginService;
import com.packages.demo.service.TOTPService;
import com.packages.demo.service.TokenService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
public class LoginController {
    private final TokenService tokenService;
    private final LoginService loginService;
    private final TOTPService totpService;


    @MethodInfo(
            name = "Login method",
            action = "Check user credential" +
                    "Send temporary token, require TOTP, " +
                    "send JWT token")
    @PostMapping("/login")
    public String login(@RequestBody LoginDTO request) {
        System.out.printf(request.getUsername());
        Identity identity = loginService.findUserbyUserName(request.getUsername());
        if (loginService.comparePassword(request.getPassword(), identity.getPassword())) {
            return "Success credential, totp required";
        }
        return "Failed credential";
    }

    @MethodInfo(
            name = "verify jwt token",
            action = "verify token, return  authenticated object, optional (add it to security context)")
    @PostMapping("/verifyJwt")
    public UserDetail verifyJwtToken(@RequestBody TokenDTO token) {
        return tokenService.verify(token.getToken());
    }

    private Boolean verifyTOTP(String username, String code) {
        TotpSecretKey secretKey = totpService.findSecretKeyByUsername(username);
        return totpService.verifyTOTP(code, secretKey.getValue());
    }

    @PostMapping("/genJwt")
    public List<String> genJwtToken(@RequestBody UserTotpDTO request) {
        Boolean status = verifyTOTP(request.getUsername(), request.getTotpToken());
        if (status) {
            String refreshToken = tokenService.signRefreshToken();
            List<String> roles = loginService.findRoleByUsername(request.getUsername());
            Long userId = loginService.findIdentityIdByUsername(request.getUsername());
            String accessToken = tokenService.signAccessToken(request.getUsername(), roles, userId);
            return List.of(accessToken, refreshToken);
        }
        return List.of("Failed to gen access token", "Failed to gen refresh token");
    }
}
