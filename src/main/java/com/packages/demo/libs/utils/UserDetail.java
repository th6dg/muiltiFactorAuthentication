package com.packages.demo.libs.utils;

import com.packages.demo.annotation.ClassInfo;
import com.packages.demo.libs.constant.RoleEnum;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.springframework.security.core.userdetails.User;
import com.auth0.jwt.interfaces.DecodedJWT;
import java.util.Collection;
import java.util.List;

import static com.packages.demo.libs.constant.TokenPayloadFields.*;

@ClassInfo(
        nameClass = "User Detail",
        actionClass = " pass to UsernamePasswordAuthenticationToken() object" +
                        "param: {username, password, authorities - List of role}"
)
@Getter
@EqualsAndHashCode(callSuper = false)
public class UserDetail extends User {
    private final String iss;

    private final String username;
    private final List<String> roles;
    private final Long userId;
    private final Long exp;

    public UserDetail(DecodedJWT decodedJWT) {
        super(decodedJWT.getClaim(AUTH_USERNAME).toString(), "", RoleEnum.getAuthorities(List.of(decodedJWT.getClaim(AUTH_ROLES).asArray(String.class))));
        this.username = decodedJWT.getClaim(AUTH_USERNAME).toString();
        this.roles = List.of(decodedJWT.getClaim(AUTH_ROLES).asArray(String.class));
        this.userId = decodedJWT.getClaim(AUTH_USER_ID).asLong();
        this.iss = decodedJWT.getIssuer();
        this.exp = decodedJWT.getExpiresAt().getTime();
    }
}
